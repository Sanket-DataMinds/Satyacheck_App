package com.satyacheck.android.data.repository

import com.satyacheck.android.domain.model.Article
import com.satyacheck.android.domain.model.ArticleCategory
import com.satyacheck.android.R

/**
 * Repository to manage educational articles
 */
class ArticleRepository {
    
    // Get all articles for the specified language
    fun getArticles(language: String = "en"): List<Article> {
        return when (language) {
            "hi" -> getHindiArticles()
            "mr" -> getMarathiArticles()
            else -> getEnglishArticles()
        }
    }
    
    // Get a specific article by its slug
    fun getArticleBySlug(slug: String, language: String = "en"): Article? {
        return getArticles(language).find { it.slug == slug }
    }
    
    // Get articles filtered by category
    fun getArticlesByCategory(category: ArticleCategory, language: String = "en"): List<Article> {
        return getArticles(language).filter { it.category == category }
    }
    
    // English article content
    private fun getEnglishArticles(): List<Article> {
        return listOf(
            // Core Concepts
            Article(
                slug = "psychology-of-misinformation",
                title = "The Psychology Behind Misinformation",
                description = "Why we believe false information and how our brains can trick us",
                image = "article_misinformation",
                category = ArticleCategory.CORE_CONCEPTS,
                content = """
                    Misinformation spreads rapidly in today's connected world. Understanding why we're susceptible to false information is the first step in protecting ourselves.
                    
                    ### Confirmation Bias
                    
                    We tend to accept information that confirms our existing beliefs and reject information that contradicts them. This psychological tendency makes us vulnerable to misinformation that aligns with our worldview.
                    
                    ### Emotional Response
                    
                    Content that triggers strong emotions like fear, anger, or surprise tends to capture our attention and is more likely to be shared without verification.
                    
                    ### Repetition Effect
                    
                    When we encounter the same claim multiple times, it begins to feel familiar and true - even if we were initially told it was false. This is called the "illusory truth effect."
                    
                    ### Social Validation
                    
                    We often trust information shared by people we know and respect, which can lead to the spread of misinformation within social circles.
                    
                    ### Protecting Yourself
                    
                    Be aware of your emotional reactions when consuming news. Take time to verify information before sharing. Question content that seems designed to trigger strong emotions. And remember - if something seems too shocking or perfect to be true, it might not be.
                """
            ),
            Article(
                slug = "verification-basics",
                title = "Verification Basics: Tools & Techniques",
                description = "Essential skills to verify information in the digital age",
                image = "article_verification",
                category = ArticleCategory.CORE_CONCEPTS,
                content = """
                    In today's information-rich environment, the ability to verify facts is a critical skill. Here are practical techniques anyone can use.
                    
                    ### Lateral Reading
                    
                    Instead of staying on a single website, open new tabs to research the source, author, and claims. Professional fact-checkers read "laterally" across many sources rather than diving deep into a single source.
                    
                    ### Reverse Image Search
                    
                    For suspicious images, use reverse image search tools (Google Images, TinEye) to find the original source and context of the image.
                    
                    ### Verify Before Sharing
                    
                    Take a moment before sharing content to verify it's accurate. Look for:
                    - Multiple reliable sources reporting the same information
                    - Publication dates (old content shared as "breaking news" is a red flag)
                    - Original sources rather than screenshots or excerpts
                    
                    ### Check Official Sources
                    
                    For important information about health, government policies, or major events, go directly to official websites rather than relying on social media summaries.
                    
                    ### Use Fact-Checking Resources
                    
                    Websites like Factly, Alt News, and BOOM specialize in debunking false claims in India. These can be excellent resources when you're unsure about viral content.
                """
            ),
            Article(
                slug = "digital-literacy",
                title = "Digital Literacy for the Modern Citizen",
                description = "Essential skills for navigating today's complex information landscape",
                image = "article_digital_literacy",
                category = ArticleCategory.CORE_CONCEPTS,
                content = """
                    Digital literacy extends far beyond basic computer skills. It encompasses the critical thinking abilities needed to effectively evaluate and engage with information in our rapidly evolving digital world.
                    
                    ### Understanding Media Types
                    
                    Learn to distinguish between different types of content: news reporting, opinion pieces, analysis, and satire. Each form serves a unique purpose and adheres to different standards of accuracy and objectivity.
                    
                    ### Evaluating Sources
                    
                    When consuming information, always consider its source. Ask yourself these critical questions:
                    
                    - Who created this content?
                    - What relevant expertise or credentials do they possess?
                    - What might be their motivation for sharing this information?
                    - Does the source have a history of accuracy and reliability?
                    - Is the information current and up-to-date?
                    
                    ### Recognizing Bias
                    
                    All information sources contain some degree of bias. The key skill is not finding "unbiased" sources, but rather developing the ability to:
                    
                    - Identify the perspective from which information is presented
                    - Understand how this perspective might influence content selection and framing
                    - Compare information across multiple sources with different viewpoints
                    
                    ### Algorithm Awareness
                    
                    Modern digital platforms use complex algorithms to determine what content you see. Remember that:
                    
                    - Social media feeds and search results are filtered by algorithms designed primarily to maximize engagement
                    - These algorithms may prioritize emotional or controversial content over accuracy
                    - Your previous online behavior shapes what information you're shown
                    - Filter bubbles can limit your exposure to diverse perspectives
                    
                    ### Building a Balanced Information Diet
                    
                    Deliberately cultivate diverse information sources:
                    
                    - Follow high-quality publications representing different viewpoints
                    - Seek out expert voices from relevant fields
                    - Periodically explore perspectives that challenge your existing beliefs
                    - Distinguish between credible disagreement among experts and fringe theories
                    
                    ### Technical Protection
                    
                    Safeguard your digital identity with these essential practices:
                    
                    - Use strong, unique passwords for important accounts
                    - Enable two-factor authentication whenever available
                    - Be vigilant about the personal information you share online
                    - Regularly update your devices and applications
                    - Learn to identify phishing attempts and social engineering tactics
                """
            ),
            
            // Common Scams
            Article(
                slug = "job-scams",
                title = "Job and Employment Scams",
                description = "How to recognize and avoid fraudulent job offers",
                image = "article_job_scams",
                category = ArticleCategory.COMMON_SCAMS,
                content = """
                    Employment scams target job seekers with promises of high pay and minimal work requirements. These scammers are primarily interested in stealing your money or personal information.
                    
                    ### Warning Signs
                    
                    - Positions offering unusually high pay for minimal qualifications or effort
                    - Job offers extended without formal interviews or background checks
                    - Requests for upfront payment for "training materials" or "certification fees"
                    - Unsolicited job offers received via text messages or messaging apps
                    - Organizations using free email services (like Gmail) instead of corporate email addresses
                    - Official communications containing numerous grammatical errors or spelling mistakes
                    
                    ### Common Schemes
                    
                    - Fraudulent job portals that collect application fees for non-existent positions
                    - Work-from-home opportunities requiring purchase of specialized equipment
                    - Fake recruitment agencies charging "placement fees" for guaranteed positions
                    - Identity theft operations disguised as employment application processes
                    
                    ### How to Protect Yourself
                    
                    - Research potential employers thoroughly before sharing personal information
                    - Remember that legitimate employers never require payment to secure a position
                    - Verify job listings on the company's official website or authorized job platforms
                    - Be cautious about the personal information you share in job applications
                    - Use established job portals with employer verification systems
                    - Check company reviews on independent platforms like Glassdoor
                    
                    ### If You've Been Targeted
                    
                    Report the scam immediately to the national cyber crime portal (cybercrime.gov.in), notify the platform where you encountered the job listing, and contact your bank if you've shared any financial information.
                """
            ),
            Article(
                slug = "ugc-warning",
                title = "UPI and Financial Scams",
                description = "How scammers exploit UPI and other payment systems",
                image = "article_phishing",
                category = ArticleCategory.COMMON_SCAMS,
                content = """
                    UPI and other digital payment platforms have made financial transactions convenient, but they've also created new opportunities for scammers.
                    
                    ### Common UPI Scams
                    
                    - QR code scams where victims scan codes that withdraw money instead of sending it
                    - Fake payment requests disguised as "collect" notifications
                    - Fraudulent customer service representatives who request screen sharing or remote access
                    - "Accidental transfer" scams where someone claims they sent you money by mistake
                    
                    ### Red Flags
                    
                    - Urgent requests for immediate payment
                    - Unusual requests to scan QR codes to receive money
                    - Strangers offering to send large sums of money
                    - Messages with poor grammar claiming to be from banks
                    - Calls about your bank account that you didn't initiate
                    
                    ### Best Practices
                    
                    - Never share your UPI PIN, OTP, or bank details with anyone
                    - Remember that scanning a QR code to receive money is never necessary
                    - Verify the recipient before making payments
                    - Enable additional security features in your UPI app
                    - Contact your bank directly using official numbers if you receive suspicious communications
                    
                    ### If You've Been Scammed
                    
                    Report the incident immediately to your bank, file a complaint on the National Cyber Crime Reporting Portal, and report the scammer's details in your UPI app.
                """
            ),
            Article(
                slug = "online-shopping-scams",
                title = "Online Shopping Scams",
                description = "How to shop safely online and avoid fake websites",
                image = "article_scams",
                category = ArticleCategory.COMMON_SCAMS,
                content = """
                    While online shopping offers convenience, it also presents opportunities for scammers to steal your money or personal information.
                    
                    ### Types of Shopping Scams
                    
                    - Fake websites that mimic legitimate stores
                    - Non-delivery scams where you pay but never receive products
                    - Counterfeit product schemes selling fake branded items
                    - Fake classifieds and marketplace listings
                    - Fraudulent discount offers that are too good to be true
                    
                    ### Warning Signs
                    
                    - Prices that are dramatically lower than everywhere else
                    - Poor website design with broken links and spelling errors
                    - Limited or suspicious payment options (wire transfers, cryptocurrency)
                    - No clear return policy or contact information
                    - URLs that slightly differ from legitimate sites (amazonn.com vs amazon.com)
                    - Recently created websites with no history or reviews
                    
                    ### Shopping Safely
                    
                    - Verify the website's legitimacy before purchasing (check reviews, domain age, contact info)
                    - Look for secure connections (https:// and a padlock icon)
                    - Use credit cards or secure payment methods with buyer protection
                    - Keep records of all transactions
                    - Be especially cautious with deals found through social media ads
                    - Check return policies before purchasing
                    
                    ### After a Scam
                    
                    Contact your payment provider to dispute charges, report the website to authorities, and monitor your accounts for unauthorized charges.
                """
            )
        )
    }
    
    // Hindi article content
    private fun getHindiArticles(): List<Article> {
        return listOf(
            // Core Concepts
            Article(
                slug = "psychology-of-misinformation",
                title = "गलत सूचना के पीछे का मनोविज्ञान",
                description = "हम गलत जानकारी पर क्यों विश्वास करते हैं और हमारा दिमाग हमें कैसे भ्रमित कर सकता है",
                image = "article_misinformation",
                category = ArticleCategory.CORE_CONCEPTS,
                content = """
                    आज के जुड़े हुए विश्व में गलत जानकारी तेजी से फैलती है। यह समझना कि हम झूठी जानकारी के प्रति क्यों संवेदनशील हैं, खुद को बचाने का पहला कदम है।
                    
                    ### पुष्टिकरण पूर्वाग्रह
                    
                    हम ऐसी जानकारी स्वीकार करने की प्रवृत्ति रखते हैं जो हमारे मौजूदा विश्वासों की पुष्टि करती है और ऐसी जानकारी को अस्वीकार करते हैं जो उनके विपरीत होती है। यह मनोवैज्ञानिक प्रवृत्ति हमें अपने विश्वदृष्टिकोण के अनुरूप गलत जानकारी के प्रति संवेदनशील बनाती है।
                    
                    ### भावनात्मक प्रतिक्रिया
                    
                    जो सामग्री भय, क्रोध, या आश्चर्य जैसी मजबूत भावनाओं को उत्तेजित करती है, वह हमारा ध्यान आकर्षित करती है और सत्यापन के बिना साझा किए जाने की अधिक संभावना होती है।
                    
                    ### दोहराव प्रभाव
                    
                    जब हम एक ही दावे से कई बार मिलते हैं, तो यह परिचित और सच लगने लगता है - भले ही हमें शुरू में बताया गया हो कि यह झूठा है। इसे "भ्रामक सत्य प्रभाव" कहा जाता है।
                    
                    ### सामाजिक सत्यापन
                    
                    हम अक्सर अपने जानने वाले और सम्मानित लोगों द्वारा साझा की गई जानकारी पर विश्वास करते हैं, जिससे सामाजिक परिधियों में गलत जानकारी फैल सकती है।
                    
                    ### स्वयं की सुरक्षा
                    
                    समाचार का उपभोग करते समय अपनी भावनात्मक प्रतिक्रियाओं के प्रति सचेत रहें। साझा करने से पहले जानकारी को सत्यापित करने के लिए समय लें। ऐसी सामग्री पर सवाल उठाएं जो मजबूत भावनाओं को उत्तेजित करने के लिए डिज़ाइन की गई लगती है। और याद रखें - अगर कुछ सच होने के लिए बहुत आश्चर्यजनक या सही लगता है, तो हो सकता है कि वह सच न हो।
                """
            ),
            Article(
                slug = "verification-basics",
                title = "सत्यापन मूल बातें: उपकरण और तकनीकें",
                description = "डिजिटल युग में जानकारी को सत्यापित करने के लिए आवश्यक कौशल",
                image = "article_verification",
                category = ArticleCategory.CORE_CONCEPTS,
                content = """
                    आज के सूचना-समृद्ध वातावरण में, तथ्यों को सत्यापित करने की क्षमता एक महत्वपूर्ण कौशल है। यहां व्यावहारिक तकनीकें हैं जिन्हें कोई भी उपयोग कर सकता है।
                    
                    ### लेटरल रीडिंग
                    
                    एक ही वेबसाइट पर रहने के बजाय, स्रोत, लेखक और दावों का अनुसंधान करने के लिए नए टैब खोलें। पेशेवर फैक्ट-चेकर एक ही स्रोत में गहराई से जाने के बजाय कई स्रोतों के बीच "लेटरली" पढ़ते हैं।
                    
                    ### रिवर्स इमेज सर्च
                    
                    संदिग्ध छवियों के लिए, छवि के मूल स्रोत और संदर्भ को खोजने के लिए रिवर्स इमेज सर्च टूल (Google Images, TinEye) का उपयोग करें।
                    
                    ### साझा करने से पहले सत्यापित करें
                    
                    सामग्री साझा करने से पहले यह सत्यापित करने के लिए एक क्षण लें कि यह सटीक है। इसके लिए देखें:
                    - एक ही जानकारी की रिपोर्ट करने वाले कई विश्वसनीय स्रोत
                    - प्रकाशन तिथियां ("ब्रेकिंग न्यूज़" के रूप में साझा की गई पुरानी सामग्री एक रेड फ्लैग है)
                    - स्क्रीनशॉट या अंश के बजाय मूल स्रोत
                    
                    ### आधिकारिक स्रोतों की जांच करें
                    
                    स्वास्थ्य, सरकारी नीतियों, या प्रमुख घटनाओं के बारे में महत्वपूर्ण जानकारी के लिए, सोशल मीडिया सारांशों पर भरोसा करने के बजाय सीधे आधिकारिक वेबसाइटों पर जाएं।
                    
                    ### फैक्ट-चेकिंग संसाधनों का उपयोग करें
                    
                    Factly, Alt News, और BOOM जैसी वेबसाइटें भारत में झूठे दावों का भंडाफोड़ करने में विशेषज्ञ हैं। जब आप वायरल सामग्री के बारे में अनिश्चित हों, तो ये उत्कृष्ट संसाधन हो सकते हैं।
                """
            ),
            
            // Add more Hindi articles...
            
            // Common Scams
            Article(
                slug = "job-scams",
                title = "नौकरी और रोजगार घोटाले",
                description = "कैसे धोखाधड़ी वाले नौकरी के प्रस्तावों को पहचानें और उनसे बचें",
                image = "article_job_scams",
                category = ArticleCategory.COMMON_SCAMS,
                content = """
                    रोजगार घोटाले नौकरी चाहने वालों को उच्च वेतन और आसान काम के वादों के साथ लक्षित करते हैं - लेकिन वे वास्तव में आपके पैसे या व्यक्तिगत जानकारी के पीछे हैं।
                    
                    ### चेतावनी के संकेत
                    
                    - नौकरियां जो कम काम के लिए असामान्य रूप से उच्च वेतन का वादा करती हैं
                    - उचित साक्षात्कार या पृष्ठभूमि जांच के बिना प्रस्ताव
                    - "प्रशिक्षण" या "प्रमाणन" के लिए भुगतान के अनुरोध
                    - अनचाहे टेक्स्ट संदेशों के माध्यम से आने वाले नौकरी के प्रस्ताव
                    - कंपनियां कॉर्पोरेट ईमेल के बजाय मुफ्त ईमेल सेवाओं (@gmail.com) का उपयोग करती हैं
                    - आधिकारिक संचार में खराब व्याकरण और वर्तनी
                    
                    ### सामान्य योजनाएं
                    
                    - आवेदन शुल्क एकत्र करने वाले नकली नौकरी पोर्टल
                    - घर से काम करने वाले घोटाले जिनमें उपकरण खरीदने की आवश्यकता होती है
                    - "प्लेसमेंट शुल्क" लेने वाली धोखाधड़ी भर्ती एजेंसियां
                    - फर्जी नौकरी आवेदनों के माध्यम से पहचान की चोरी
                    
                    ### खुद को कैसे बचाएं
                    
                    - आवेदन करने से पहले कंपनियों का अच्छी तरह से अनुसंधान करें
                    - नौकरी हासिल करने के लिए कभी भी पैसे न दें
                    - कंपनी की आधिकारिक वेबसाइट पर नौकरी के विज्ञापनों को सत्यापित करें
                    - नौकरी के आवेदनों पर व्यक्तिगत जानकारी के साथ सावधान रहें
                    - सत्यापित नियोक्ता समीक्षाओं के साथ प्रतिष्ठित नौकरी पोर्टल का उपयोग करें
                    
                    ### अगर आपको निशाना बनाया गया है
                    
                    साइबर क्राइम पोर्टल (cybercrime.gov.in) पर धोखाधड़ी की रिपोर्ट करें, उस प्लेटफॉर्म को सूचित करें जहां आपने नौकरी का विज्ञापन पाया था, और अगर आपने वित्तीय जानकारी साझा की है तो अपने बैंक को सचेत करें।
                """
            )
            // Add more Hindi articles...
        )
    }
    
    // Marathi article content
    private fun getMarathiArticles(): List<Article> {
        return listOf(
            // Core Concepts
            Article(
                slug = "psychology-of-misinformation",
                title = "चुकीच्या माहितीमागील मानसशास्त्र",
                description = "आपण खोटी माहिती का विश्वास करतो आणि आपला मेंदू आपल्याला कसा फसवू शकतो",
                image = "article_misinformation",
                category = ArticleCategory.CORE_CONCEPTS,
                content = """
                    आजच्या जोडलेल्या जगात चुकीची माहिती वेगाने पसरते. आपण खोट्या माहितीला का बळी पडतो हे समजून घेणे हे स्वतःचे संरक्षण करण्याचे पहिले पाऊल आहे.
                    
                    ### पुष्टीकरण पूर्वाग्रह
                    
                    आपण आपल्या विद्यमान विश्वासांची पुष्टी करणारी माहिती स्वीकारण्याची आणि त्यांच्याशी विसंगत माहिती नाकारण्याची प्रवृत्ती असते. ही मानसिक प्रवृत्ती आपल्या जगाच्या दृष्टीकोनाशी सुसंगत असलेल्या चुकीच्या माहितीसाठी आपल्याला असुरक्षित बनवते.
                    
                    ### भावनिक प्रतिसाद
                    
                    भीती, राग किंवा आश्चर्य यासारख्या तीव्र भावना निर्माण करणारी सामग्री आपले लक्ष वेधून घेते आणि पडताळणीशिवाय शेअर केली जाण्याची शक्यता अधिक असते.
                    
                    ### पुनरावृत्ती परिणाम
                    
                    जेव्हा आपण एकाच दाव्याला अनेकदा भेटतो, तेव्हा तो परिचित आणि खरा वाटू लागतो - जरी आपल्याला प्रथम सांगितले गेले असेल की ते खोटे आहे. याला "भ्रामक सत्य प्रभाव" म्हणतात.
                    
                    ### सामाजिक प्रमाणीकरण
                    
                    आपण आपल्या परिचयाच्या आणि आदरणीय व्यक्तींनी शेअर केलेल्या माहितीवर विश्वास ठेवतो, ज्यामुळे सामाजिक वर्तुळांमध्ये चुकीच्या माहितीचा प्रसार होऊ शकतो.
                    
                    ### स्वत:चे संरक्षण करणे
                    
                    बातम्या वाचताना आपल्या भावनिक प्रतिक्रियांबद्दल जागरूक रहा. शेअर करण्यापूर्वी माहिती पडताळून पाहण्यासाठी वेळ घ्या. तीव्र भावना निर्माण करण्यासाठी डिझाइन केलेली सामग्री वाटते अशा सामग्रीवर प्रश्न विचारा. आणि लक्षात ठेवा - जर एखादी गोष्ट खरी असण्यासाठी खूप धक्कादायक किंवा परिपूर्ण वाटत असेल, तर ती नसू शकते.
                """
            )
            // Add more Marathi articles...
        )
    }
}
