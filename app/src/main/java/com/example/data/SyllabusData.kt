package com.example.data

import com.example.data.model.ChapterInfo
import com.example.data.model.LocalizedText
import com.example.data.model.SubjectId
import com.example.data.model.SubjectInfo

object SyllabusData {
  val subjects: List<SubjectInfo> =
    listOf(
      SubjectInfo(
        id = SubjectId.BK,
        name =
          LocalizedText(
            en = "Book-Keeping & Accountancy",
            hi = "पुस्तपालन एवं लेखाकर्म (BK)",
            mr = "पुस्तपालन व लेखाकर्म (BK)",
            hiBilingual = "पुस्तपालन (Book-Keeping & Accountancy)",
            mrBilingual = "पुस्तपालन (Book-Keeping & Accountancy)",
          ),
        shortLabel = "BK",
      ),
      SubjectInfo(
        id = SubjectId.ECON,
        name =
          LocalizedText(
            en = "Economics",
            hi = "अर्थशास्त्र",
            mr = "अर्थशास्त्र",
            hiBilingual = "अर्थशास्त्र (Economics)",
            mrBilingual = "अर्थशास्त्र (Economics)",
          ),
        shortLabel = "Econ",
      ),
      SubjectInfo(
        id = SubjectId.OCM,
        name =
          LocalizedText(
            en = "Organisation of Commerce & Management",
            hi = "वाणिज्य संगठन एवं प्रबंधन (OCM)",
            mr = "वाणिज्य संघटन व व्यवस्थापन (OCM)",
            hiBilingual = "वाणिज्य संगठन (OCM)",
            mrBilingual = "वाणिज्य संघटन (OCM)",
          ),
        shortLabel = "OCM",
      ),
      SubjectInfo(
        id = SubjectId.SP,
        name =
          LocalizedText(
            en = "Secretarial Practice",
            hi = "चिटणीस कार्यपद्धति (SP)",
            mr = "चिटणिसाची कार्यपद्धती (SP)",
            hiBilingual = "चिटणीस कार्यपद्धति (Secretarial Practice)",
            mrBilingual = "चिटणिसाची कार्यपद्धती (Secretarial Practice)",
          ),
        shortLabel = "SP",
      ),
      SubjectInfo(
        id = SubjectId.MATHS,
        name =
          LocalizedText(
            en = "Mathematics & Statistics",
            hi = "गणित एवं सांख्यिकी",
            mr = "गणित व सांख्यिकी",
            hiBilingual = "गणित एवं सांख्यिकी (Maths & Stats)",
            mrBilingual = "गणित व सांख्यिकी (Maths & Stats)",
          ),
        shortLabel = "Maths",
      ),
      SubjectInfo(
        id = SubjectId.ENG,
        name =
          LocalizedText(
            en = "English",
            hi = "अंग्रेज़ी (English)",
            mr = "इंग्रजी (English)",
            hiBilingual = "अंग्रेज़ी (English)",
            mrBilingual = "इंग्रजी (English)",
          ),
        shortLabel = "Eng",
      ),
    )

  val chapters: List<ChapterInfo> =
    listOf(
      // BK Chapters
      ChapterInfo(
        id = "bk_1",
        subjectId = SubjectId.BK,
        chapterNumber = 1,
        title =
          LocalizedText(
            en = "Introduction to Book-Keeping & Accountancy",
            hi = "पुस्तपालन एवं लेखाकर्म का परिचय",
            mr = "पुस्तपालन आणि लेखाकर्म ओळख",
            hiBilingual = "Book-Keeping & Accountancy का परिचय",
            mrBilingual = "Book-Keeping & Accountancy ची ओळख",
          ),
        keyTopics =
          LocalizedText(
            en = "Meaning, Objectives, Accounting Terminologies, Assets & Liabilities",
            hi = "अर्थ, उद्देश्य, लेखा शब्दावली, संपत्तियाँ एवं देयताएँ",
            mr = "अर्थ, उद्दिष्टे, लेखा संज्ञा, मालमत्ता व देणी",
            hiBilingual = "Meaning, Objectives, Assets, Liabilities, Capital",
            mrBilingual = "Meaning, Objectives, Assets, Liabilities, Capital",
          ),
        defaultPrompt = "Introduction to Book-Keeping & Accountancy",
        weightageHint = "8–10 marks",
      ),
      ChapterInfo(
        id = "bk_2",
        subjectId = SubjectId.BK,
        chapterNumber = 2,
        title =
          LocalizedText(
            en = "Meaning & Fundamentals of Double Entry",
            hi = "दोहरा लेखा प्रणाली के मूल सिद्धांत",
            mr = "द्विनोंद पुस्तपालन पद्धतीची मूलतत्त्वे",
            hiBilingual = "Double Entry System के मूल सिद्धांत",
            mrBilingual = "Double Entry System ची मूलतत्त्वे",
          ),
        keyTopics =
          LocalizedText(
            en = "Classification of Accounts, Golden Rules, Accounting Equation",
            hi = "खातों का वर्गीकरण, स्वर्णिम नियम, लेखांकन समीकरण",
            mr = "खात्यांचे वर्गीकरण, सुवर्ण नियम, लेखा समीकरण",
            hiBilingual = "Personal, Real, Nominal Accounts व Golden Rules",
            mrBilingual = "Personal, Real, Nominal Accounts व Golden Rules",
          ),
        defaultPrompt = "Double Entry System & Golden Rules",
        weightageHint = "10–12 marks",
      ),
      ChapterInfo(
        id = "bk_3",
        subjectId = SubjectId.BK,
        chapterNumber = 3,
        title =
          LocalizedText(
            en = "Journal",
            hi = "रोजनामचा (जर्नल)",
            mr = "कीर्द (जर्नल)",
            hiBilingual = "Journal (रोजनामचा) व Narration",
            mrBilingual = "Journal (कीर्द) व Narration",
          ),
        keyTopics =
          LocalizedText(
            en = "Format of Journal, Trade & Cash Discount, GST Transactions",
            hi = "जर्नल का प्रारूप, व्यापारिक एवं नकद छूट, GST व्यवहार",
            mr = "जर्नलचा नमुना, व्यापारी व रोख सवलत, GST व्यवहार",
            hiBilingual = "Journal Format, Trade/Cash Discount, GST Entries",
            mrBilingual = "Journal Format, Trade/Cash Discount, GST Entries",
          ),
        defaultPrompt = "Journal Entries with Narration",
        weightageHint = "12–15 marks",
      ),
      ChapterInfo(
        id = "bk_4",
        subjectId = SubjectId.BK,
        chapterNumber = 4,
        title =
          LocalizedText(
            en = "Ledger & Trial Balance",
            hi = "खाताबही एवं तलपट",
            mr = "खातेवही व तेरीज पत्रक",
            hiBilingual = "Ledger Posting एवं Trial Balance",
            mrBilingual = "Ledger Posting आणि Trial Balance",
          ),
        keyTopics =
          LocalizedText(
            en = "Posting, Balancing of Accounts, Objectives of Trial Balance",
            hi = "खतौनी, खातों का शेष निकालना, तलपट के उद्देश्य",
            mr = "खतवणी, खात्यांची शिल्लक काढणे, तेरीज पत्रकाची उद्दिष्टे",
            hiBilingual = "Ledger Posting, Balancing, Trial Balance",
            mrBilingual = "Ledger Posting, Balancing, Trial Balance",
          ),
        defaultPrompt = "Ledger and Trial Balance",
        weightageHint = "12 marks",
      ),
      // Economics Chapters
      ChapterInfo(
        id = "econ_1",
        subjectId = SubjectId.ECON,
        chapterNumber = 1,
        title =
          LocalizedText(
            en = "Basic Concepts in Economics",
            hi = "अर्थशास्त्र की मूलभूत अवधारणाएँ",
            mr = "अर्थशास्त्रातील मूलभूत संकल्पना",
            hiBilingual = "Economics की मूलभूत अवधारणाएँ",
            mrBilingual = "Economics मधील मूलभूत संकल्पना",
          ),
        keyTopics =
          LocalizedText(
            en = "Wants, Goods, Utility, Wealth, Micro vs Macro Economics",
            hi = "आवश्यकताएँ, वस्तुएँ, उपयोगिता, धन, सूक्ष्म बनाम समष्टि",
            mr = "गरजा, वस्तू, उपयोगिता, संपत्ती, सूक्ष्म व स्थूल अर्थशास्त्र",
            hiBilingual = "Utility, Wealth, Micro vs Macro Economics",
            mrBilingual = "Utility, Wealth, Micro vs Macro Economics",
          ),
        defaultPrompt = "Basic Concepts in Economics",
        weightageHint = "10 marks",
      ),
      ChapterInfo(
        id = "econ_2",
        subjectId = SubjectId.ECON,
        chapterNumber = 2,
        title =
          LocalizedText(
            en = "Money",
            hi = "मुद्रा (Money)",
            mr = "पैसा (Money)",
            hiBilingual = "Money (मुद्रा) व Barter System",
            mrBilingual = "Money (पैसा) आणि Barter System",
          ),
        keyTopics =
          LocalizedText(
            en = "Barter System, Functions of Money, Types of Money",
            hi = "वस्तु-विनिमय प्रणाली, मुद्रा के कार्य, मुद्रा के प्रकार",
            mr = "वस्तू-विनिमय पद्धती, पैशाची कार्ये, पैशाचे प्रकार",
            hiBilingual = "Barter System की कठिनाइयाँ व Functions of Money",
            mrBilingual = "Barter System च्या अडचणी व Functions of Money",
          ),
        defaultPrompt = "Functions of Money",
        weightageHint = "10 marks",
      ),
      ChapterInfo(
        id = "econ_3",
        subjectId = SubjectId.ECON,
        chapterNumber = 4,
        title =
          LocalizedText(
            en = "The Economy of Maharashtra",
            hi = "महाराष्ट्र की अर्थव्यवस्था",
            mr = "महाराष्ट्राची अर्थव्यवस्था",
            hiBilingual = "Economy of Maharashtra के क्षेत्र",
            mrBilingual = "Economy of Maharashtra ची क्षेत्रे",
          ),
        keyTopics =
          LocalizedText(
            en = "Agriculture, Industry, Service Sector, Cooperative Movement",
            hi = "कृषि, उद्योग, सेवा क्षेत्र, सहकारिता आंदोलन",
            mr = "कृषी, उद्योग, सेवा क्षेत्र, सहकार चळवळ",
            hiBilingual = "Agriculture, Industry, Service Sector, FDI",
            mrBilingual = "Agriculture, Industry, Service Sector, FDI",
          ),
        defaultPrompt = "Economy of Maharashtra",
        weightageHint = "10–12 marks",
      ),
      // OCM Chapters
      ChapterInfo(
        id = "ocm_1",
        subjectId = SubjectId.OCM,
        chapterNumber = 1,
        title =
          LocalizedText(
            en = "Introduction of Commerce & Business",
            hi = "वाणिज्य एवं व्यवसाय का परिचय",
            mr = "वाणिज्य व व्यवसायाची ओळख",
            hiBilingual = "Commerce एवं Business का परिचय",
            mrBilingual = "Commerce व Business ची ओळख",
          ),
        keyTopics =
          LocalizedText(
            en = "Business, Profession, Employment, Economic Objectives",
            hi = "व्यवसाय, पेशा, रोजगार, आर्थिक उद्देश्य",
            mr = "व्यवसाय, पेशा, रोजगार, आर्थिक उद्दिष्टे",
            hiBilingual = "Business vs Profession vs Employment",
            mrBilingual = "Business vs Profession vs Employment",
          ),
        defaultPrompt = "Introduction of Commerce and Business",
        weightageHint = "10 marks",
      ),
      ChapterInfo(
        id = "ocm_2",
        subjectId = SubjectId.OCM,
        chapterNumber = 4,
        title =
          LocalizedText(
            en = "Forms of Business Organisation – I",
            hi = "व्यावसायिक संगठन के स्वरूप – I",
            mr = "व्यावसायिक संघटनांचे प्रकार – I",
            hiBilingual = "Business Organisation के स्वरूप (Sole & Partnership)",
            mrBilingual = "Business Organisation चे प्रकार (Sole व Partnership)",
          ),
        keyTopics =
          LocalizedText(
            en = "Sole Trading Concern, Partnership Firm, Joint Hindu Family",
            hi = "एकल व्यापारी संस्था, साझेदारी फर्म, संयुक्त हिंदू परिवार",
            mr = "एकल व्यापारी संस्था, भागीदारी संस्था, संयुक्त हिंदू कुटुंब",
            hiBilingual = "Sole Trading Concern, Partnership, Co-operative",
            mrBilingual = "Sole Trading Concern, Partnership, Co-operative",
          ),
        defaultPrompt = "Sole Trading Concern vs Partnership Firm",
        weightageHint = "12–15 marks",
      ),
      // SP Chapters
      ChapterInfo(
        id = "sp_1",
        subjectId = SubjectId.SP,
        chapterNumber = 1,
        title =
          LocalizedText(
            en = "Secretary",
            hi = "चिटणीस (Secretary)",
            mr = "चिटणीस (Secretary)",
            hiBilingual = "Secretary (चिटणीस) की भूमिका",
            mrBilingual = "Secretary (चिटणीस) ची भूमिका",
          ),
        keyTopics =
          LocalizedText(
            en = "Meaning, Importance, Qualities & Types of Secretary",
            hi = "अर्थ, महत्व, गुण और चिटणीस के प्रकार",
            mr = "अर्थ, महत्त्व, गुण व चिटणिसाचे प्रकार",
            hiBilingual = "Qualities of Secretary, Company Secretary",
            mrBilingual = "Qualities of Secretary, Company Secretary",
          ),
        defaultPrompt = "Secretary qualities and importance",
        weightageHint = "10 marks",
      ),
      ChapterInfo(
        id = "sp_2",
        subjectId = SubjectId.SP,
        chapterNumber = 4,
        title =
          LocalizedText(
            en = "Documents of Company Formation (MOA & AOA)",
            hi = "कंपनी निर्माण के दस्तावेज़ (MOA एवं AOA)",
            mr = "कंपनी स्थापनेची दस्तऐवज (MOA आणि AOA)",
            hiBilingual = "Memorandum of Association व Articles of Association",
            mrBilingual = "Memorandum of Association आणि Articles of Association",
          ),
        keyTopics =
          LocalizedText(
            en = "Clauses of MOA, Articles of Association, Prospectus",
            hi = "सीमा नियम के खंड, अंतरनियम, प्रविवरण पत्र",
            mr = "घटनापत्रकाची कलमे, नियमावली, माहितीपत्रक",
            hiBilingual = "Memorandum of Association, Articles of Association, Prospectus",
            mrBilingual = "Memorandum of Association, Articles of Association, Prospectus",
          ),
        defaultPrompt = "Memorandum of Association",
        weightageHint = "12 marks",
      ),
      // Maths & Statistics Chapters
      ChapterInfo(
        id = "maths_1",
        subjectId = SubjectId.MATHS,
        chapterNumber = 1,
        title =
          LocalizedText(
            en = "Sets and Relations",
            hi = "समुच्चय एवं संबंध",
            mr = "संच आणि संबंध",
            hiBilingual = "Sets and Relations (समुच्चय व संबंध)",
            mrBilingual = "Sets and Relations (संच व संबंध)",
          ),
        keyTopics =
          LocalizedText(
            en = "Types of Sets, Venn Diagrams, Union & Intersection",
            hi = "समुच्चय के प्रकार, वेन आरेख, संघ एवं सर्वनिष्ठ",
            mr = "संचांचे प्रकार, वेन आकृती, संयोग व छेद संच",
            hiBilingual = "Venn Diagrams, Union, Intersection, Complement",
            mrBilingual = "Venn Diagrams, Union, Intersection, Complement",
          ),
        defaultPrompt = "Sets and Venn Diagrams",
        weightageHint = "8–10 marks",
      ),
      ChapterInfo(
        id = "maths_2",
        subjectId = SubjectId.MATHS,
        chapterNumber = 3,
        title =
          LocalizedText(
            en = "Measures of Dispersion",
            hi = "प्रकीर्णन की माप",
            mr = "विचलनाची मापे",
            hiBilingual = "Measures of Dispersion (Standard Deviation)",
            mrBilingual = "Measures of Dispersion (Standard Deviation)",
          ),
        keyTopics =
          LocalizedText(
            en = "Range, Quartile Deviation, Variance & Standard Deviation",
            hi = "परिसर, चतुर्थक विचलन, प्रसरण एवं मानक विचलन",
            mr = "व्याप्ती, चतुर्थक विचलन, प्रसरण व प्रमाण विचलन",
            hiBilingual = "Range, Variance, Standard Deviation",
            mrBilingual = "Range, Variance, Standard Deviation",
          ),
        defaultPrompt = "Measures of Dispersion and Standard Deviation",
        weightageHint = "10–12 marks",
      ),
      // English Chapters
      ChapterInfo(
        id = "eng_1",
        subjectId = SubjectId.ENG,
        chapterNumber = 1,
        title =
          LocalizedText(
            en = "Being Neighborly & Prose Comprehension",
            hi = "Being Neighborly व गद्य बोधन",
            mr = "Being Neighborly आणि गद्य आकलन",
            hiBilingual = "Being Neighborly: Vocabulary & Personal Response",
            mrBilingual = "Being Neighborly: Vocabulary व Personal Response",
          ),
        keyTopics =
          LocalizedText(
            en = "Theme, Character Sketch, Personal Response Questions",
            hi = "मुख्य विषय, चरित्र चित्रण, व्यक्तिगत उत्तर प्रश्न",
            mr = "विषय, व्यक्तिरेखा, स्वमत प्रश्न",
            hiBilingual = "Theme, Character Sketch, Personal Response",
            mrBilingual = "Theme, Character Sketch, Personal Response",
          ),
        defaultPrompt = "Being Neighborly character sketch and theme",
        weightageHint = "12 marks",
      ),
      ChapterInfo(
        id = "eng_2",
        subjectId = SubjectId.ENG,
        chapterNumber = 2,
        title =
          LocalizedText(
            en = "Writing Skills: Summary & Email Writing",
            hi = "लेखन कौशल: सारांश एवं ईमेल लेखन",
            mr = "लेखन कौशल्य: सारांश व ईमेल लेखन",
            hiBilingual = "Summary Writing एवं Formal Email Writing",
            mrBilingual = "Summary Writing आणि Formal Email Writing",
          ),
        keyTopics =
          LocalizedText(
            en = "Title Selection, Concise Drafting, Formal Email Format",
            hi = "शीर्षक चयन, संक्षिप्त लेखन, औपचारिक ईमेल प्रारूप",
            mr = "शीर्षक निवड, संक्षिप्त लेखन, औपचारिक ईमेल नमुना",
            hiBilingual = "Summary Writing Format, Formal Email Salutation",
            mrBilingual = "Summary Writing Format, Formal Email Salutation",
          ),
        defaultPrompt = "Summary and Formal Email Writing format",
        weightageHint = "8 marks",
      ),
    )
}
