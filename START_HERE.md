# STS setup
1. Extract this ZIP to a new folder. Stop old running services. Use File > Switch Workspace > Other and select a new empty workspace.
2. File > Import > Maven > Existing Maven Projects. Select the extracted harsha folder. Import all seven POMs (parent plus six modules). Separate module entries are normal; do not delete them.
3. Set JDK 21 in Window > Preferences > Java > Installed JREs. Press Alt+F5, select all, force update, then Project > Clean.
4. Configure DB_USERNAME, DB_PASSWORD and JWT_SECRET in your environment or IDE launch settings. For Auth Service, also set AUTH_USERNAME and AUTH_PASSWORD. Do not commit these values.
5. Open each main Java class and Run As > Spring Boot App or Java Application. Order: Eureka, Auth, Policy, Approval, Claim, Gateway.
6. Check localhost:8761 for five UP clients. Import Insurance.postman_collection.json in Postman and run in order. Use a fresh policy number if repeating.
7. Set the Postman collection's demoPassword variable to your configured AUTH_PASSWORD. Maven compilation and runtime were not tested in the packaging environment.
