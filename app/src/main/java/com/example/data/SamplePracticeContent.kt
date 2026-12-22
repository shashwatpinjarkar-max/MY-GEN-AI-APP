package com.example.data

import com.example.data.model.AppLanguage
import com.example.data.model.DistinguishPair
import com.example.data.model.ExamAnswer
import com.example.data.model.ExamPoint
import com.example.data.model.FlashcardItem
import com.example.data.model.McqQuestion
import com.example.data.model.QuizPack
import com.example.data.model.TrueFalseQuestion

object SamplePracticeContent {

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

  fun buildQuizPack(
    chapterTitle: String,
    subjectCode: String,
    language: AppLanguage,
    bilingual: Boolean,
  ): QuizPack {
    val isBk = subjectCode == "BK"
    val mcqs =
      if (isBk) {
        listOf(
          McqQuestion(
            id = "q1",
            question =
              pick(
                language,
                bilingual,
                "1. Which Golden Rule applies to a Real Account?",
                "1. वास्तविक खाते (Real Account) पर कौन-सा स्वर्णिम नियम लागू होता है?",
                "1. वास्तविक खात्यावर (Real Account) कोणता सुवर्ण नियम लागू होतो?",
                "1. Real Account पर कौन-सा Golden Rule लागू होता है?",
                "1. Real Account वर कोणता Golden Rule लागू होतो?",
              ),
            options =
              listOf(
                pick(language, bilingual, "Debit the receiver, Credit the giver", "पाने वाले को नामे, देने वाले को जमा", "घेणाऱ्याला नावे, देणाऱ्याला जमा"),
                pick(language, bilingual, "Debit what comes in, Credit what goes out", "जो आए उसे नामे, जो जाए उसे जमा", "जे येते ते नावे, जे जाते ते जमा"),
                pick(language, bilingual, "Debit expenses, Credit incomes", "खर्च नामे, आय जमा", "खर्च नावे, उत्पन्न जमा"),
                pick(language, bilingual, "Debit assets, Credit capital only", "केवल संपत्ति नामे, पूँजी जमा", "फक्त मालमत्ता नावे, भांडवल जमा"),
              ),
            correctIndex = 1,
            explanation =
              pick(
                language,
                bilingual,
                "Real Accounts record assets like Cash, Machinery, and Furniture — Debit what comes in, Credit what goes out.",
                "वास्तविक खाते नकद, मशीन और फर्नीचर जैसी संपत्तियों के लिए होते हैं: जो आए नामे, जो जाए जमा।",
                "वास्तविक खाती रोख, यंत्रे आणि फर्निचर यांसारख्या मालमत्तेची असतात: जे येते ते नावे, जे जाते ते जमा.",
              ),
          ),
          McqQuestion(
            id = "q2",
            question =
              pick(
                language,
                bilingual,
                "2. In a Journal entry, the short explanation written in brackets below the entry is called:",
                "2. जर्नल एंट्री के नीचे कोष्ठक में लिखे गए संक्षिप्त विवरण को क्या कहते हैं?",
                "2. जर्नल नोंदीखाली कंसात लिहिलेल्या संक्षिप्त स्पष्टीकरणाला काय म्हणतात?",
              ),
            options = listOf("Ledger Folio", "Narration", "Trial Balance", "Voucher"),
            correctIndex = 1,
            explanation =
              pick(
                language,
                bilingual,
                "Narration begins with 'Being...' and briefly explains the transaction for future reference.",
                "Narration 'Being...' से शुरू होता है और लेन-देन का संक्षिप्त कारण बताता है।",
                "Narration ची सुरुवात 'Being...' ने होते व ते व्यवहाराचे स्पष्टीकरण देते.",
              ),
          ),
          McqQuestion(
            id = "q3",
            question =
              pick(
                language,
                bilingual,
                "3. Salary Account belongs to which category?",
                "3. वेतन खाता (Salary A/c) किस श्रेणी में आता है?",
                "3. पगार खाते (Salary A/c) कोणत्या प्रकारात येते?",
              ),
            options = listOf("Personal Account", "Real Account", "Nominal Account", "Liability Account"),
            correctIndex = 2,
            explanation =
              pick(
                language,
                bilingual,
                "Salary is an expense, so it is a Nominal Account and gets debited when paid.",
                "वेतन एक व्यय है, इसलिए यह नाममात्र (Nominal) खाता है।",
                "पगार हा खर्च असल्याने ते नाममात्र (Nominal) खाते आहे.",
              ),
          ),
          McqQuestion(
            id = "q4",
            question =
              pick(
                language,
                bilingual,
                "4. Cash withdrawn by proprietor for personal use is debited to:",
                "4. मालिक द्वारा निजी उपयोग के लिए निकाली गई नकदी किस खाते में नामे की जाती है?",
                "4. मालकाने वैयक्तिक वापरासाठी काढलेली रोख कोणत्या खात्यात नावे करतात?",
              ),
            options = listOf("Capital A/c", "Drawings A/c", "Cash A/c", "Purchases A/c"),
            correctIndex = 1,
            explanation =
              pick(
                language,
                bilingual,
                "Any withdrawal for personal use is recorded under Drawings A/c (Personal Account).",
                "निजी उपयोग के लिए आहरण को Drawings A/c में नामे किया जाता है।",
                "वैयक्तिक वापरासाठी काढलेल्या रकमेची नोंद Drawings A/c मध्ये करतात.",
              ),
          ),
          McqQuestion(
            id = "q5",
            question =
              pick(
                language,
                bilingual,
                "5. A Trial Balance is prepared to check:",
                "5. तलपट (Trial Balance) किसकी जाँच के लिए बनाया जाता है?",
                "5. तेरीज पत्रक (Trial Balance) कशाच्या तपासणीसाठी तयार केले जाते?",
              ),
            options =
              listOf(
                pick(language, bilingual, "Net profit only", "केवल शुद्ध लाभ", "फक्त निव्वळ नफा"),
                pick(language, bilingual, "Arithmetical accuracy of ledger", "खाताबही की गणितीय शुद्धता", "खातेवहीची गणितीय अचूकता"),
                pick(language, bilingual, "Cash in hand only", "केवल नकद शेष", "फक्त रोख शिल्लक"),
                pick(language, bilingual, "GST filing date", "GST तिथि", "GST तारीख"),
              ),
            correctIndex = 1,
            explanation =
              pick(
                language,
                bilingual,
                "If total Debit balances equal total Credit balances, the Ledger is arithmetically accurate.",
                "जब सभी नामे शेष और जमा शेष बराबर हों, तो खाताबही गणितीय रूप से शुद्ध मानी जाती है।",
                "जेव्हा एकूण नावे शिल्लक व एकूण जमा शिल्लक समान असते, तेव्हा खातेवही गणितीयदृष्ट्या अचूक असते.",
              ),
          ),
        )
      } else {
        listOf(
          McqQuestion(
            id = "c1",
            question =
              pick(
                language,
                bilingual,
                "1. Which document is called the 'Charter of the Company'?",
                "1. किस दस्तावेज़ को 'कंपनी का चार्टर' कहा जाता है?",
                "1. कोणत्या दस्तऐवजाला 'कंपनीची सनद' (Charter) म्हणतात?",
              ),
            options = listOf("Articles of Association", "Memorandum of Association", "Prospectus", "Agenda"),
            correctIndex = 1,
            explanation =
              pick(
                language,
                bilingual,
                "Memorandum of Association (MOA) defines the company's scope and objectives to the outside world.",
                "Memorandum of Association (MOA) कंपनी के उद्देश्य और अधिकार क्षेत्र को स्पष्ट करता है।",
                "Memorandum of Association (MOA) कंपनीची उद्दिष्टे व कार्यक्षेत्र निश्चित करते.",
              ),
          ),
          McqQuestion(
            id = "c2",
            question =
              pick(
                language,
                bilingual,
                "2. Direct exchange of goods for goods is known as:",
                "2. वस्तु के बदले वस्तु के सीधे लेन-देन को क्या कहते हैं?",
                "2. वस्तूच्या बदल्यात वस्तूंच्या थेट देवाणघेवाणीला काय म्हणतात?",
              ),
            options = listOf("Barter System", "Banking System", "Credit System", "Retail Trade"),
            correctIndex = 0,
            explanation =
              pick(
                language,
                bilingual,
                "Before money was invented, people relied on the Barter System, which needed double coincidence of wants.",
                "मुद्रा के आविष्कार से पहले वस्तु-विनिमय प्रणाली (Barter System) प्रचलित थी।",
                "पैशाचा शोध लागण्यापूर्वी वस्तू-विनिमय पद्धती (Barter System) वापरली जात होती.",
              ),
          ),
          McqQuestion(
            id = "c3",
            question =
              pick(
                language,
                bilingual,
                "3. A Sole Trading Concern is owned and managed by:",
                "3. एकल व्यापारी संस्था (Sole Trading Concern) का स्वामी कौन होता है?",
                "3. एकल व्यापारी संस्थेचा मालक व व्यवस्थापक कोण असतो?",
              ),
            options = listOf("Minimum 7 members", "One single person", "Government board", "10 partners"),
            correctIndex = 1,
            explanation =
              pick(
                language,
                bilingual,
                "A Sole Trader invests capital, takes all decisions, and enjoys all profits alone.",
                "एकल व्यापारी अकेले पूँजी लगाता है, निर्णय लेता है और पूरा लाभ रखता है।",
                "एकल व्यापारी एकटाच भांडवल गुंतवतो, निर्णय घेतो आणि सर्व नफा मिळवतो.",
              ),
          ),
          McqQuestion(
            id = "c4",
            question =
              pick(
                language,
                bilingual,
                "4. Mumbai, Pune, and Nashik contribute heavily to which sector of Maharashtra?",
                "4. मुंबई, पुणे और नाशिक महाराष्ट्र के किस क्षेत्र में प्रमुख योगदान देते हैं?",
                "4. मुंबई, पुणे आणि नाशिक हे महाराष्ट्रातील कोणत्या क्षेत्रात मोठे योगदान देतात?",
              ),
            options = listOf("Industrial & Service Sector", "Forestry only", "Barter Trade", "None of these"),
            correctIndex = 0,
            explanation =
              pick(
                language,
                bilingual,
                "The Golden Triangle (Mumbai–Pune–Nashik) leads Maharashtra in manufacturing, IT, and financial services.",
                "मुंबई–पुणे–नाशिक स्वर्णिम त्रिकोण उद्योग, IT और वित्तीय सेवाओं का मुख्य केंद्र है।",
                "मुंबई–पुणे–नाशिक सुवर्ण त्रिकोण उद्योग, IT आणि सेवा क्षेत्राचे प्रमुख केंद्र आहे.",
              ),
          ),
          McqQuestion(
            id = "c5",
            question =
              pick(
                language,
                bilingual,
                "5. Economic activities are mainly undertaken to:",
                "5. आर्थिक गतिविधियाँ मुख्य रूप से किस उद्देश्य से की जाती हैं?",
                "5. आर्थिक कृती मुख्यत्वे कोणत्या उद्देशाने केल्या जातात?",
              ),
            options = listOf("Earn livelihood & income", "Only pass free time", "Play outdoor sports", "Follow hobbies only"),
            correctIndex = 0,
            explanation =
              pick(
                language,
                bilingual,
                "Business, Profession, and Employment are the three main economic activities done to earn money.",
                "व्यवसाय, पेशा और रोजगार आय अर्जित करने की मुख्य आर्थिक गतिविधियाँ हैं।",
                "व्यवसाय, पेशा आणि रोजगार या उत्पन्न मिळवण्याच्या प्रमुख आर्थिक कृती आहेत.",
              ),
          ),
        )
      }

    val trueFalse =
      listOf(
        TrueFalseQuestion(
          id = "tf1",
          statement =
            pick(
              language,
              bilingual,
              "Every business transaction has a double effect on accounts.",
              "प्रत्येक व्यावसायिक लेन-देन का खातों पर दोहरा प्रभाव पड़ता है।",
              "प्रत्येक व्यावसायिक व्यवहाराचा खात्यांवर दुहेरी परिणाम होतो.",
            ),
          answer = true,
          explanation =
            pick(
              language,
              bilingual,
              "True! Under the Double Entry System, every Debit has an equal and corresponding Credit.",
              "सही! दोहरा लेखा प्रणाली में हर नामे के बराबर जमा होता है।",
              "बरोबर! द्विनोंद पद्धतीत प्रत्येक नावेच्या समतुल्य जमा नोंद होते.",
            ),
        ),
        TrueFalseQuestion(
          id = "tf2",
          statement =
            pick(
              language,
              bilingual,
              "Articles of Association is superior to Memorandum of Association.",
              "अंतरनियम (AOA), सीमा नियम (MOA) से सर्वोच्च होता है।",
              "नियमावली (AOA) ही घटनापत्रकापेक्षा (MOA) श्रेष्ठ असते.",
            ),
          answer = false,
          explanation =
            pick(
              language,
              bilingual,
              "False! Memorandum of Association (MOA) is the supreme charter; AOA works under it.",
              "गलत! MOA सर्वोच्च दस्तावेज़ है और AOA उसके अधीन कार्य करता है।",
              "चूक! घटनापत्रक (MOA) हे सर्वोच्च असते व नियमावली (AOA) त्याखाली कार्य करते.",
            ),
        ),
        TrueFalseQuestion(
          id = "tf3",
          statement =
            pick(
              language,
              bilingual,
              "Sole Trading Concern has unlimited liability.",
              "एकल व्यापारी संस्था में देयता असीमित (Unlimited Liability) होती है।",
              "एकल व्यापारी संस्थेत दायित्व अमर्यादित (Unlimited Liability) असते.",
            ),
          answer = true,
          explanation =
            pick(
              language,
              bilingual,
              "True! If business assets aren't enough, personal property can be used to clear business debts.",
              "सही! व्यवसाय के ऋण चुकाने हेतु व्यक्तिगत संपत्ति का उपयोग हो सकता है।",
              "बरोबर! व्यवसायाचे कर्ज फेडण्यासाठी वैयक्तिक मालमत्ता वापरावी लागू शकते.",
            ),
        ),
      )

    val distinguish =
      listOf(
        DistinguishPair(
          id = "d1",
          title =
            pick(
              language,
              bilingual,
              "Journal vs Ledger",
              "रोजनामचा (Journal) बनाम खाताबही (Ledger)",
              "कीर्द (Journal) विरुद्ध खातेवही (Ledger)",
            ),
          leftHeader = "Journal",
          rightHeader = "Ledger",
          points =
            listOf(
              Triple(
                pick(language, bilingual, "Book Type", "प्रकार", "प्रकार"),
                pick(language, bilingual, "Book of Original (Prime) Entry", "प्रारंभिक प्रविष्टि की पुस्तक", "प्राथमिक नोंदीचे पुस्तक"),
                pick(language, bilingual, "Book of Secondary (Final) Entry", "अंतिम/द्वितीयक पुस्तक", "अंतिम/दुय्यम पुस्तक"),
              ),
              Triple(
                pick(language, bilingual, "Narration", "विवरण", "स्पष्टीकरण"),
                pick(language, bilingual, "Narration is compulsory", "Narration अनिवार्य है", "Narration आवश्यक असते"),
                pick(language, bilingual, "Narration is not required", "Narration आवश्यक नहीं", "Narration आवश्यक नसते"),
              ),
              Triple(
                pick(language, bilingual, "Balancing", "शेष", "शिल्लक"),
                pick(language, bilingual, "Columns are totalled, not balanced", "केवल योग होता है", "फक्त बेरीज करतात"),
                pick(language, bilingual, "Accounts are balanced (c/d)", "खातों का शेष निकाला जाता है", "खात्यांची शिल्लक काढतात"),
              ),
            ),
        ),
        DistinguishPair(
          id = "d2",
          title =
            pick(
              language,
              bilingual,
              "Sole Trading vs Partnership",
              "एकल व्यापार बनाम साझेदारी",
              "एकल व्यापार विरुद्ध भागीदारी",
            ),
          leftHeader = "Sole Trading",
          rightHeader = "Partnership",
          points =
            listOf(
              Triple(
                pick(language, bilingual, "Members", "सदस्य", "सदस्य"),
                pick(language, bilingual, "Only 1 owner", "केवल 1 स्वामी", "फक्त 1 मालक"),
                pick(language, bilingual, "Min 2, Max 50 partners", "न्यूनतम 2, अधिकतम 50", "किमान 2, कमाल 50"),
              ),
              Triple(
                pick(language, bilingual, "Agreement", "समझौता", "करार"),
                pick(language, bilingual, "No agreement needed", "समझौता आवश्यक नहीं", "कराराची गरज नसते"),
                pick(language, bilingual, "Partnership Deed needed", "साझेदारी संलेख आवश्यक", "भागीदारी करार आवश्यक"),
              ),
              Triple(
                pick(language, bilingual, "Capital", "पूँजी", "भांडवल"),
                pick(language, bilingual, "Limited financial capacity", "सीमित पूँजी", "मर्यादित भांडवल"),
                pick(language, bilingual, "Larger pooled capital", "अधिक संयुक्त पूँजी", "जास्त एकत्रित भांडवल"),
              ),
            ),
        ),
      )

    val flashcards =
      listOf(
        FlashcardItem(
          id = "fc1",
          tag = "BK · Golden Rule",
          front = pick(language, bilingual, "Personal Account Rule?", "व्यक्तिगत खाते का नियम?", "व्यक्तिगत खात्याचा नियम?"),
          back = pick(language, bilingual, "Debit the Receiver, Credit the Giver.", "पाने वाले को नामे, देने वाले को जमा।", "घेणाऱ्याला नावे, देणाऱ्याला जमा."),
        ),
        FlashcardItem(
          id = "fc2",
          tag = "BK · Golden Rule",
          front = pick(language, bilingual, "Real Account Rule?", "वास्तविक खाते का नियम?", "वास्तविक खात्याचा नियम?"),
          back = pick(language, bilingual, "Debit what comes in, Credit what goes out.", "जो आए उसे नामे, जो जाए उसे जमा।", "जे येते ते नावे, जे जाते ते जमा."),
        ),
        FlashcardItem(
          id = "fc3",
          tag = "BK · Golden Rule",
          front = pick(language, bilingual, "Nominal Account Rule?", "नाममात्र खाते का नियम?", "नाममात्र खात्याचा नियम?"),
          back = pick(language, bilingual, "Debit all Expenses & Losses, Credit all Incomes & Gains.", "सभी खर्च/हानि नामे, सभी आय/लाभ जमा।", "सर्व खर्च/तोटे नावे, सर्व उत्पन्न/नफा जमा."),
        ),
        FlashcardItem(
          id = "fc4",
          tag = "SP · Company Law",
          front = pick(language, bilingual, "What is Memorandum of Association (MOA)?", "MOA क्या है?", "MOA म्हणजे काय?"),
          back = pick(language, bilingual, "The primary charter defining a company's name, address, objects, liability & capital.", "कंपनी के नाम, उद्देश्य, देयता और पूँजी की सीमा तय करने वाला मुख्य दस्तावेज़।", "कंपनीचे नाव, पत्ता, उद्दिष्टे, दायित्व व भांडवल ठरवणारा मुख्य दस्तऐवज."),
        ),
        FlashcardItem(
          id = "fc5",
          tag = "Econ · Money",
          front = pick(language, bilingual, "Two Primary Functions of Money?", "मुद्रा के दो प्राथमिक कार्य?", "पैशाची दोन प्राथमिक कार्ये?"),
          back = pick(language, bilingual, "1. Medium of Exchange\n2. Measure of Value", "1. विनिमय का माध्यम\n2. मूल्य का मापक", "1. विनिमयाचे माध्यम\n2. मूल्याचे मापन"),
        ),
      )

    return QuizPack(
      chapterTitle = chapterTitle,
      mcqs = mcqs,
      trueFalseItems = trueFalse,
      distinguishItems = distinguish,
      flashcards = flashcards,
    )
  }

  val sampleRoughNotes: List<String> =
    listOf(
      "sole trading concern: 1 owner, own capital, quick decision, unlimited liability, keeps all profit, small local shop",
      "functions of money: buy sell easy, measure price, save money for future, pay later EMI",
      "qualities of secretary: good communication, neat records, honest, knows company law, calm",
    )

  fun buildExamAnswer(
    roughNotes: String,
    language: AppLanguage,
    bilingual: Boolean,
  ): ExamAnswer {
    val clean = roughNotes.trim().ifEmpty { sampleRoughNotes.first() }
    val lower = clean.lowercase()

    return when {
      "sole" in lower || "owner" in lower ->
        ExamAnswer(
          questionTitle =
            pick(
              language,
              bilingual,
              "Features of Sole Trading Concern",
              "एकल व्यापारी संस्था की विशेषताएँ",
              "एकल व्यापारी संस्थेची वैशिष्ट्ये",
            ),
          meaning =
            pick(
              language,
              bilingual,
              "A Sole Trading Concern is the oldest and simplest form of business organisation owned, managed, and controlled by one single individual.",
              "एकल व्यापारी संस्था व्यवसाय का सबसे पुराना व सरल स्वरूप है जिसका स्वामित्व, प्रबंधन और नियंत्रण एक ही व्यक्ति के पास होता है।",
              "एकल व्यापारी संस्था हा व्यवसायाचा सर्वात जुना आणि सोपा प्रकार असून त्याची मालकी व व्यवस्थापन एकाच व्यक्तीकडे असते.",
            ),
          definitionAuthor = "Prof. L. H. Haney",
          definitionText =
            pick(
              language,
              bilingual,
              "\"The individual proprietorship is the form of business organisation at the head of which stands an individual who is responsible, who directs its operations, and who alone runs the risk of failure.\"",
              "\"एकल स्वामित्व वह व्यावसायिक संगठन है जिसके शीर्ष पर एक व्यक्ति होता है जो संचालन करता है और जोखिम स्वयं उठाता है।\"",
              "\"एकल मालकी म्हणजे अशी व्यावसायिक संघटना जिचा प्रमुख एकच व्यक्ती असतो, जो कामकाज चालवतो व जोखीम स्वतः स्वीकारतो.\"",
            ),
          points =
            listOf(
              ExamPoint(
                heading = pick(language, bilingual, "Individual Ownership", "एकल स्वामित्व", "एकल मालकी"),
                body = pick(language, bilingual, "There is only one owner who contributes capital and owns all business assets.", "केवल एक मालिक होता है जो स्वयं पूँजी लगाता है।", "फक्त एकच मालक भांडवल गुंतवतो व सर्व मालमत्तेचा धनी असतो."),
                example = pick(language, bilingual, "A neighbourhood kirana or medical store in Thane.", "ठाणे की कोई स्थानीय किराना या मेडिकल दुकान।", "ठाण्यातील एखादे स्थानिक किराणा किंवा मेडिकल दुकान."),
              ),
              ExamPoint(
                heading = pick(language, bilingual, "Quick Decision-Making", "त्वरित निर्णय", "जलद निर्णयक्षमता"),
                body = pick(language, bilingual, "No need to consult partners or hold board meetings, allowing prompt action.", "साझेदारों से सलाह की आवश्यकता नहीं होती।", "इतरांशी चर्चा न करता वेळेवर निर्णय घेता येतात."),
                example = pick(language, bilingual, "Offering a Diwali discount immediately to clear festive stock.", "दिवाली स्टॉक बेचने हेतु तुरंत छूट घोषित करना।", "दिवाळीच्या स्टॉकवर त्वरित सवलत जाहीर करणे."),
              ),
              ExamPoint(
                heading = pick(language, bilingual, "Unlimited Liability", "असीमित देयता", "अमर्यादित दायित्व"),
                body = pick(language, bilingual, "If business assets fall short of debts, personal assets may be used to repay creditors.", "ऋण चुकाने में व्यक्तिगत संपत्ति का उपयोग भी हो सकता है।", "व्यवसायाचे कर्ज फेडण्यासाठी वैयक्तिक मालमत्ता वापरावी लागू शकते."),
                example = pick(language, bilingual, "Settling supplier dues from personal savings during a loss.", "हानि के समय निजी बचत से लेनदारों का भुगतान।", "तोट्याच्या वेळी वैयक्तिक बचतीतून देणी फेडणे."),
              ),
              ExamPoint(
                heading = pick(language, bilingual, "No Sharing of Profit & Risk", "लाभ व जोखिम में कोई बँटवारा नहीं", "नफा व जोखमीची विभागणी नाही"),
                body = pick(language, bilingual, "The proprietor enjoys 100% of the profits and bears all losses alone.", "संपूर्ण लाभ और हानि मालिक की ही होती है।", "संपूर्ण नफा व तोटा एकट्या मालकाचाच असतो."),
                example = pick(language, bilingual, "All ₹40,000 monthly profit stays with the shop owner.", "मासिक ₹40,000 का पूरा लाभ मालिक को मिलता है।", "महिन्याचा संपूर्ण ₹40,000 नफा मालकालाच मिळतो."),
              ),
            ),
          conclusion =
            pick(
              language,
              bilingual,
              "Thus, a Sole Trading Concern is ideal for small-scale local businesses that need personal attention, flexibility, and minimum legal formalities.",
              "अतः, एकल व्यापारी संस्था छोटे स्थानीय व्यवसायों के लिए सर्वोत्तम है जहाँ कम कानूनी औपचारिकताएँ होती हैं।",
              "म्हणूनच, कमी कायदेशीर बाबी आणि वैयक्तिक लक्ष आवश्यक असलेल्या लहान व्यवसायांसाठी एकल व्यापार सर्वोत्तम आहे.",
            ),
          marksHint = "8 Marks · MSBSHSE Pattern",
        )

      else ->
        ExamAnswer(
          questionTitle = clean.take(48).replaceFirstChar { it.uppercase() },
          meaning =
            pick(
              language,
              bilingual,
              "This concept explains an important pillar of Class 11 Commerce aligned with Maharashtra State Board (MSBSHSE) expectations, connecting textbook principles with practical business life.",
              "यह संकल्पना महाराष्ट्र राज्य बोर्ड कक्षा 11 वाणिज्य के एक महत्वपूर्ण सिद्धांत को व्यावहारिक जीवन से जोड़कर समझाती है।",
              "ही संकल्पना इयत्ता 11 वी महाराष्ट्र बोर्ड कॉमर्समधील महत्त्वाच्या तत्त्वाचा व्यावहारिक जीवनाशी संबंध स्पष्ट करते.",
            ),
          definitionAuthor = "MSBSHSE Standard Textbook",
          definitionText =
            pick(
              language,
              bilingual,
              "\"A structured commercial practice that promotes efficiency, accountability, and smooth functioning of business and economic activities.\"",
              "\"एक सुव्यवस्थित वाणिज्यिक पद्धति जो व्यवसाय में दक्षता, उत्तरदायित्व और सुचारु संचालन सुनिश्चित करती है।\"",
              "\"अशी सुव्यवस्थित वाणिज्यिक पद्धती जी व्यवसायात कार्यक्षमता, जबाबदारी आणि सुरळीत कामकाज घडवून आणते.\"",
            ),
          points =
            clean
              .split(Regex("[,;\\n.]+"))
              .map { it.trim() }
              .filter { it.length > 2 }
              .take(4)
              .ifEmpty { listOf("Clear Purpose", "Systematic Approach", "Practical Utility", "Exam Relevance") }
              .mapIndexed { idx, chunk ->
                ExamPoint(
                  heading = chunk.replaceFirstChar { it.uppercase() }.take(34),
                  body =
                    pick(
                      language,
                      bilingual,
                      "Explain this point in 2 neat sentences focusing on how it supports the organisation or economy.",
                      "इस बिंदु को 2 साफ वाक्यों में समझाएँ कि यह व्यवसाय या अर्थव्यवस्था को कैसे मजबूत करता है।",
                      "हा मुद्दा 2 स्पष्ट वाक्यांत लिहा आणि त्याचा व्यवसायावर होणारा सकारात्मक परिणाम सांगा.",
                    ),
                  example =
                    pick(
                      language,
                      bilingual,
                      "Relate Point ${idx + 1} to a real Maharashtra business or daily student transaction.",
                      "बिंदु ${idx + 1} को महाराष्ट्र के किसी वास्तविक व्यवसाय या दैनिक व्यवहार से जोड़ें।",
                      "मुद्दा ${idx + 1} हा महाराष्ट्रातील एखाद्या व्यवसायाशी किंवा दैनंदिन व्यवहाराशी जोडा.",
                    ),
                )
              },
          conclusion =
            pick(
              language,
              bilingual,
              "In conclusion, presenting your answer with clear headings, underlined Commerce terms, and a short example helps you score high marks in HSC Board exams.",
              "निष्कर्षतः, स्पष्ट शीर्षक, रेखांकित कॉमर्स शब्द और छोटे उदाहरण लिखने से HSC परीक्षा में अच्छे अंक मिलते हैं।",
              "थोडक्यात, ठळक शीर्षके, अधोरेखित कॉमर्स संज्ञा आणि छोटे उदाहरण लिहिल्यास HSC परीक्षेत उत्कृष्ट गुण मिळतात.",
            ),
          marksHint = "4–8 Marks · MSBSHSE Pattern",
        )
    }
  }
}
