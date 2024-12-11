# EcoTrack Backend
we did it again. urbe munda is back. backend side.

NOTA BENE: usa Java 17 (file, project structure, project SDK)

## MySQL configuration (Windows)
se avete MySQL Workbench
- create una nuova connessione su localhost porta 3306 chiamata come vi pare (io ho messo urbemunda2 ma non è importante)
- l'utente è root e la password è quella che avete scelto per l'utente root
- una volta creata la connessione, apritela e andate su server -> users and privileges e create un nuovo utente con username urbemunda e password urbemunda e authentication type caching_sha2_password, poi spuntate tutti i privilegi in administrative roles
- (non serve creare il database o lo schema, lo fa Hibernate)
- startate il backend e in automatico dovrebbe crearvi il database con le tabelle

## ActiveMQ configuration (Windows)
- scaricate ActiveMQ 6.1.3 da https://activemq.apache.org/components/classic/download/
- estraete il file zip in una cartella a caso ma ricordatevela
- per avviare il broker in locale spostatevi nella cartella bin (che sta in quella estratta) ed eseguite
```shell
activemq start 
```
- volendo potete aggiungere la cartella bin a PATH per poter eseguire activemq da qualsiasi percorso (però se in futuro avrete altri broker andrà modificato)
- a questo punto il broker è attivo ed è aperta la connessione tcp su porta 61616 di default e la web console su http://localhost:8161/admin su cui potrete verificare le code attive e i messaggi in coda tramite interfaccia grafica (user: admin, password: admin di default)
- in realtà sono aperte anche altre connessioni su altri protocolli ma a noi interessa solo tcp (vedi sotto)
- a questo punto avviando il backend e avviando il mailer e inviando una POST su /report/create verrà inviata un'email correttamente (al momento ho configurato l'invio dell'email solo per POST report)

## Cos'è ActiveMQ 
ActiveMQ è un broker di messaggistica open source per la comunicazione asincrona fra microservizi.
I broker non sono basati su HTTP (API Rest) ma su protocolli di messaggistica come AMQP che non richiedono la presenza di una risposta alla richiesta, ma inviano semplicemente messaggi.
### Funzionamento generale:
- abbiamo 2 server separati, il backend (porta 8080) e il mailer (porta 8081)
- il broker è il 3° server (porta tcp:61616)
- quando il backend vuole inviare un messaggio al mailer, inserisce il messaggio in una coda specifica del broker (es. mailerQueue)
- il broker contiene diverse code e può conservare temporaneamente o persisterle (se configurato in tal senso)
- il mailer comunica al broker di essere in ascolto sulla coda mailerQueue, pertanto ogni messaggio che il broker riceve su quella coda verrà inviato al mailer
- quando il backend pubblica (produce) un messaggio sulla coda mailerQueue, il broker invia il messaggio a tutti coloro che sono in ascolto su quella coda (ovvero i consumer), inviando il messaggio dunque al mailer
- il mailer "consuma" il messaggio ed esegue quello che deve eseguire
- il broker non deve notificare il backend che il messaggio sia stato ricevuto correttamente nè il mailer deve farlo
- è asincrono poiché le code possono essere riempite anche se nessun consumer è disponibile e il broker si occuperà di inviare i messaggi quando i consumer saranno disponibili
- in questo modo l'utente che invia la richiesta di POST report al backend riceve subito una risposta in quanto il messaggio viene inserito nella coda e basta, poi si occupa il broker di inviarlo al mailer (l'email arriva circa 5-10 secondi dopo per la lentezza dell'operazione)

### Considerazioni aggiuntive
I broker di regola funzionano su protocolli specifici come AMQP (al livello applicativo) ma se i server sono tutti in Java si può usare direttamente tcp con un protocollo specifico per cui Java offre supporto nativo, ovvero OpenWire implementato con la libreria JMS su Java.

I messaggi ricevuti e inviati dal broker si basano su questo protocollo che consente di inviare un oggetto qualunque.

Per problemi di mapping sul mailer, però, ho convertito l'oggetto (MailTO) in json e inviato come stringa, quindi riconvertito in MailTO sul mailer. Questo crea un problema di security per possibili injection (bisognerà aggiungere validazioni sull'email inserita dall'utente e sul messaggio della segnalazione)

La configurazione generale è in application.properties.

## Swagger - OpenAPI
La documentazione delle API è generata automaticamente da Swagger.
- una volta avviato il backend, andate su http://localhost:8080/swagger-ui.html per visualizzare l'interfaccia Swagger con tutte le API disponibili
- la collection di Postman l'ho generata con lo stesso swagger, se volete vedere l'effettivo file json andate su http://localhost:8080/v3/api-docs
- le chiamate potete testarle anche dallo swagger direttamente, molto comoda come cosa, senza usare postman