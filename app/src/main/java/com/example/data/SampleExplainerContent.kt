package com.example.data

import com.example.data.model.AccountAnalysis
import com.example.data.model.AppLanguage
import com.example.data.model.ConceptExplanation
import com.example.data.model.JournalBreakdown
import com.example.data.model.JournalEntryRow
import com.example.data.model.KeyDefinition

object SampleExplainerContent {

  private fun pick(
    language: AppLanguage,
    bilingual: Boolean,
    en: String,
    hi: String,
    mr: String,
    hiBi: String = hi,
    mrBi: String = mr,
  ): String =
    when (language) {
      AppLanguage.ENGLISH -> en
      AppLanguage.HINDI -> if (bilingual) hiBi else hi
      AppLanguage.MARATHI -> if (bilingual) mrBi else mr
    }

  val presetJournalTransactions: List<String> =
    listOf(
      "Started business with cash ₹50,000",
      "Purchased goods from Rajesh ₹20,000 on credit",
      "Paid shop rent ₹5,000 in cash",
      "Sold goods for cash ₹15,000",
      "Deposited cash into Bank of Maharashtra ₹10,000",
      "Purchased office furniture ₹12,000 by cheque",
    )

  fun buildConceptExplanation(
    topicInput: String,
    language: AppLanguage,
    bilingual: Boolean,
  ): ConceptExplanation {
    val clean = topicInput.trim().ifEmpty { "Double Entry System" }
    val lower = clean.lowercase()

    return when {
      "double entry" in lower || "golden rule" in lower || "book-keeping" in lower || "journal" in lower || "ledger" in lower || "trial balance" in lower ->
        ConceptExplanation(
          title = clean,
          summary =
            pick(
              language,
              bilingual,
              en = "Double Entry System means every business transaction has two equal sides — what comes in (or who receives) and what goes out (or who gives). So for every Debit there is an equal Credit, keeping your books accurate and balanced!",
              hi = "दोहरा लेखा प्रणाली का अर्थ है कि हर व्यावसायिक लेन-देन के दो समान पहलू होते हैं — एक नामे (Debit) और दूसरा जमा (Credit)। इसलिए आपके खाते हमेशा सटीक और संतुलित रहते हैं!",
              mr = "द्विनोंद पुस्तपालन पद्धतीनुसार प्रत्येक व्यावसायिक व्यवहाराचे दोन समान परिणाम होतात — एक नावे (Debit) आणि दुसरा जमा (Credit). त्यामुळे हिशोब नेहमी अचूक व संतुलित राहतात!",
              hiBi = "दोहरा लेखा प्रणाली (Double Entry System) का अर्थ है कि हर लेन-देन के दो समान पहलू होते हैं — एक Debit और दूसरा Credit। यही संतुलन आपके Trial Balance और Balance Sheet को सही रखता है!",
              mrBi = "द्विनोंद पद्धती (Double Entry System) म्हणजे प्रत्येक व्यवहाराचे दोन समान पैलू — एक Debit आणि दुसरा Credit. याच नियमामुळे तुमचे Ledger, Trial Balance आणि Balance Sheet अचूक जुळतात!",
            ),
          examples =
            listOf(
              pick(
                language,
                bilingual,
                en = "Buying notebooks at a Pune stationery store: You get notebooks (Asset comes in → Debit) and pay ₹200 cash (Cash goes out → Credit).",
                hi = "पुणे की स्टेशनरी दुकान से कॉपियाँ खरीदना: कॉपियाँ आईं (नामे) और ₹200 नकद गए (जमा)।",
                mr = "पुण्यातील स्टेशनरी दुकानातून वह्या खरेदी करणे: वह्या आल्या (नावे) आणि ₹200 रोख गेले (जमा).",
                hiBi = "पुणे की दुकान से कॉपियाँ खरीदना: Stationery आई (Debit) और ₹200 Cash गया (Credit)।",
                mrBi = "पुण्यातील दुकानातून वह्या घेणे: Stationery आली (Debit) आणि ₹200 Cash गेले (Credit).",
              ),
              pick(
                language,
                bilingual,
                en = "A Kolhapur dairy depositing ₹10,000 in Bank of Maharashtra: Bank receives money (Debit Bank A/c) and Cash leaves the counter (Credit Cash A/c).",
                hi = "कोल्हापुर डेयरी द्वारा बैंक ऑफ महाराष्ट्र में ₹10,000 जमा करना: बैंक पाने वाला है (नामे) और नकद गया (जमा)।",
                mr = "कोल्हापूर डेअरीने बँक ऑफ महाराष्ट्रमध्ये ₹10,000 भरणे: बँक घेणारी आहे (नावे) आणि रोख रक्कम गेली (जमा).",
                hiBi = "कोल्हापुर डेयरी ने Bank of Maharashtra में ₹10,000 जमा किए: Bank Account (Debit) और Cash Account (Credit)।",
                mrBi = "कोल्हापूर डेअरीने Bank of Maharashtra मध्ये ₹10,000 भरले: Bank Account (Debit) आणि Cash Account (Credit).",
              ),
            ),
          examPoints =
            listOf(
              pick(
                language,
                bilingual,
                en = "Two-fold Effect: Every transaction affects at least two accounts equally (one Debit, one Credit).",
                hi = "दोहरा प्रभाव: प्रत्येक व्यवहार कम से कम दो खातों को समान राशि से प्रभावित करता है।",
                mr = "दुहेरी परिणाम: प्रत्येक व्यवहाराचा किमान दोन खात्यांवर समान रकमेने परिणाम होतो.",
                hiBi = "दोहरा प्रभाव (Two-fold Effect): हर लेन-देन कम से कम दो Accounts को समान राशि से Debit और Credit करता है।",
                mrBi = "दुहेरी परिणाम (Two-fold Effect): प्रत्येक व्यवहार दोन Accounts वर समान रकमेने Debit आणि Credit करतो.",
              ),
              pick(
                language,
                bilingual,
                en = "Arithmetic Accuracy: Preparing a Trial Balance helps catch posting mistakes early.",
                hi = "गणितीय शुद्धता: तलपट बनाने से खातों की गलतियाँ तुरंत पकड़ में आती हैं।",
                mr = "गणितीय अचूकता: तेरीज पत्रक तयार केल्याने नोंदीतील चुका लगेच समजतात.",
                hiBi = "गणितीय शुद्धता (Arithmetic Accuracy): Trial Balance से Ledger posting की गलतियाँ पकड़ी जाती हैं।",
                mrBi = "गणितीय अचूकता (Arithmetic Accuracy): Trial Balance मुळे Ledger मधील चुका लगेच लक्षात येतात.",
              ),
              pick(
                language,
                bilingual,
                en = "Complete Record: Keeps track of Personal, Real, and Nominal accounts systematically.",
                hi = "पूर्ण अभिलेख: व्यक्तिगत, वास्तविक और नाममात्र खातों का क्रमबद्ध रिकॉर्ड रखता है।",
                mr = "पूर्ण नोंद: व्यक्तिगत, वास्तविक व नाममात्र खात्यांची पद्धतशीर नोंद ठेवते.",
                hiBi = "पूर्ण अभिलेख (Complete Record): Personal, Real और Nominal Accounts का पूरा रिकॉर्ड रहता है।",
                mrBi = "पूर्ण नोंद (Complete Record): Personal, Real आणि Nominal Accounts ची अचूक नोंद राहते.",
              ),
            ),
          definitions =
            listOf(
              KeyDefinition(
                term =
                  pick(
                    language,
                    bilingual,
                    en = "Debit (Dr.)",
                    hi = "नामे (Debit)",
                    mr = "नावे (Debit)",
                    hiBi = "Debit (नामे)",
                    mrBi = "Debit (नावे)",
                  ),
                meaning =
                  pick(
                    language,
                    bilingual,
                    en = "The left-hand side of a ledger account recording benefits received or assets coming in.",
                    hi = "खाते का बायाँ पक्ष जहाँ प्राप्त लाभ या आने वाली संपत्ति लिखी जाती है।",
                    mr = "खात्याची डावी बाजू जिथे मिळालेला लाभ किंवा आलेली मालमत्ता नोंदवली जाते.",
                    hiBi = "Account की बाईं (Left) side जहाँ आने वाली Assets या Expenses लिखे जाते हैं।",
                    mrBi = "Account ची डावी (Left) बाजू जिथे येणाऱ्या Assets किंवा Expenses ची नोंद होते.",
                  ),
              ),
              KeyDefinition(
                term =
                  pick(
                    language,
                    bilingual,
                    en = "Credit (Cr.)",
                    hi = "जमा (Credit)",
                    mr = "जमा (Credit)",
                    hiBi = "Credit (जमा)",
                    mrBi = "Credit (जमा)",
                  ),
                meaning =
                  pick(
                    language,
                    bilingual,
                    en = "The right-hand side of a ledger account recording benefits given, income, or liabilities.",
                    hi = "खाते का दायाँ पक्ष जहाँ दिया गया लाभ, आय या देयता लिखी जाती है।",
                    mr = "खात्याची उजवी बाजू जिथे दिलेला लाभ, उत्पन्न किंवा देणी नोंदवली जातात.",
                    hiBi = "Account की दाईं (Right) side जहाँ Income, Liabilities या जाने वाली Assets दर्ज होती हैं।",
                    mrBi = "Account ची उजवी (Right) बाजू जिथे Income, Liabilities किंवा जाणारी मालमत्ता लिहिली जाते.",
                  ),
              ),
            ),
          encouragement =
            pick(
              language,
              bilingual,
              en = "You've got this! Once the three Golden Rules click, every Journal entry feels like a simple puzzle.",
              hi = "बहुत बढ़िया! एक बार तीनों स्वर्णिम नियम समझ आ गए तो हर जर्नल एंट्री आसान पहेली जैसी लगेगी।",
              mr = "खूप छान! तिन्ही सुवर्ण नियम समजले की प्रत्येक जर्नल नोंद अगदी सोप्या कोड्यासारखी वाटते.",
            ),
        )

      "money" in lower || "barter" in lower || "demand" in lower || "utility" in lower || "econ" in lower || "maharashtra" in lower ->
        ConceptExplanation(
          title = clean,
          summary =
            pick(
              language,
              bilingual,
              en = "In Economics, Money solves the problems of the old Barter System (trading goods directly). Because everyone accepts money, buying a bus ticket, paying fees, or saving for college becomes quick and fair.",
              hi = "अर्थशास्त्र में मुद्रा पुरानी वस्तु-विनिमय प्रणाली की कठिनाइयों को दूर करती है। चूँकि हर कोई मुद्रा स्वीकार करता है, इसलिए खरीदना-बेचना और बचत करना बेहद आसान हो जाता है।",
              mr = "अर्थशास्त्रात पैसा जुन्या वस्तू-विनिमय पद्धतीच्या अडचणी दूर करतो. पैशाला सर्वमान्यता असल्यामुळे खरेदी-विक्री, बचत आणि मूल्यांकन अगदी सोपे होते.",
              hiBi = "Economics में Money (मुद्रा) पुरानी Barter System की कठिनाइयाँ दूर करती है। यह Medium of Exchange और Store of Value दोनों का काम करती है।",
              mrBi = "Economics मध्ये Money (पैसा) जुन्या Barter System च्या अडचणी दूर करतो. तो Medium of Exchange आणि Store of Value म्हणून काम करतो.",
            ),
          examples =
            listOf(
              pick(
                language,
                bilingual,
                en = "Buying Ratnagiri Alphonso mangoes at Dadar market: You pay ₹800 directly instead of searching for someone who wants your old books!",
                hi = "दादर मार्केट में रत्नागिरी हापूस आम खरीदना: सीधे ₹800 देकर खरीदना आसान है, सामान के बदले सामान नहीं ढूँढना पड़ता।",
                mr = "दादर मार्केटमध्ये रत्नागिरी हापूस आंबे खरेदी करणे: थेट ₹800 देऊन खरेदी करता येते, वस्तूच्या बदल्यात वस्तू शोधण्याची गरज नसते.",
                hiBi = "दादर मार्केट में हापूस आम खरीदना: Barter की जगह ₹800 से सीधा Exchange (Medium of Exchange) होता है।",
                mrBi = "दादर मार्केटमध्ये हापूस आंबे घेणे: Barter ऐवजी ₹800 ने थेट Exchange (Medium of Exchange) शक्य होते.",
              ),
              pick(
                language,
                bilingual,
                en = "Saving Diwali pocket money in a bank account in Nagpur shows Money as a Store of Value.",
                hi = "नागपुर में दिवाली के पैसे बैंक खाते में जमा करना 'मूल्य का संचय' दर्शाता है।",
                mr = "नागपूरमध्ये दिवाळीचे पैसे बँकेत ठेवणे हे पैशाचे 'मूल्य संचय' कार्य दाखवते.",
                hiBi = "नागपुर में बचत को Bank में रखना Money का Store of Value कार्य है।",
                mrBi = "नागपूरमधील बचत Bank मध्ये ठेवणे हे Money चे Store of Value कार्य आहे.",
              ),
            ),
          examPoints =
            listOf(
              pick(
                language,
                bilingual,
                en = "Primary Functions: Medium of Exchange and Measure of Value (unit of account).",
                hi = "प्राथमिक कार्य: विनिमय का माध्यम और मूल्य का मापक।",
                mr = "प्राथमिक कार्ये: विनिमयाचे माध्यम आणि मूल्याचे मापन.",
                hiBi = "Primary Functions: Medium of Exchange और Measure of Value.",
                mrBi = "Primary Functions: Medium of Exchange आणि Measure of Value.",
              ),
              pick(
                language,
                bilingual,
                en = "Secondary Functions: Standard of Deferred Payments, Store of Value, Transfer of Value.",
                hi = "सहायक कार्य: भावी भुगतानों का मानक, मूल्य का संचय और मूल्य का हस्तांतरण।",
                mr = "दुय्यम कार्ये: विलंबित देणी, मूल्य संचय आणि मूल्य हस्तांतरण.",
                hiBi = "Secondary Functions: Deferred Payments, Store of Value, Transfer of Value.",
                mrBi = "Secondary Functions: Deferred Payments, Store of Value, Transfer of Value.",
              ),
              pick(
                language,
                bilingual,
                en = "Contingent Functions: Basis of Credit and Measurement of National Income.",
                hi = "आकस्मिक कार्य: साख का आधार और राष्ट्रीय आय का मापन।",
                mr = "अनुषंगिक कार्ये: पतनिर्मितीचा आधार आणि राष्ट्रीय उत्पन्नाचे मोजमाप.",
                hiBi = "Contingent Functions: Basis of Credit व National Income मापन।",
                mrBi = "Contingent Functions: Basis of Credit आणि National Income मोजणी.",
              ),
            ),
          definitions =
            listOf(
              KeyDefinition(
                term =
                  pick(
                    language,
                    bilingual,
                    en = "Barter System",
                    hi = "वस्तु-विनिमय प्रणाली",
                    mr = "वस्तू-विनिमय पद्धती",
                    hiBi = "Barter System (वस्तु-विनिमय)",
                    mrBi = "Barter System (वस्तू-विनिमय)",
                  ),
                meaning =
                  pick(
                    language,
                    bilingual,
                    en = "Direct exchange of goods for goods without using money.",
                    hi = "मुद्रा के बिना वस्तुओं का वस्तुओं से प्रत्यक्ष लेन-देन।",
                    mr = "पैशाचा वापर न करता वस्तूंच्या बदल्यात वस्तूंची थेट देवाणघेवाण.",
                  ),
              ),
              KeyDefinition(
                term =
                  pick(
                    language,
                    bilingual,
                    en = "Legal Tender Money",
                    hi = "विधिमान्य मुद्रा",
                    mr = "कायदेशीर पैसा",
                    hiBi = "Legal Tender Money (विधिमान्य मुद्रा)",
                    mrBi = "Legal Tender Money (कायदेशीर पैसा)",
                  ),
                meaning =
                  pick(
                    language,
                    bilingual,
                    en = "Currency backed by law (like RBI-issued rupee notes) that must be accepted for payment.",
                    hi = "सरकार/RBI द्वारा मान्यता प्राप्त मुद्रा जिसे भुगतान के रूप में स्वीकार करना अनिवार्य है।",
                    mr = "RBI ने जारी केलेला कायदेशीर पैसा जो व्यवहारात स्वीकारणे बंधनकारक असते.",
                  ),
              ),
            ),
          encouragement =
            pick(
              language,
              bilingual,
              en = "Keep it simple in the exam: write the heading clearly and add a one-line daily example!",
              hi = "परीक्षा में हमेशा शीर्षक साफ लिखें और एक पंक्ति का दैनिक उदाहरण जोड़ें — पूरे अंक मिलेंगे!",
              mr = "परीक्षेत प्रत्येक मुद्द्याचे शीर्षक ठळक लिहा आणि एक छोटी उदाहरण ओळ जोडा — नक्की छान गुण मिळतील!",
            ),
        )

      else ->
        ConceptExplanation(
          title = clean,
          summary =
            pick(
              language,
              bilingual,
              en = "$clean is an important Class 11 Maharashtra Board Commerce topic. Think of it in 3 simple parts: what it means in everyday business, why it matters for firms and customers, and how examiners expect you to structure it in 4–8 mark answers.",
              hi = "$clean कक्षा 11 महाराष्ट्र बोर्ड कॉमर्स का एक महत्वपूर्ण विषय है। इसे 3 आसान भागों में समझें: व्यवसाय में इसका अर्थ, यह क्यों ज़रूरी है, और बोर्ड परीक्षा में इसके मुख्य बिंदु कैसे लिखें।",
              mr = "$clean हा इयत्ता 11 वी महाराष्ट्र बोर्ड कॉमर्समधील एक महत्त्वाचा विषय आहे. तो 3 सोप्या भागांत लक्षात ठेवा: व्यावहारिक अर्थ, व्यवसायातील महत्त्व आणि बोर्ड परीक्षेसाठी मांडणी.",
              hiBi = "$clean कक्षा 11 MSBSHSE syllabus का महत्वपूर्ण विषय है। इसे Meaning, Features और Board Exam के key terms के साथ याद रखना सबसे आसान होता है।",
              mrBi = "$clean हा इयत्ता 11 वी MSBSHSE अभ्यासक्रमातील महत्त्वाचा घटक आहे. Meaning, Features आणि मुख्य English संज्ञांसह अभ्यास केल्यास उत्तर सहज लक्षात राहते.",
            ),
          examples =
            listOf(
              pick(
                language,
                bilingual,
                en = "Think of a family-run textile shop in Solapur or a cooperative dairy in Anand/Satara — every daily decision uses this exact principle.",
                hi = "सोलापुर की किसी कपड़ा दुकान या सतारा की सहकारी डेयरी का उदाहरण सोचें — रोज़ाना के कामों में यही सिद्धांत लागू होता है।",
                mr = "सोलापूरमधील कापड दुकान किंवा साताऱ्यातील सहकारी डेअरीचा विचार करा — दैनंदिन निर्णयात हेच तत्त्व दिसते.",
                hiBi = "सोलापुर के Business या पुणे की Co-operative संस्था में यह concept रोज़ाना उपयोग होता है।",
                mrBi = "सोलापूरमधील Business किंवा पुण्यातील Co-operative संस्थेत हे concept रोज वापरले जाते.",
              ),
              pick(
                language,
                bilingual,
                en = "When studying '$clean', connect each textbook term to a UPI payment, kirana bill, or company registration you see around you.",
                hi = "'$clean' पढ़ते समय किताब के शब्दों को UPI भुगतान, किराना बिल या कंपनी रजिस्ट्रेशन से जोड़कर देखें।",
                mr = "'$clean' अभ्यासताना पुस्तकातील संज्ञा UPI व्यवहार, किराणा बिल किंवा कंपनी नोंदणीशी जोडून पाहा.",
              ),
            ),
          examPoints =
            listOf(
              pick(
                language,
                bilingual,
                en = "Start with Meaning & Definition: Always open your answer with 2 crisp lines defining $clean.",
                hi = "अर्थ और परिभाषा से शुरुआत: हमेशा 2 सरल पंक्तियों में परिभाषा लिखकर उत्तर शुरू करें।",
                mr = "अर्थ व व्याख्येने सुरुवात: उत्तराची सुरुवात नेहमी 2 स्पष्ट ओळींच्या व्याख्येने करा.",
                hiBi = "Meaning और Definition से शुरुआत करें — परीक्षक पहले यही देखते हैं।",
                mrBi = "Meaning आणि Definition ने सुरुवात करा — परीक्षकाला उत्तर लगेच आवडते.",
              ),
              pick(
                language,
                bilingual,
                en = "Use Numbered Headings: Write 4 points for 4-mark questions and 6–8 points for long answers.",
                hi = "क्रमांकित शीर्षक: 4 अंकों के प्रश्न के लिए 4 बिंदु और दीर्घ उत्तर के लिए 6–8 बिंदु लिखें।",
                mr = "क्रमांकित मुद्दे: 4 गुणांच्या प्रश्नासाठी 4 मुद्दे व मोठ्या उत्तरासाठी 6–8 मुद्दे लिहा.",
              ),
              pick(
                language,
                bilingual,
                en = "Underline Technical Terms: Highlight key Commerce keywords like Liability, Memorandum of Association, or Elasticity.",
                hi = "मुख्य शब्द रेखांकित करें: प्रमुख वाणिज्यिक शब्दावली को पेंसिल से रेखांकित करें।",
                mr = "मुख्य संज्ञा अधोरेखित करा: महत्त्वाच्या कॉमर्स संज्ञा पेन्सिलने अधोरेखित करा.",
                hiBi = "Technical Terms (जैसे Liabilities, Elasticity, Memorandum of Association) को underline करें।",
                mrBi = "Technical Terms (जसे Liabilities, Elasticity, Memorandum of Association) ला underline करा.",
              ),
            ),
          definitions =
            listOf(
              KeyDefinition(
                term = clean,
                meaning =
                  pick(
                    language,
                    bilingual,
                    en = "Core concept in Maharashtra State Board Class 11 Commerce explaining organized business, finance, or economic behavior.",
                    hi = "महाराष्ट्र राज्य बोर्ड कक्षा 11 वाणिज्य की प्रमुख संकल्पना जो व्यवसाय, वित्त या आर्थिक व्यवहार को समझाती है।",
                    mr = "व्यवसाय, वित्त किंवा आर्थिक वर्तन स्पष्ट करणारी इयत्ता 11 वी कॉमर्समधील मूलभूत संकल्पना.",
                  ),
              )
            ),
          encouragement =
            pick(
              language,
              bilingual,
              en = "Nice curiosity! Short daily revisions beat last-minute cramming every single time.",
              hi = "बहुत अच्छा सवाल! रोज़ थोड़ा-थोड़ा दोहराना परीक्षा से पहले रटने से हमेशा बेहतर होता है।",
              mr = "खूप छान प्रश्न! दररोज थोडी उजळणी करणे हे शेवटच्या क्षणी पाठांतरापेक्षा नेहमी चांगले असते.",
            ),
        )
    }
  }

  fun buildJournalBreakdown(
    transaction: String,
    language: AppLanguage,
    bilingual: Boolean,
  ): JournalBreakdown {
    val clean = transaction.trim().ifEmpty { "Started business with cash ₹50,000" }
    val lower = clean.lowercase()
    val amountRegex = Regex("(?:₹|rs\\.?|inr)?\\s*([0-9][0-9,]{2,})", RegexOption.IGNORE_CASE)
    val amountMatch = amountRegex.find(clean)?.groupValues?.get(1)?.replace(",", "")
    val formattedAmount = amountMatch?.let { formatIndianRupees(it) } ?: "50,000"

    return when {
      "started business" in lower || "commenced" in lower || "capital" in lower || "व्यवसाय शुरू" in lower || "व्यवसाय सुरू" in lower ->
        JournalBreakdown(
          transactionInput = clean,
          overview =
            pick(
              language,
              bilingual,
              en = "The owner brings cash into the business. Cash comes into the business and the owner is the giver of capital.",
              hi = "मालिक व्यवसाय में नकद राशि लाता है। व्यवसाय में नकद आता है और मालिक पूँजी देने वाला है।",
              mr = "मालक व्यवसायात रोख रक्कम आणतो. व्यवसायात रोख येते आणि मालक भांडवल देणारा आहे.",
              hiBi = "Owner ने business में Cash लाया। Cash अंदर आता है (Asset बढ़ता है) और Owner देने वाला (Capital Account) है।",
              mrBi = "Owner ने business मध्ये Cash आणली. Cash व्यवसायात येते आणि Owner देणारा (Capital Account) असतो.",
            ),
          accountsAffected =
            listOf(
              AccountAnalysis(
                accountName = "Cash A/c",
                accountType = pick(language, bilingual, "Real Account", "वास्तविक खाता (Real)", "वास्तविक खाते (Real)"),
                natureHint = pick(language, bilingual, "Asset (what business owns)", "संपत्ति (Asset)", "मालमत्ता (Asset)"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Debit what comes in → Cash comes into business",
                    hi = "जो आता है उसे नामे करें → नकद व्यवसाय में आया",
                    mr = "जे येते ते नावे करा → रोख व्यवसायात आली",
                    hiBi = "Debit what comes in → Cash comes in (Debit)",
                    mrBi = "Debit what comes in → Cash येते (Debit)",
                  ),
                effect = "Debit",
              ),
              AccountAnalysis(
                accountName = "Capital A/c",
                accountType = pick(language, bilingual, "Personal Account", "व्यक्तिगत खाता (Personal)", "व्यक्तिगत खाते (Personal)"),
                natureHint = pick(language, bilingual, "Represents the proprietor", "मालिक का प्रतिनिधित्व", "मालकाचे प्रतिनिधित्व"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Credit the giver → Proprietor gives cash to business",
                    hi = "देने वाले को जमा करें → मालिक ने पूँजी दी",
                    mr = "देणाऱ्याला जमा करा → मालकाने भांडवल दिले",
                    hiBi = "Credit the giver → Proprietor is the giver (Credit)",
                    mrBi = "Credit the giver → Owner देणारा आहे (Credit)",
                  ),
                effect = "Credit",
              ),
            ),
          journalRows =
            listOf(
              JournalEntryRow("Day 1", "Cash A/c ... Dr.", "1", formattedAmount, ""),
              JournalEntryRow("", "To Capital A/c", "2", "", formattedAmount, isCreditLine = true),
            ),
          narration = "(Being business started with cash ₹$formattedAmount)",
          ledgerTip =
            pick(
              language,
              bilingual,
              en = "Post 'To Capital A/c' on the Debit side of Cash A/c, and 'By Cash A/c' on the Credit side of Capital A/c.",
              hi = "Cash A/c के नामे पक्ष में 'To Capital A/c' और Capital A/c के जमा पक्ष में 'By Cash A/c' लिखें।",
              mr = "Cash A/c च्या नावे बाजूस 'To Capital A/c' आणि Capital A/c च्या जमा बाजूस 'By Cash A/c' नोंदवा.",
            ),
        )

      "purchased goods" in lower || ("credit" in lower && "purchase" in lower) || "माल खरीदा" in lower ->
        JournalBreakdown(
          transactionInput = clean,
          overview =
            pick(
              language,
              bilingual,
              en = "Goods are purchased on credit from a supplier. Purchase is an expense (or goods coming in) and the supplier becomes our Creditor.",
              hi = "आपूर्तिकर्ता से उधार माल खरीदा गया। खरीद (Purchases) एक व्यय है और विक्रेता हमारा लेनदार (Creditor) बन गया।",
              mr = "पुरवठादाराकडून उधारीवर माल खरेदी केला. खरेदी हा खर्च आहे आणि पुरवठादार आपला धनको (Creditor) बनतो.",
              hiBi = "Supplier से credit पर goods खरीदे गए। Purchases Account (Nominal) को Debit और Supplier (Personal - Creditor) को Credit करें।",
              mrBi = "Supplier कडून उधारीवर माल खरेदी झाला. Purchases Account (Nominal) ला Debit आणि Supplier (Personal - Creditor) ला Credit करा.",
            ),
          accountsAffected =
            listOf(
              AccountAnalysis(
                accountName = "Purchases A/c",
                accountType = pick(language, bilingual, "Nominal Account", "नाममात्र खाता (Nominal)", "नाममात्र खाते (Nominal)"),
                natureHint = pick(language, bilingual, "Business Expense", "व्यावसायिक खर्च", "व्यावसायिक खर्च"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Debit all expenses and losses → Purchase is an expense",
                    hi = "सभी खर्चों को नामे करें → क्रय एक खर्च है",
                    mr = "सर्व खर्च नावे करा → खरेदी हा खर्च आहे",
                    hiBi = "Debit all expenses & losses → Purchases (Debit)",
                    mrBi = "Debit all expenses & losses → Purchases (Debit)",
                  ),
                effect = "Debit",
              ),
              AccountAnalysis(
                accountName = extractPartyName(clean),
                accountType = pick(language, bilingual, "Personal Account", "व्यक्तिगत खाता (Personal)", "व्यक्तिगत खाते (Personal)"),
                natureHint = pick(language, bilingual, "Creditor / Supplier", "लेनदार / विक्रेता", "धनको / पुरवठादार"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Credit the giver → Supplier gives goods on credit",
                    hi = "देने वाले को जमा करें → आपूर्तिकर्ता ने उधार माल दिया",
                    mr = "देणाऱ्याला जमा करा → पुरवठादाराने उधारीवर माल दिला",
                    hiBi = "Credit the giver → Supplier is giver (Credit)",
                    mrBi = "Credit the giver → Supplier देणारा आहे (Credit)",
                  ),
                effect = "Credit",
              ),
            ),
          journalRows =
            listOf(
              JournalEntryRow("Date", "Purchases A/c ... Dr.", "3", formattedAmount, ""),
              JournalEntryRow("", "To ${extractPartyName(clean)}", "4", "", formattedAmount, isCreditLine = true),
            ),
          narration = "(Being goods purchased on credit for ₹$formattedAmount)",
          ledgerTip =
            pick(
              language,
              bilingual,
              en = "Never write 'Goods A/c' in HSC Journal entries — always use 'Purchases A/c' for buying goods meant for resale!",
              hi = "HSC परीक्षा में 'Goods A/c' कभी न लिखें — पुनर्विक्रय के लिए हमेशा 'Purchases A/c' लिखें!",
              mr = "HSC परीक्षेत 'Goods A/c' लिहू नका — पुन्हा विकण्यासाठी घेतलेल्या मालासाठी नेहमी 'Purchases A/c' वापरा!",
            ),
        )

      "rent" in lower || "salary" in lower || "wages" in lower || "किराया" in lower || "भाडे" in lower -> {
        val expenseName =
          when {
            "salary" in lower -> "Salary A/c"
            "wages" in lower -> "Wages A/c"
            else -> "Rent A/c"
          }
        val payAccount = if ("cheque" in lower || "bank" in lower) "Bank A/c" else "Cash A/c"
        JournalBreakdown(
          transactionInput = clean,
          overview =
            pick(
              language,
              bilingual,
              en = "You paid a regular business expense ($expenseName). Remember: even if paid to a landlord or employee, never debit their personal name!",
              hi = "आपने एक नियमित व्यावसायिक खर्च ($expenseName) का भुगतान किया। हमेशा खर्च का नाम ही नामे करें, व्यक्ति का नाम नहीं!",
              mr = "तुम्ही नियमित व्यावसायिक खर्च ($expenseName) दिला. व्यक्तीचे नाव न लिहिता नेहमी खर्चाचे खातेच नावे करा!",
            ),
          accountsAffected =
            listOf(
              AccountAnalysis(
                accountName = expenseName,
                accountType = pick(language, bilingual, "Nominal Account", "नाममात्र खाता (Nominal)", "नाममात्र खाते (Nominal)"),
                natureHint = pick(language, bilingual, "Operating Expense", "संचालन खर्च", "व्यवसाय खर्च"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Debit all expenses and losses",
                    hi = "सभी खर्च और हानि नामे करें",
                    mr = "सर्व खर्च व तोटे नावे करा",
                    hiBi = "Debit all expenses & losses ($expenseName)",
                    mrBi = "Debit all expenses & losses ($expenseName)",
                  ),
                effect = "Debit",
              ),
              AccountAnalysis(
                accountName = payAccount,
                accountType = pick(language, bilingual, if (payAccount == "Bank A/c") "Personal Account" else "Real Account", "वास्तविक/बैंक खाता", "वास्तविक/बँक खाते"),
                natureHint = pick(language, bilingual, "Money going out", "धन बाहर गया", "पैसे बाहेर गेले"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = if (payAccount == "Bank A/c") "Credit the giver (Bank)" else "Credit what goes out (Cash)",
                    hi = "जो जाता है उसे जमा करें / देने वाला बैंक जमा करें",
                    mr = "जे जाते ते जमा करा / देणारी बँक जमा करा",
                    hiBi = if (payAccount == "Bank A/c") "Credit the giver → Bank" else "Credit what goes out → Cash",
                    mrBi = if (payAccount == "Bank A/c") "Credit the giver → Bank" else "Credit what goes out → Cash",
                  ),
                effect = "Credit",
              ),
            ),
          journalRows =
            listOf(
              JournalEntryRow("Date", "$expenseName ... Dr.", "5", formattedAmount, ""),
              JournalEntryRow("", "To $payAccount", "1", "", formattedAmount, isCreditLine = true),
            ),
          narration = "(Being $expenseName paid for ₹$formattedAmount)",
          ledgerTip =
            pick(
              language,
              bilingual,
              en = "At year-end, Nominal accounts like $expenseName are closed by transferring them to Trading / Profit & Loss A/c.",
              hi = "वर्ष के अंत में $expenseName जैसे नाममात्र खातों को Profit & Loss A/c में स्थानांतरित किया जाता है।",
              mr = "वर्षाअखेरीस $expenseName सारखी नाममात्र खाती Profit & Loss A/c ला हस्तांतरित केली जातात.",
            ),
        )
      }

      "sold goods" in lower || "sales" in lower || "विक्री" in lower || "बिक्री" in lower ->
        JournalBreakdown(
          transactionInput = clean,
          overview =
            pick(
              language,
              bilingual,
              en = "Goods are sold for cash. Cash comes into the business and Sales generates business revenue.",
              hi = "नकद माल बेचा गया। व्यवसाय में नकद आया और बिक्री से आय (Revenue) उत्पन्न हुई।",
              mr = "रोख माल विकला गेला. व्यवसायात रोख रक्कम आली आणि विक्रीतून उत्पन्न (Revenue) मिळाले.",
            ),
          accountsAffected =
            listOf(
              AccountAnalysis(
                accountName = "Cash A/c",
                accountType = pick(language, bilingual, "Real Account", "वास्तविक खाता (Real)", "वास्तविक खाते (Real)"),
                natureHint = pick(language, bilingual, "Cash received", "प्राप्त नकद", "मिळालेली रोख"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Debit what comes in → Cash enters business",
                    hi = "जो आता है उसे नामे करें → नकद आया",
                    mr = "जे येते ते नावे करा → रोख आली",
                    hiBi = "Debit what comes in → Cash A/c (Debit)",
                    mrBi = "Debit what comes in → Cash A/c (Debit)",
                  ),
                effect = "Debit",
              ),
              AccountAnalysis(
                accountName = "Sales A/c",
                accountType = pick(language, bilingual, "Nominal Account", "नाममात्र खाता (Nominal)", "नाममात्र खाते (Nominal)"),
                natureHint = pick(language, bilingual, "Revenue / Income", "आय / राजस्व", "उत्पन्न"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Credit all incomes and gains → Sales is revenue",
                    hi = "सभी आय एवं लाभ को जमा करें → बिक्री आय है",
                    mr = "सर्व उत्पन्न व नफा जमा करा → विक्री हे उत्पन्न आहे",
                    hiBi = "Credit all incomes & gains → Sales A/c (Credit)",
                    mrBi = "Credit all incomes & gains → Sales A/c (Credit)",
                  ),
                effect = "Credit",
              ),
            ),
          journalRows =
            listOf(
              JournalEntryRow("Date", "Cash A/c ... Dr.", "1", formattedAmount, ""),
              JournalEntryRow("", "To Sales A/c", "6", "", formattedAmount, isCreditLine = true),
            ),
          narration = "(Being goods sold for cash ₹$formattedAmount)",
          ledgerTip =
            pick(
              language,
              bilingual,
              en = "Sales A/c always shows a Credit balance and goes to the Credit side of the Trading Account.",
              hi = "Sales A/c हमेशा जमा (Credit) शेष दर्शाता है और Trading Account के दाईं ओर लिखा जाता है।",
              mr = "Sales A/c ला नेहमी जमा (Credit) शिल्लक असते आणि ते Trading Account च्या जमा बाजूस येते.",
            ),
        )

      "deposited" in lower || "bank" in lower && "cash" in lower ->
        JournalBreakdown(
          transactionInput = clean,
          overview =
            pick(
              language,
              bilingual,
              en = "Cash is moved from your shop drawer into the business bank account. Bank is the receiver, Cash goes out.",
              hi = "दुकान के गल्ले से नकद बैंक खाते में जमा किया गया। बैंक पाने वाला है और नकद बाहर जाता है।",
              mr = "दुकानातील रोख रक्कम बँक खात्यात भरली. बँक घेणारी आहे आणि रोख बाहेर जाते.",
            ),
          accountsAffected =
            listOf(
              AccountAnalysis(
                accountName = "Bank A/c",
                accountType = pick(language, bilingual, "Personal Account", "व्यक्तिगत खाता (Personal)", "व्यक्तिगत खाते (Personal)"),
                natureHint = pick(language, bilingual, "Artificial Person (Bank)", "कृत्रिम व्यक्ति (बैंक)", "कृत्रिम व्यक्ती (बँक)"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Debit the receiver → Bank receives the cash",
                    hi = "पाने वाले को नामे करें → बैंक ने नकद प्राप्त किया",
                    mr = "घेणाऱ्याला नावे करा → बँकेने रोख स्वीकारली",
                    hiBi = "Debit the receiver → Bank A/c (Debit)",
                    mrBi = "Debit the receiver → Bank A/c (Debit)",
                  ),
                effect = "Debit",
              ),
              AccountAnalysis(
                accountName = "Cash A/c",
                accountType = pick(language, bilingual, "Real Account", "वास्तविक खाता (Real)", "वास्तविक खाते (Real)"),
                natureHint = pick(language, bilingual, "Asset going out", "जाने वाली संपत्ति", "बाहेर जाणारी मालमत्ता"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Credit what goes out → Cash leaves cash box",
                    hi = "जो जाता है उसे जमा करें → नकद बाहर गया",
                    mr = "जे जाते ते जमा करा → रोख बाहेर गेली",
                    hiBi = "Credit what goes out → Cash A/c (Credit)",
                    mrBi = "Credit what goes out → Cash A/c (Credit)",
                  ),
                effect = "Credit",
              ),
            ),
          journalRows =
            listOf(
              JournalEntryRow("Date", "Bank A/c ... Dr.", "7", formattedAmount, ""),
              JournalEntryRow("", "To Cash A/c", "1", "", formattedAmount, isCreditLine = true),
            ),
          narration = "(Being cash deposited into bank ₹$formattedAmount)",
          ledgerTip =
            pick(
              language,
              bilingual,
              en = "In a Double Column Cash Book, this is a famous 'Contra Entry' marked with (C)!",
              hi = "दो खाने वाली रोकड़ बही में यह प्रसिद्ध 'Contra Entry (C)' होती है!",
              mr = "दोन रकान्यांच्या रोख पुस्तकात ही प्रसिद्ध 'Contra Entry (C)' मानली जाते!",
            ),
        )

      else ->
        JournalBreakdown(
          transactionInput = clean,
          overview =
            pick(
              language,
              bilingual,
              en = "Identify the two accounts first: what asset/expense is affected, and how payment is made (Cash, Bank, or Credit). Here is the classic HSC template for a fixed asset purchase or payment.",
              hi = "सबसे पहले दो खाते पहचानें: कौन-सी संपत्ति/खर्च प्रभावित है और भुगतान कैसे हुआ (नकद, बैंक या उधार)। नीचे मानक HSC प्रारूप दिया है।",
              mr = "प्रथम दोन खाती ओळखा: कोणती मालमत्ता/खर्च प्रभावित आहे आणि देयक कसे केले (रोख, बँक की उधार). खाली प्रमाणित HSC नमुना दिला आहे.",
            ),
          accountsAffected =
            listOf(
              AccountAnalysis(
                accountName = if ("furniture" in lower) "Furniture A/c" else "Asset / Expense A/c",
                accountType = pick(language, bilingual, "Real / Nominal Account", "वास्तविक / नाममात्र खाता", "वास्तविक / नाममात्र खाते"),
                natureHint = pick(language, bilingual, "Benefit received by business", "व्यवसाय को प्राप्त लाभ", "व्यवसायास मिळालेला लाभ"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = "Debit what comes in (Real) / Debit all expenses (Nominal)",
                    hi = "जो आता है उसे नामे करें / सभी खर्च नामे करें",
                    mr = "जे येते ते नावे करा / सर्व खर्च नावे करा",
                  ),
                effect = "Debit",
              ),
              AccountAnalysis(
                accountName = if ("cheque" in lower || "bank" in lower) "Bank A/c" else "Cash A/c",
                accountType = pick(language, bilingual, if ("cheque" in lower || "bank" in lower) "Personal Account" else "Real Account", "व्यक्तिगत / वास्तविक खाता", "व्यक्तिगत / वास्तविक खाते"),
                natureHint = pick(language, bilingual, "Mode of settlement", "भुगतान का माध्यम", "देयकाचे माध्यम"),
                goldenRuleApplied =
                  pick(
                    language,
                    bilingual,
                    en = if ("cheque" in lower || "bank" in lower) "Credit the giver" else "Credit what goes out",
                    hi = "देने वाले को जमा करें / जो जाता है उसे जमा करें",
                    mr = "देणाऱ्याला जमा करा / जे जाते ते जमा करा",
                  ),
                effect = "Credit",
              ),
            ),
          journalRows =
            listOf(
              JournalEntryRow("Date", "${if ("furniture" in lower) "Furniture A/c" else "Asset / Expense A/c"} ... Dr.", "8", formattedAmount, ""),
              JournalEntryRow("", "To ${if ("cheque" in lower || "bank" in lower) "Bank A/c" else "Cash A/c"}", "1", "", formattedAmount, isCreditLine = true),
            ),
          narration = "(Being transaction recorded as per voucher for ₹$formattedAmount)",
          ledgerTip =
            pick(
              language,
              bilingual,
              en = "Always double-check that the Debit column total equals the Credit column total before posting to Ledger!",
              hi = "खाताबही में खतौनी करने से पहले हमेशा जाँचें कि नामे और जमा स्तंभ का योग बराबर है!",
              mr = "खातेवहीत नोंद करण्यापूर्वी नावे आणि जमा रकान्यांची बेरीज समान आहे ना याची खात्री करा!",
            ),
        )
    }
  }

  private fun extractPartyName(input: String): String {
    val fromMatch = Regex("\\bfrom\\s+([A-Z][a-zA-Z]+)", RegexOption.IGNORE_CASE).find(input)
    val raw = fromMatch?.groupValues?.get(1)?.replaceFirstChar { it.uppercase() } ?: "Rajesh"
    return "$raw's A/c"
  }

  private fun formatIndianRupees(digitsOnly: String): String {
    if (digitsOnly.length <= 3) return digitsOnly
    val last3 = digitsOnly.takeLast(3)
    val rest = digitsOnly.dropLast(3)
    val formattedRest = rest.reversed().chunked(2).joinToString(",").reversed()
    return "$formattedRest,$last3"
  }
}
