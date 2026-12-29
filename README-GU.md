# Gokul Snacks Android App

## હાલનો UI સુધારો
- Home screen હવે SmartDeal India જેવી clean marketplace-style layout ધરાવે છે.
- ચાર જાહેર વિભાગો: Company & History, Gokul Videos, Our Products અને Photo Gallery.
- ઉપર ચાર-slide promotional hero/banner અને mobile responsive cards.
- જાહેર માહિતી જોવા કોઈ login જરૂરી નથી.
- Employee Login અલગ અને નીચે રાખ્યું છે.

## Employee Salary & PF — સુરક્ષા સ્થિતિ
- માત્ર Employee Name અને ID પૂરતા authentication નથી.
- વાસ્તવિક Salary, PF અને payslip બતાવવા Firebase Phone OTP, અધિકૃત Employee ID roster, company payroll/PF data source અને server-side authorization જરૂરી છે.
- આ backend હજી જોડાયેલ નથી; તેથી UI કોઈ ખોટો salary/PF આંકડો બતાવતું નથી અને formની વિગતો ક્યાંય મોકલતું કે સંગ્રહતું નથી.
- કંપનીની અધિકૃત પરવાનગી અને સુરક્ષિત data integration પછી જ આ વિભાગ ચાલુ થશે.

## Media / Products
- બે જાહેર Gokul વીડિયો એમ્બેડ કરેલા છે.
- પ્રોડક્ટ્સ સત્તાવાર Gokul Snacks product pages સાથે જોડાયેલા છે; ભાવ અને stock માટે official website જ માન્ય છે.
- Hero banners અને Photo Galleryમાં Gokul Snacksની સત્તાવાર About Us/Quality pagesના ફોટા online load થાય છે; product cardsમાં verified official product pack images છે. Internet connection જરૂરી છે.

## Build
- Android app version 1.1.0; GitHub Actions workflow Java 17 અને Gradle 8.9 વડે Debug APK બનાવે છે.
- APK માત્ર CI સફળ થયા પછી જ ઉપલબ્ધ ગણાશે.
- Debug APK final release-signed APK નથી. Release workflow માટે ownerએ GitHub Actions secrets `GOKUL_KEYSTORE_BASE64`, `GOKUL_KEYSTORE_PASSWORD`, `GOKUL_KEY_ALIAS`, `GOKUL_KEY_PASSWORD` set કર્યા પછી જ release-signed APK બનાવી શકાય.
- Firebase billing અથવા કોઈ paid service સક્રિય કરેલી નથી.

## Project
- Android package: `com.gokulsnacks.history`
- Minimum Android: API 23
- Target Android: API 35
