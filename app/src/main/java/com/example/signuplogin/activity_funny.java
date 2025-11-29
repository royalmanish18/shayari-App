package com.example.signuplogin;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class activity_funny extends AppCompatActivity {

    LinearLayout shayariContainer;
    ImageButton backArrow;
    ScrollView scrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_funny);

        shayariContainer = findViewById(R.id.shayariContainer);
        backArrow = findViewById(R.id.backArrow);

        scrollView = findViewById(R.id.scrollView);
        ImageButton btnScrollTop = findViewById(R.id.btnScrollTop1);


        btnScrollTop.setVisibility(View.GONE);
        scrollView.getViewTreeObserver().addOnScrollChangedListener(() -> {
            if (scrollView.getScrollY() > 300) {
                btnScrollTop.setVisibility(View.VISIBLE);
            } else {
                btnScrollTop.setVisibility(View.GONE);
            }
        });
        btnScrollTop.setOnClickListener(v -> scrollView.smoothScrollTo(0, 0));

        // Shayari list
        List<String[]> shayaris = new ArrayList<>();
        // 😎🔥 50 Funny Shayari – Full Hindi + Emoji Version

        shayaris.add(new String[]{"😂 मोबाइल वाला प्यार", "तेरा प्यार भी मोबाइल जैसा है 📱\nहर दो दिन में लटक जाता है 😩\nनेटवर्क कमजोर, बैटरी खत्म 🔋\nऔर तू बोले – “miss you baby” 😂"});

        shayaris.add(new String[]{"🤣 क्रश का जाल", "वो बोली – “तू अच्छा इंसान है” 😍\nदिल बोला – “अब तो बात बनेगी” 😎\nफिर बोली – “as a brother…” 💔\nऔर मैं बोला – “network busy” 😂"});

        shayaris.add(new String[]{"😜 स्कूल टाइम वाला प्यार", "उसने किताबों में चिट्ठी रखी 📖\nमैंने उसे दिल की master key दी 😍\nवो exam में topper निकली 🧠\nऔर मैं emotional fool बन गया 😂"});

        shayaris.add(new String[]{"🤭 सेल्फी क्वीन", "वो हर फोटो में angel बनती 😇\nfilter लगाके model बनती 📸\nबिना filter जो देखा उसे 😱\nतो mobile ने भी कहा – “error!” 😂"});

        shayaris.add(new String[]{"😆 मम्मी vs क्रश", "Crush बोली – “miss you baby!” 😍\nMummy बोली – “abhi khana kha le!” 🍛\nअब कौन-सी बात मानूँ भाई 😩\nदोनों ही जान लेने पे तुली हैं 😂"});

        shayaris.add(new String[]{"😎 एक्स का attitude", "वो बोली – “तू अब लायक नहीं!” 😏\nमैं बोला – “शुक्र है, बच गया!” 😎\nअब वो Insta पे रील बनाती 😅\nऔर मैं popcorn खाता हूँ 😂"});

        shayaris.add(new String[]{"😂 लव और EMI", "प्यार में सब कहते हैं “दिल देना!” ❤️\nकोई नहीं कहता – “EMI भी भरना!” 💸\nअब दिल तो गया, पैसा भी गया 😩\nलव स्टोरी बनी – “लोन स्टोरी” 😂"});

        shayaris.add(new String[]{"🤣 स्टडी लवर", "मैंने किताब खोली, नींद आ गई 😴\nCrush ने message किया, smile आ गई 😍\nअब समझ नहीं आता – exam दूँ या feelings 😂"});

        shayaris.add(new String[]{"😜 गर्लफ्रेंड का मूड", "कभी हँसती, कभी रोती 😅\nकभी बोलती “बात मत करना!” 😤\n5 मिनट बाद – “baby, online आओ ना!” 🤦‍♂️😂"});

        shayaris.add(new String[]{"😆 प्यार और Data Pack", "तेरा प्यार भी data pack जैसा है 📶\nहर रोज़ खत्म हो जाता है 😩\nमैं रोज़ recharge करूँ, फिर भी 😭\nnetwork “no signal” दिखाता है 😂"});

        shayaris.add(new String[]{"🤭 बॉयफ्रेंड vs बैटरी", "वो बोली – “मैं हमेशा साथ हूँ!” 😍\nफिर बोली – “battery low hai!” 🔋\nअब समझ गया भाई,\nप्यार नहीं, charger चाहिए था 😂"});

        shayaris.add(new String[]{"😎 स्वैग वाला दोस्त", "हम दोस्त ऐसे हैं 🔥\nजो शादी में plate दो बार भरते 😋\nPhoto में cool बनते हैं 😎\nऔर bill आने पर गायब हो जाते 😂"});

        shayaris.add(new String[]{"😂 चैटिंग लवर्स", "वो बोली – “tum online the!” 😏\nमैं बोला – “network glitch tha!” 📶\nअब वो बोले – “block kar diya!” 😭😂"});

        shayaris.add(new String[]{"🤣 जिम वाला लड़का", "वो gym जाती body बनाने 🏋️\nमैं जाता बस selfie खींचने 📸\nउसने बोला – “abs nahi banaye?”\nमैं बोला – “mujhe snacks pasand hai!” 😂"});

        shayaris.add(new String[]{"😜 टेंशन वाली लाइफ", "ज़िंदगी ने मारा stress 😩\nप्यार ने मारा shock ⚡\nअब तो chai भी बोलती ☕\n“beta, sugar कम कर!” 😂"});

        shayaris.add(new String[]{"😆 Crush और Exam", "Crush बोली – “luck nahi lagta?” 😍\nमैं बोला – “exam mein bhi nahi!” 📚\nफिर वो हँसी और बोली – “bechारा!” 😂"});

        shayaris.add(new String[]{"🤭 Online Shopping", "सोचा girlfriend दूँ तोहफ़ा 🎁\nOrder किया – “Diamond ring!” 💍\nParcel आया, निकली “Plastic thing” 😂"});

        shayaris.add(new String[]{"😎 दोस्त का Love Guru", "दोस्त बोला – “प्यार आसान है!” 😏\nमैं बोला – “try kar ke dikha!” 😎\nअब वो रोज़ status डालता है –\n“Bhagwan mujhe wapas de do!” 😂"});

        shayaris.add(new String[]{"😂 Ex का Birthday", "उसका birthday आया 🎂\nDil बोला – “Wish kar de!” ❤️\nDimaag बोला – “Internet off hai!” 😎😂"});

        shayaris.add(new String[]{"🤣 Chat में Confusion", "Main likha – “I love you” 😍\nAuto correct ne likh diya – “I loan you!” 💸\nअब वो भी serious, main bhi curious 😂"});

        shayaris.add(new String[]{"😜 Crush का Reply", "Crush ne reply diya “hmm…” 😏\nDil bola – “bas yahi pyaar hai!” ❤️\nDimaag bola – “nahi re, ignore hai!” 😂"});

        shayaris.add(new String[]{"😆 Love और Petrol", "Pyar aur petrol dono mehenga hai 🛢️\nDono bina limit ke khatam hote 😩\nMain toh ab cycle pe chalta हूँ 🚴😂"});

        shayaris.add(new String[]{"🤭 Social Media Dost", "Facebook pe best friend 😎\nReality me unknown 😶\nLike aur comment ke liye\nSab yahan majdoor 😂"});

        shayaris.add(new String[]{"😎 Crush aur Screenshot", "Crush ne “hi” bola 😍\nDil ne party kar ली 🎉\nPhir उसने “wrong chat” कहा 😭\nScreen shot delete kar diya 😂"});

        shayaris.add(new String[]{"😂 Wifi aur Pyar", "Wifi mila तो world connect 🌍\nPyar mila तो mind disconnect 😂"});

        shayaris.add(new String[]{"🤣 Bhukkad Dost", "Dost बोले – “भाई diet pe हूँ!” 🥗\nPizza आया – “बस ek bite!” 🍕\nPhir pura box gayab 😂"});

        shayaris.add(new String[]{"😜 School Time Crush", "Teacher बोली – “चुप रहो!” 😡\nCrush बोली – “sorry miss!” 😅\nAb miss boli – “cute couple!” 😳😂"});

        shayaris.add(new String[]{"😆 Recharge ka Dard", "Balance khatam, girlfriend naraz 😩\nRecharge karaya, wallet khaali 😭\nAb main bhi bolta – “no outgoing!” 😂"});

        shayaris.add(new String[]{"🤭 Modern Pyar", "Pehle letters likhte थे ✉️\nAb messages भेजते हैं 📱\nFeelings वही, spelling badal गई 😂"});

        shayaris.add(new String[]{"😎 Exam ke Din", "Dil bola – “Crush ko dekh le!” 😍\nDimaag bola – “paper de le!” 😩\nResult bola – “fail ho gaya bhai!” 😂"});

        shayaris.add(new String[]{"😂 Friend aur Chai", "Ek dost bola – “tu meri chai hai!” ☕\nDusra bola – “aur main biscuit!” 🍪\nAur hum teen बोले – “sab free khaane वाले!” 😂"});

        shayaris.add(new String[]{"🤣 Girlfriend ka Logic", "Main bola – “pyaar ek hi baar hota hai!” ❤️\nWoh boli – “network reset kar le!” 😂"});

        shayaris.add(new String[]{"😜 Dosti aur Selfie", "Dost बोले – “ek normal photo!” 😅\nPhir bole – “light thoda badha!” 📸\nAb 45 photo aur ek bhi upload नहीं 😂"});

        shayaris.add(new String[]{"😆 Chat ka Typo", "Main likha – “cute lag rahi ho!” 😍\nAuto correct ne likh दिया – “cut lag rahi ho!” 😭😂"});

        shayaris.add(new String[]{"🤭 Crush aur Memory", "Crush ne bola – “yaad aati हूँ?” 😏\nMain bola – “jab net slow hota है!” 😂"});

        shayaris.add(new String[]{"😎 Pyar aur Sleep", "Pyar ne jagaya 😍\nDard ne सुलाया 😴\nAlarm ne बोला – “ab uth ja bewakoof!” 😂"});

        shayaris.add(new String[]{"😂 Dost ka ATM", "Main ATM gaya paisa निकालने 💸\nDost bola – “ek 100 दे दे!” 😩\nAb wo bolta hai – “mera bhi account teri friendship mein hai!” 😂"});

        shayaris.add(new String[]{"🤣 Credit Card Pyar", "Credit card jaisa pyar tha 💳\nShuru me limit high thi 😍\nAb bill aa गया – dil fry 😂"});

        shayaris.add(new String[]{"😜 Desi Romantic Boy", "Main bola – “teri aankhein chand jaisi 🌙”\nWoh boli – “phir dekh, light off kar!” 😂"});

        shayaris.add(new String[]{"😆 Dosti ka Magic", "Dost बोले – “chal movie dekhte हैं!” 🎬\nMain बोला – “paise?” 💸\nWoh बोला – “online stream hai!” 😂"});

        shayaris.add(new String[]{"🤭 Bhai aur Crush", "Crush boli – “I like funny boys!” 😍\nMain हँसने लगा – “ha ha ha!” 😂\nWoh boli – “tum nahi!” 😭"});

        shayaris.add(new String[]{"😎 Ladki aur Shopping", "Main bola – “kitna lega?” 💸\nWoh boli – “बस ek dress!” 😅\nAb bank bhi bola – “loan reject!” 😂"});

        shayaris.add(new String[]{"😂 Dosti aur Loan", "Dost bola – “5 दिन me lauta dunga!” 😎\n5 saal हो गए – “OTP bhi expire!” 😂"});

        shayaris.add(new String[]{"🤣 Pyar aur Rain", "Woh boli – “baarish me milte हैं!” 🌧️\nMain gaya – “romantic scene बनेगा!” 😍\nWoh आई – “umbrella leke!” 😭😂"});

        shayaris.add(new String[]{"😜 Mirror वाला Boy", "Main mirror me bola – “handsome!” 😎\nMirror बोला – “update pending!” 😂"});

        shayaris.add(new String[]{"😆 Dost ka Breakup", "Woh रो रहा था – “दिल टूटा!” 💔\nMain बोला – “papa ka phone टूटा तो भी इतना नहीं रोया!” 😂"});

        shayaris.add(new String[]{"🤭 Sleep Mode Pyar", "Woh बोली – “मुझसे बात कर!” 😍\nMain बोला – “sleep mode on!” 😴😂"});

        shayaris.add(new String[]{"😎 Mummy aur Phone", "Mummy बोली – “इतना phone मत चला!” 😤\nMain बोला – “crush online है maa!” 😳😂"});

        shayaris.add(new String[]{"😂 Final Bomb", "Woh बोली – “मुझे hero चाहिए!” 😏\nMain बोला – “मैं तो recharge hero हूँ!” 😂🔥"});
// 😂 Funny Shayari Part 8 (1–50)
        shayaris.add(new String[]{"😂 मजेदार दिन", "ज़िंदगी serious लेने से नहीं, हँसने से चलती है! 😄"});
        shayaris.add(new String[]{"🤣 मस्ती टाइम", "पढ़ाई में क्या रखा है, चलो चाय पीते हैं और भविष्य पर चर्चा करते हैं! ☕😜"});
        shayaris.add(new String[]{"😆 फुल टाइम कॉमेडी", "चेहरे पे मुस्कान रखो, वरना दुनिया 'sad status' समझ लेगी! 😂"});
        shayaris.add(new String[]{"😜 आलस की हद", "अलार्म ने तो सुबह उठा दिया, पर दिल ने कहा – सो जा बेटा, दुनिया झूठी है! 🛌🤣"});
        shayaris.add(new String[]{"😄 पेट पकड़ हँसी", "कसम से हँसी सबसे सस्ती दवा है, और मेरे जोक्स उसका overdose! 💊🤣"});
        shayaris.add(new String[]{"🤣 मूड खराब", "मूड खराब था, दर्पण में देखा... हँसी आ गई! 😜"});
        shayaris.add(new String[]{"😆 अनमोल सलाह", "हमसे अक़्ल की उम्मीद मत रखना, हम तो memes में PhD हैं! 📱😂"});
        shayaris.add(new String[]{"😂 फ्री टाइम", "जब कुछ समझ ना आए, बस हँस लो... लोग सोचेंगे ज़िंदगी sorted है! 🤣"});
        shayaris.add(new String[]{"😜 टेंशन फ्री", "टेंशन तो WiFi की तरह है — जहाँ पकड़ो वहीं से कट जाती है! 📶😆"});
        shayaris.add(new String[]{"🤣 Exam की याद", "Exam में paper देखकर दिल बोला – अच्छा मज़ाक था भाई! 📚😂"});
        shayaris.add(new String[]{"😅 बजट का हाल", "सैलरी आई, तीन दिन हँसी, फिर बाकी महीने चाय बिना शक्कर की! ☕😭"});
        shayaris.add(new String[]{"😆 सुबह की शुरुआत", "सुबह उठते ही ऐसा लगता है – नींद अभी incomplete थी! 💤😂"});
        shayaris.add(new String[]{"🤣 दोस्ती और जोक", "दोस्त अगर दुखी है तो joke मारो, और अगर खुश है तो और बड़ा joke मारो! 🤣"});
        shayaris.add(new String[]{"😜 सोशल मीडिया", "Facebook ने सिखाया कि लाइक से ज़िंदगी नहीं बदलती! 😂"});
        shayaris.add(new String[]{"😆 रिलेशनशिप गोल", "वो बोली – मुझे honest लड़के पसंद हैं, मैंने कहा – झूठ बोल रही हो न? 🤭"});
        shayaris.add(new String[]{"🤣 सच्चाई", "हम gym नहीं जाते क्योंकि dumbbell हमसे जलते हैं! 🏋️‍♂️😜"});
        shayaris.add(new String[]{"😂 Online क्लास", "Online क्लास में camera off, नींद on! 💻😴"});
        shayaris.add(new String[]{"😅 फोन की battery", "फोन की battery और patience – दोनों जल्दी खत्म हो जाते हैं! 🔋😂"});
        shayaris.add(new String[]{"🤣 दिल से आलसी", "मैं नहीं सोता, मैं बस recharge होता हूँ! 🔄😴"});
        shayaris.add(new String[]{"😆 टॉपर दोस्त", "टॉपर्स वो होते हैं जो टीचर की मज़ाक भी note कर लेते हैं! 📒🤣"});
        shayaris.add(new String[]{"😂 छुट्टी वाला दिन", "Sunday का दिन इतना प्यारा लगता है, Monday तक mood खराब रहता है! 😴☕"});
        // 😂 Funny Shayari Part 8 (51–100)
        shayaris.add(new String[]{"😆 आलस की पराकाष्ठा", "काम करने का मन तो करता है,\nपर मन नहीं मानता! 😜"});
        shayaris.add(new String[]{"🤣 खाने का प्यार", "खाना मेरी कमजोरी नहीं, मेरी ज़िंदगी का मकसद है! 🍕😂"});
        shayaris.add(new String[]{"😅 टाइम पास", "टाइम पास करने के लिए मोबाइल नहीं, वाई-फाई चाहिए! 📱🤣"});
        shayaris.add(new String[]{"😂 भूलने की बीमारी", "पढ़ाई करते ही नींद आती है,\nनींद में syllabus याद आता है! 📚😴"});
        shayaris.add(new String[]{"😜 सच्चा प्यार", "वो बोलती थी – तुम बदल गए हो,\nमैं बोला – network problem है! 📶🤣"});
        shayaris.add(new String[]{"🤣 रिश्ता गोलमाल", "उसने कहा – I miss you,\nमैं बोला – recharge खत्म है! 💔😂"});
        shayaris.add(new String[]{"😆 भाई की फिलॉसफी", "लाइफ़ का एक ही rule है –\nकुछ भी करो, पर selfie ज़रूर लो! 🤳🤣"});
        shayaris.add(new String[]{"😄 हँसी का कारण", "हँसना ज़रूरी है, वरना लोग सोचेंगे कि शादी हो गई है! 💍😂"});
        shayaris.add(new String[]{"😂 स्कूल की यादें", "स्कूल में टीचर ने पूछा – कौन महान है?\nबच्चा बोला – जो छुट्टी बढ़ा दे! 🤣"});
        shayaris.add(new String[]{"🤣 Lazy इंसान", "सुबह-सुबह उठने वालों से एक सवाल –\nनींद में क्या कमी रह गई थी? 😴"});
        shayaris.add(new String[]{"😜 दोस्त की शादी", "दोस्त की शादी हो और DJ न बजे,\nतो वो शादी नहीं, मीटिंग लगती है! 💃🤣"});
        shayaris.add(new String[]{"😆 परीक्षा का डर", "Exam का डर ऐसा है,\nजैसे बॉस की नज़रों में फँस जाना! 😂"});
        shayaris.add(new String[]{"🤣 चाय का कमाल", "एक कप चाय और सारी problem गायब! ☕😄"});
        shayaris.add(new String[]{"😜 Mobile Addiction", "फोन से इतना प्यार हो गया है,\nकि अब चार्जर से रिश्ते बन गए हैं! 🔌😂"});
        shayaris.add(new String[]{"😅 भूखा इंसान", "भूख लगना कोई पाप नहीं,\nपर किचन खाली होना गुनाह है! 🍽️😆"});
        shayaris.add(new String[]{"😂 Love Story Fail", "उसने कहा – तुम perfect हो,\nफिर next day किसी और के साथ perfect दिखी! 💔🤣"});
        shayaris.add(new String[]{"🤣 मौसी की शादी", "शादी में खाना इतना खाया,\nकि DJ वाले ने कहा – अगला track 'Heavy Weight' चलेगा! 💃😅"});
        shayaris.add(new String[]{"😄 Lazy Sunday", "Sunday को उठने का मन नहीं करता,\nक्योंकि सपना भी छुट्टी पर होता है! 💤😂"});
        shayaris.add(new String[]{"😆 ऑफिस वाला दुख", "Boss बोला – जल्दी आओ!\nमैं बोला – सपना देख रहा हूँ, disturb मत करो! 🤣"});
        shayaris.add(new String[]{"😜 बैंक बैलेंस", "Bank balance और बाल – दोनों ही घटते जा रहे हैं! 💸😂"});
        shayaris.add(new String[]{"😂 टूटे दिल की हँसी", "वो गई तो गई, अब तो Netflix ही सच्चा साथी है! 📺🤣"});
        shayaris.add(new String[]{"😅 फ्री WiFi", "फ्री WiFi दिखते ही हम मुस्कुरा देते हैं,\nजैसे पुराना प्यार मिल गया हो! 📶💞"});
        shayaris.add(new String[]{"🤣 Exam Strategy", "सवाल आता है 10 नंबर का,\nहम जवाब देते हैं – 10 शब्दों का! 😜"});
        shayaris.add(new String[]{"😆 शॉपिंग का झंझट", "शॉपिंग में पैसे नहीं, हिम्मत लगती है! 🛍️😂"});
        shayaris.add(new String[]{"😂 Girlfriend Logic", "वो बोली – 'तुम change हो गए हो!'\nमैं बोला – 'Software update हुआ है!' 🤖🤣"});
        shayaris.add(new String[]{"🤣 Tea Lover", "कसम से, जो चाय नहीं पीता,\nउसका दिल जरूर पत्थर का होता है! ☕😂"});
        shayaris.add(new String[]{"😅 वजन का राज़", "वज़न बढ़ने की असली वजह –\nखाना, पीना और जीना! 🍔🤣"});
        shayaris.add(new String[]{"😜 Hair Fall", "बाल झड़ते हैं मगर नसीब नहीं! 🧴😂"});
        shayaris.add(new String[]{"😆 बिजली का बिल", "बिल देखकर दिल बोला –\n'इतना तो रिश्ता भी महंगा नहीं होता!' ⚡🤣"});
        shayaris.add(new String[]{"😂 वक़्त का असर", "पहले Crush दिखता था,\nअब बिजली का बिल दिखता है! 💔😅"});
        shayaris.add(new String[]{"🤣 आलस की ताकत", "जो सुबह उठ जाए वो इंसान,\nजो दोबारा सो जाए वो महान! 😴"});
        shayaris.add(new String[]{"😆 Gym Plan", "Gym जाने का plan हर सोमवार बनता है,\nऔर हर मंगलवार खत्म हो जाता है! 🏋️‍♂️😂"});
        shayaris.add(new String[]{"😅 खाना Overdose", "कसम से खाना नहीं खाता,\nखाना मुझे खा जाता है! 🍕🤣"});
        shayaris.add(new String[]{"😂 शादी का डर", "शादी एक ऐसी जगह है,\nजहाँ 'हाँ' बोलते ही आज़ादी खत्म! 💍🤣"});
        shayaris.add(new String[]{"😜 मूड स्विंग", "मूड खराब नहीं होता,\nबस battery low हो जाती है! 🔋😆"});
        shayaris.add(new String[]{"🤣 मम्मी का प्यार", "मम्मी बोले – खाना खा ले बेटा,\nवरना मोबाइल छीन लूँगी! 😜"});
        shayaris.add(new String[]{"😂 टूटी नींद", "नींद खुली तो देखा –\nAlarm भी मुझसे नाराज़ था! 😴🤣"});
        shayaris.add(new String[]{"😆 टेंशन का इलाज", "टेंशन का एक ही इलाज –\nभोजन और मज़ाक! 🍛😂"});
        shayaris.add(new String[]{"🤣 Traffic Jam", "Traffic ऐसा है कि लग रहा –\nरिश्ते भी यही फँसे होंगे! 🚗😅"});
        shayaris.add(new String[]{"😄 खाना बचाओ", "जब तक खाना है, तब तक उम्मीद है! 🍲🤣"});
        shayaris.add(new String[]{"😂 दोस्त की बात", "दोस्त बोले – प्यार में धोखा मिला!\nमैं बोला – 'Discount समझ ले भाई!' 😜"});
        shayaris.add(new String[]{"🤣 Online Shopping", "Online shopping में कपड़े फिट नहीं आते,\nपर disappointment perfect होती है! 📦😅"});
        shayaris.add(new String[]{"😆 Budget Plan", "बजट बनाने से पहले ही जेब खाली मिलती है! 💸😂"});
        shayaris.add(new String[]{"😅 Study Mode", "पढ़ाई शुरू करने का मन किया,\nफिर Facebook ने बुला लिया! 📱🤣"});
        shayaris.add(new String[]{"😂 Network Problem", "Signal गया तो ज़िंदगी भी offline लगने लगी! 📶😆"});
        shayaris.add(new String[]{"🤣 Selfie Expert", "Selfie लेने की भी एक कला है,\nवरना DP पुरानी लगती है! 🤳😂"});
        shayaris.add(new String[]{"😜 Motivation", "Life में tension मत लो,\nNetflix चालू करो और हँस लो! 📺😄"});
        shayaris.add(new String[]{"😆 Lazy Boy", "मेहनत का फल बाद में मिलता है,\nइसलिए हम इंतज़ार कर रहे हैं! 😴🍌"});
        shayaris.add(new String[]{"😂 दोस्ती और खाना", "दोस्तों के बिना खाना फीका,\nऔर खाने के बिना दोस्त अधूरे! 🍔🤣"});
        shayaris.add(new String[]{"😄 सच्चा आलसी", "जो काम कल पर टाल दे,\nवो इंसान नहीं – legend है! 😎😆"});
// 😂 Funny Shayari Part 8 (101–150)
        shayaris.add(new String[]{"🤣 आलस का टैलेंट", "हम इतने आलसी हैं कि motivation भी सो जाता है! 💤😂"});
        shayaris.add(new String[]{"😜 Exam का डर", "Paper देखकर दिल बोला – सवाल कौन है और मैं कौन हूँ? 🤣"});
        shayaris.add(new String[]{"😂 WiFi का प्यार", "WiFi चला गया तो दिल भी offline हो गया! 📶💔"});
        shayaris.add(new String[]{"😆 Girlfriend का मूड", "वो बोली – बात करना बंद करो!\nमैं बोला – Network problem solved! 😜"});
        shayaris.add(new String[]{"🤣 रिश्तों का हाल", "दोस्तों का status देखकर लगता है – सब Hero बन गए हैं! 🎬😂"});
        shayaris.add(new String[]{"😄 बारिश और चाय", "बारिश में चाय का मज़ा और गपशप का level – दोनों unlimited! ☕🌧️"});
        shayaris.add(new String[]{"😂 Mobile का नशा", "मोबाइल हाथ से छूटे तो लगता है जैसे ज़िंदगी खत्म हो गई! 📱🤣"});
        shayaris.add(new String[]{"😅 नींद का प्यार", "रात में नींद नहीं आती, सुबह उठने की बारी आती है! 🛏️😜"});
        shayaris.add(new String[]{"🤣 Recharge Problem", "Love life भी वैसे ही चल रही है जैसे Jio का network! 📶😆"});
        shayaris.add(new String[]{"😆 Funny Reality", "हम वो हैं जो selfie में भी caption सोचने में टाइम लगाते हैं! 🤳😂"});
        shayaris.add(new String[]{"😜 Pizza Lover", "Pizza खा-खा कर पेट नहीं, दिल बड़ा हुआ है! 🍕🤣"});
        shayaris.add(new String[]{"😂 दोस्त की सलाह", "दोस्त बोले – काम कर!\nमैं बोला – WiFi नहीं है भाई! 😎"});
        shayaris.add(new String[]{"🤣 Shopping Love", "Online shopping में दिल देता हूँ, refund कभी नहीं आता! 📦😭"});
        shayaris.add(new String[]{"😅 Study Plan", "पढ़ाई की planning हर सोमवार शुरू होती है और मंगलवार खत्म! 📚😂"});
        shayaris.add(new String[]{"😄 कॉमेडी जोक", "हमसे जो भी मिला, हँसकर गया – फिर बाद में रोया! 🤣"});
        shayaris.add(new String[]{"😂 Movie का असर", "Action फिल्म देखकर workout करने का मन हुआ, फिर नींद आ गई! 💤💪"});
        shayaris.add(new String[]{"😆 Boss की मीटिंग", "मीटिंग में ऐसा अभिनय करते हैं जैसे समझ रहे हों! 📊😂"});
        shayaris.add(new String[]{"🤣 सैलरी का सच", "सैलरी आती है, देखती है माहौल और चली जाती है! 💸😜"});
        shayaris.add(new String[]{"😜 Traffic का गुस्सा", "Traffic ऐसा है कि patience भी बोलता है – ‘Main resign karta hoon!’ 🚗🤣"});
        shayaris.add(new String[]{"😅 Workout Failure", "Workout किया, selfie ली, caption डाला – ‘Feeling fit’\nबस फिटिंग वही की वही! 😂"});
        shayaris.add(new String[]{"😂 Kitchen Disaster", "खाना बनाने गया था, अब मम्मी ‘Fire Brigade’ बुला रही हैं! 🔥😆"});
        shayaris.add(new String[]{"😆 Sunday की रात", "Sunday की रात सबसे डरावनी होती है – Monday का भूत आ जाता है! 😴😂"});
        shayaris.add(new String[]{"🤣 Cooking Skill", "रोटी गोल नहीं बनी, पर experience priceless है! 🍪😂"});
        shayaris.add(new String[]{"😜 Doctor की सलाह", "Doctor बोला – हँसा करो!\nमैं बोला – EMI देखो, हँसी चली गई! 💸🤣"});
        shayaris.add(new String[]{"😂 True Love", "सच्चा प्यार वो होता है जो खाना शेयर करे! 🍔💞"});
        shayaris.add(new String[]{"😅 Gym Membership", "Gym का membership लिया था,\nअब guilt free सोता हूँ! 🛌😜"});
        shayaris.add(new String[]{"🤣 TikTok Days", "TikTok गया, पर हमारी acting अब भी कायम है! 🎭😂"});
        shayaris.add(new String[]{"😆 Mobile Heat", "मोबाइल गरम हुआ, हमने सोचा – feelings आ गईं! 🔥🤣"});
        shayaris.add(new String[]{"😂 Date Fail", "Date पे गया, bill देखकर दिल टूट गया! 💔💵"});
        shayaris.add(new String[]{"😜 Chai Addiction", "चाय के बिना सुबह अधूरी लगती है,\nजैसे WiFi बिना data! ☕📶"});
        shayaris.add(new String[]{"🤣 Public Transport", "Bus में ऐसी भीड़ थी कि खुद से ही दोस्ती हो गई! 🚌😂"});
        shayaris.add(new String[]{"😄 Overthinking", "Overthinking का इलाज ढूँढते-ढूँढते फिर वही सोचने लगा! 🤯🤣"});
        shayaris.add(new String[]{"😂 Relationship Math", "Love में सिर्फ feelings नहीं, calculation भी चलती है! 🧮💞"});
        shayaris.add(new String[]{"😆 Bank Balance", "ATM में balance देखने गया, machine भी हँस दी! 💸🤣"});
        shayaris.add(new String[]{"😅 Alarm Clock", "Alarm हर दिन कोशिश करता है, मैं हर दिन जीत जाता हूँ! ⏰😎"});
        shayaris.add(new String[]{"😂 Hair Loss", "बाल झड़ने लगे हैं, अब हवा भी मज़ाक उड़ाती है! 💨😅"});
        shayaris.add(new String[]{"🤣 Study Routine", "पढ़ाई शुरू करने गया, WiFi connect हो गया! 📚📶"});
        shayaris.add(new String[]{"😜 Festival Mood", "Diwali पे सफाई ज़रूरी नहीं, बस दिखावा चाहिए! 🧹😂"});
        shayaris.add(new String[]{"😆 Sleep Mode", "मैं lazy नहीं हूँ, बस energy-saving mode में हूँ! 💤💡"});
        shayaris.add(new String[]{"😂 Morning Quote", "सुबह उठो तो सोचो – ‘अभी भी नींद बाकी है!’ 😂"});
        shayaris.add(new String[]{"🤣 Budget Over", "बजट बनाया था, शॉपिंग ने धोखा दे दिया! 🛍️😆"});
        shayaris.add(new String[]{"😄 Family WhatsApp", "Family group पे message आता है – ‘Good Morning’ 200 बार! ☀️😂"});
        shayaris.add(new String[]{"😂 Reality Check", "Love story तो बनी नहीं,\nपर memes viral हो गए! 😜"});
        shayaris.add(new String[]{"🤣 Confusion", "दिमाग इतना तेज़ है कि खुद को ही समझ नहीं आता! 🤯😂"});
        shayaris.add(new String[]{"😆 Monday Blues", "Monday को देखकर ही दिल बोलता है – छुट्टी चाहिए! 😭"});
        shayaris.add(new String[]{"😅 Girlfriend Shock", "वो बोली – तुम मेरे hero हो!\nमैं बोला – तो villain कौन है? 🤣"});
        shayaris.add(new String[]{"😂 Sleep Lover", "नींद से मेरा रिश्ता पुराना है,\nहर सुबह breakup हो जाता है! 💤💔"});
        shayaris.add(new String[]{"🤣 Final Truth", "हम वो हैं जो selfies से नहीं, snacks से खुश रहते हैं! 🍟😄"});
        shayaris.add(new String[]{"😆 Full Stop", "Life में tension मत लो,\nComedy को punctuation बना लो! 😂"});
        shayaris.add(new String[]{"😄 Friendship Joke", "दोस्त बोले – सच्चे प्यार की तलाश है!\nमैं बोला – भूख मिटा पहले भाई! 🍔🤣"});
// 😂 Funny Shayari Part 9 (151–200)
        shayaris.add(new String[]{"🤣 Online Class", "Teacher बोले – कोई doubt है?\nमैं बोला – हाँ, ये class क्यों हो रही है? 😂"});
        shayaris.add(new String[]{"😜 School Memories", "Exam में ऐसा लिखा कि teacher भी emotional हो गई! 📚🤣"});
        shayaris.add(new String[]{"😂 Girlfriend Demand", "वो बोली – surprise दो!\nमैंने बोला – recharge करा दो! 😆"});
        shayaris.add(new String[]{"😅 Foodie Life", "खाने का शौक इतना है कि mirror भी पूछता है – फिर से तू? 🍔🤣"});
        shayaris.add(new String[]{"🤣 Work From Home", "Work से ज़्यादा network को sambhalna पड़ता है! 💻😂"});
        shayaris.add(new String[]{"😜 Confidence Level", "Confidence इतना है कि result आने से पहले ही celebrate कर लेते हैं! 🥳😂"});
        shayaris.add(new String[]{"😂 Study Mood", "पढ़ाई का mood ऐसा है जैसे WiFi – आता है, चला जाता है! 📶😆"});
        shayaris.add(new String[]{"😅 Honest Boy", "मैं इतना honest हूँ कि lie detector भी bored हो जाता है! 🤥😂"});
        shayaris.add(new String[]{"🤣 Dream Job", "सपनों की नौकरी मिली नहीं, पर sleep full-time चल रही है! 😴💼"});
        shayaris.add(new String[]{"😆 Exam Writing", "Paper में इतना लिखा कि खुद पढ़ नहीं पाया! ✍️🤣"});
        shayaris.add(new String[]{"😂 Social Media King", "Post डाला – 2 like आए,\nफिर भी ego full power में! 💪🤣"});
        shayaris.add(new String[]{"😜 Dance Talent", "Dance में ऐसे moves करता हूँ कि floor भी confuse हो जाता है! 💃😂"});
        shayaris.add(new String[]{"🤣 Relatives Talk", "रिश्तेदार पूछते हैं – क्या कर रहे हो बेटा?\nमैं बोला – patience! 😜"});
        shayaris.add(new String[]{"😆 Gym Motivation", "पहले दिन gym गया, दूसरे दिन उठ नहीं पाया! 💪😂"});
        shayaris.add(new String[]{"😂 Online Shopping", "Product आया कुछ और, refund गया किसी और को! 📦🤣"});
        shayaris.add(new String[]{"😅 Morning Struggle", "Alarm बजता है, मैं सोचता हूँ – ज़िंदगी क्या है? ⏰😂"});
        shayaris.add(new String[]{"🤣 Food Reaction", "Pizza देखकर दिल नहीं, पेट मुस्कुराता है! 🍕😜"});
        shayaris.add(new String[]{"😜 Forgetful Boy", "Password भूल गया, अब memory भी uninstall हो गई! 🤯😂"});
        shayaris.add(new String[]{"😂 Chill Life", "Life simple है – खाना, सोना, memes देखना! 😎🤣"});
        shayaris.add(new String[]{"😆 Shopping Queen", "Shopping करते वक्त maths fail हो जाता है! 🛍️😅"});
        shayaris.add(new String[]{"🤣 Cricket Love", "Bat हाथ में लिया तो ball ने भागना सीख लिया! 🏏😂"});
        shayaris.add(new String[]{"😄 Lazy Sunday", "Sunday का plan – कुछ नहीं करना और proudly करना! 💤😜"});
        shayaris.add(new String[]{"😂 Cooking Disaster", "Recipe YouTube की, result horror movie जैसा! 🍳🤣"});
        shayaris.add(new String[]{"🤣 Hair Style", "बाल ऐसे उड़ते हैं जैसे dreams उड़ गए हों! 💨😂"});
        shayaris.add(new String[]{"😆 Romantic Fail", "वो बोली – I love you!\nमैं बोला – who, me? 😳🤣"});
        shayaris.add(new String[]{"😜 Recharge Time", "Recharge खत्म, अब love भी limited validity वाला! 📱😂"});
        shayaris.add(new String[]{"😂 Family Drama", "घर में इतना drama चलता है कि Netflix भी jealous है! 🎬🤣"});
        shayaris.add(new String[]{"🤣 Travel Story", "Trip की planning हर बार होती है – cancel! ✈️😂"});
        shayaris.add(new String[]{"😅 Boss Call", "Boss का phone देखकर दिल की battery low हो जाती है! 📞💔"});
        shayaris.add(new String[]{"😂 Health Advice", "Doctor बोला – diet करो!\nमैं बोला – pizza भी तो vegetable है! 🍕🤣"});
        shayaris.add(new String[]{"😆 Chat Problem", "‘Typing…’ देख-देख के feelings confuse हो जाती हैं! 💬😜"});
        shayaris.add(new String[]{"🤣 Reality Shock", "Expectation – Hero entry!\nReality – slippers में entry! 😆"});
        shayaris.add(new String[]{"😜 Food Lovers", "खाने की खुशबू से ही motivation मिल जाता है! 🍛😂"});
        shayaris.add(new String[]{"😂 Roommates", "Room clean करने की planning हर weekend fail हो जाती है! 🧹🤣"});
        shayaris.add(new String[]{"😅 Love Proposal", "वो बोली – तुम perfect हो!\nमैं बोला – auto correct on था क्या? 😜"});
        shayaris.add(new String[]{"🤣 Bunk Life", "College bunk किया, फिर घर पे पकड़े गए! 🎓😂"});
        shayaris.add(new String[]{"😆 Sleep Goals", "नींद आती है, dreams जाते हैं, alarm जीत जाता है! ⏰🤣"});
        shayaris.add(new String[]{"😂 Shopping Bill", "Bill देखकर realization हुआ – discount धोखा था! 🛒😅"});
        shayaris.add(new String[]{"🤣 Festival Spirit", "Holi पे इतने रंग खाए कि पहचान ही नहीं पाया खुद को! 🎨😂"});
        shayaris.add(new String[]{"😜 Phone Battery", "Battery 1% और attitude 100%! 🔋😎"});
        shayaris.add(new String[]{"😂 Girlfriend Mood", "वो बोली – तुम बदल गए!\nमैं बोला – update आया था! 🤣"});
        shayaris.add(new String[]{"😅 Study Excuse", "पढ़ाई बाद में, पहले notes को ढूँढते हैं! 📚😂"});
        shayaris.add(new String[]{"🤣 Time Management", "काम बाद में, procrastination पहले आता है! 🕒😆"});
        shayaris.add(new String[]{"😆 Pet Love", "कुत्ता देखकर खुशी, इंसान देखकर confusion! 🐶🤣"});
        shayaris.add(new String[]{"😂 Office Work", "Workload इतना कि laptop भी रोने लगा! 💻😭"});
        shayaris.add(new String[]{"🤣 Phone Storage", "Storage full, emotions empty! 📱😅"});
        shayaris.add(new String[]{"😜 Sleepy Head", "सुबह उठने की कोशिश history में दर्ज है! 😂"});
        shayaris.add(new String[]{"😂 Motivation Quote", "‘Never give up!’ – मैंने alarm को कहा! ⏰🤣"});
        shayaris.add(new String[]{"😅 Online Dating", "Profile picture देखी – reality shock मिला! 🤣"});
        shayaris.add(new String[]{"🤣 Friendship Bond", "दोस्त बोले – time pass करते हैं,\nऔर दिन निकल गया! 😂"});
        shayaris.add(new String[]{"😆 Weekend Plan", "Plan बना – movie, chill, pizza…\nReality – laundry! 🧺🤣"});
        shayaris.add(new String[]{"😂 Honest Opinion", "दिल साफ है, बस phone screen नहीं! 😜"});
// 😂 Funny Shayari Part 10 (201–250)
        shayaris.add(new String[]{"🤣 Sleep Problem", "रात को नींद नहीं आती, दिन में आती भी है तो काम याद आता है! 💤😜"});
        shayaris.add(new String[]{"😆 Relationship Update", "वो बोली – space दो!\nमैंने बोला – WiFi भी नहीं है! 📶🤣"});
        shayaris.add(new String[]{"😂 Lazy Person", "इतना lazy हूँ कि inspiration भी बोलता है – बाद में मिलते हैं! 😅"});
        shayaris.add(new String[]{"😜 Coffee Time", "Coffee इतनी strong थी कि आँखें खुलीं और reality भी! ☕😂"});
        shayaris.add(new String[]{"🤣 Lockdown Days", "Lockdown में वजन बढ़ा इतना कि Zoom ने भी पहचानने से मना कर दिया! 😆"});
        shayaris.add(new String[]{"😄 Barber Talk", "बाल कटवाने गया था, अब attitude भी कट गया! 💇‍♂️😂"});
        shayaris.add(new String[]{"😂 Phone Addiction", "फोन छोड़ नहीं सकता, जैसे Netflix छोड़ नहीं सकता! 📱🎬"});
        shayaris.add(new String[]{"😅 Family Dinner", "Dinner table पे discussion से ज़्यादा lecture चलता है! 🍽️🤣"});
        shayaris.add(new String[]{"🤣 Online Exam", "Google और मैं – सबसे सच्ची जोड़ी परीक्षा में! 💻😜"});
        shayaris.add(new String[]{"😆 Selfie Lover", "Selfie इतनी ली कि front camera resign देना चाहता है! 🤳😂"});
        shayaris.add(new String[]{"😂 College Life", "Attendance 30%, attitude 100%! 🎓😎"});
        shayaris.add(new String[]{"😅 Monday Feeling", "सोमवार ऐसा लगता है जैसे ज़िंदगी का software error दे गया! 💻😭"});
        shayaris.add(new String[]{"🤣 Over Smart", "इतना smart हूँ कि खुद को ही confuse कर देता हूँ! 🧠😜"});
        shayaris.add(new String[]{"😆 Diet Plan", "Diet शुरू किया था, pizza ने sabotage कर दिया! 🍕😂"});
        shayaris.add(new String[]{"😂 Bus Travel", "Bus में ऐसे खड़े थे जैसे Titanic का last scene चल रहा हो! 🚌🤣"});
        shayaris.add(new String[]{"🤣 Relatives Visit", "रिश्तेदार आते हैं तो WiFi का password छिपाना पड़ता है! 🔐😂"});
        shayaris.add(new String[]{"😜 Broken Charger", "Charger टूटा नहीं, दिल टूटा है! ⚡😭"});
        shayaris.add(new String[]{"😂 Boss Mood", "Boss बोले – work fast!\nमैं बोला – WiFi slow है! 😅"});
        shayaris.add(new String[]{"😆 Birthday Party", "Cake काटा इतना कि calories ने party छोड़ दी! 🎂🤣"});
        shayaris.add(new String[]{"🤣 TV Remote", "TV remote खो गया, अब exercise बढ़ गई! 📺😂"});
        shayaris.add(new String[]{"😅 Bunk Masters", "Class bunk किया, teacher ने online call कर लिया! 📞😜"});
        shayaris.add(new String[]{"😂 Charger Fight", "घर में सबसे बड़ा झगड़ा – किसका charger कौन ले गया! ⚡🤣"});
        shayaris.add(new String[]{"🤣 Dream Life", "Dream में करोड़पति, reality में data pack भी खत्म! 😂"});
        shayaris.add(new String[]{"😆 Funny Quotes", "ज़िंदगी छोटी नहीं, mobile की battery छोटी है! 🔋😅"});
        shayaris.add(new String[]{"😂 Travel Goals", "Travel करने निकले थे, traffic ने welcome किया! 🚗🤣"});
        shayaris.add(new String[]{"🤣 Boss Appreciation", "Boss बोला – good job!\nमैं shock में था पूरे दिन! 😳😂"});
        shayaris.add(new String[]{"😅 Relatable Truth", "जब मम्मी बोलें – 'बस 2 मिनट' मतलब 20 मिनट fix! ⏳😂"});
        shayaris.add(new String[]{"😂 Alarm Snooze", "Alarm हर बार हार जाता है, नींद unbeatable champion है! 💤🏆"});
        shayaris.add(new String[]{"🤣 Old Memories", "School में punishment भी group activity लगती थी! 😜😂"});
        shayaris.add(new String[]{"😆 Movie Plan", "Plan बना Friday का, ticket मिली Monday की! 🎬🤣"});
        shayaris.add(new String[]{"😂 Relationship Status", "Battery low, emotions high! ⚡💞"});
        shayaris.add(new String[]{"😅 Gym Resolution", "New year में gym join, February तक सिर्फ photoshoot! 💪🤣"});
        shayaris.add(new String[]{"🤣 Funny Excuse", "Teacher – late क्यों आए?\nमैं – time से जल्दी निकल गया था! ⏰😂"});
        shayaris.add(new String[]{"😆 Pet Talks", "कुत्ते को देखा, बोला – तू तो lucky है, exam नहीं देता! 🐶🤣"});
        shayaris.add(new String[]{"😂 Haircut Fail", "Haircut ऐसा कि mirror भी shocked है! 💇‍♂️😅"});
        shayaris.add(new String[]{"🤣 Morning Struggle", "सुबह उठने की कोशिश epic fail होती है! 😴😂"});
        shayaris.add(new String[]{"😜 Office Meme", "Work load बढ़ा, motivation घटा! 📉😂"});
        shayaris.add(new String[]{"😂 Network Lag", "Network इतना slow कि message भी सो जाता है! 📶😴"});
        shayaris.add(new String[]{"😅 Self Control", "Burger देखा, diet plan भाग गया! 🍔🤣"});
        shayaris.add(new String[]{"🤣 Shopping Sale", "Sale देखी – जरूरत भूल गया! 🛍️😂"});
        shayaris.add(new String[]{"😆 Broken Heart", "वो बोली – busy हूँ!\nमैं बोला – battery charge कर लो पहले! 😜"});
        shayaris.add(new String[]{"😂 Auto Rickshaw", "Auto वाले का meter हमेशा moon mission पे होता है! 🚀🤣"});
        shayaris.add(new String[]{"🤣 Sleep Mode", "Phone नहीं, मैं खुद sleep mode में रहता हूँ! 💤😄"});
        shayaris.add(new String[]{"😆 Cold Season", "ठंड ऐसी कि motivation भी blanket में छिप गया! 🧣😂"});
        shayaris.add(new String[]{"😂 Online Payment", "UPI failed, heart attack successful! 💸😜"});
        shayaris.add(new String[]{"🤣 Group Chat", "Group में message भेजा – seen by all, reply by none! 📱😂"});
        shayaris.add(new String[]{"😅 Weekend Sleep", "Weekend का मतलब – दो दिन का bed rest festival! 🛏️🤣"});
        shayaris.add(new String[]{"😂 Fast Food Love", "Fast food इतना खाया कि body slow हो गई! 🍟😂"});
        shayaris.add(new String[]{"🤣 Selfie Time", "Light सही, angle सही – face ही problem है! 🤳🤣"});
// 😂 Funny Shayari Part 11 (251–300)
        shayaris.add(new String[]{"🤣 Online Order", "Order कुछ और किया था, आया कुछ और – surprise everyday! 📦😂"});
        shayaris.add(new String[]{"😜 Study Plan", "पढ़ाई की planning बहुत बार हुई,\nबस execution नहीं हुआ! 📚😆"});
        shayaris.add(new String[]{"😂 Sleeping Habit", "सोने में कोई competition होता तो gold medal मेरा होता! 🥇💤"});
        shayaris.add(new String[]{"😅 Diet Control", "Diet control की कोशिश की, fridge ने sabotage कर दिया! 🧁🤣"});
        shayaris.add(new String[]{"🤣 Work Pressure", "Work इतना है कि break लेना भी guilt trip लगता है! 💻😜"});
        shayaris.add(new String[]{"😆 Friendship Rule", "दोस्त वो जो गलती में साथ दे, और पकड़े जाने पर हँसे! 🤣"});
        shayaris.add(new String[]{"😂 Mobile Love", "फोन गिरा नहीं, दिल गिर गया! 📱💔"});
        shayaris.add(new String[]{"😅 Overthinking Mode", "एक message से पूरी story बना लेता हूँ! 💬😂"});
        shayaris.add(new String[]{"🤣 Pizza Lovers", "Pizza देखकर दिल तो नहीं, diet जरूर टूट जाता है! 🍕🤣"});
        shayaris.add(new String[]{"😆 Late Night Talks", "रात को बातें इतनी deep कि सुबह सब भूल जाते हैं! 🌙😂"});
        shayaris.add(new String[]{"😂 School Memories", "Homework पूरा ना करने की creativity ही असली talent था! 📖😅"});
        shayaris.add(new String[]{"🤣 Public Reaction", "Bike start नहीं हुई, public ने acting शुरू कर दी! 🚴‍♂️😂"});
        shayaris.add(new String[]{"😜 Love Confusion", "वो बोली – guess करो!\nमैंने बोला – password क्या है? 🤣"});
        shayaris.add(new String[]{"😂 Lazy Mode", "काम important है, पर सोना urgent है! 💤😆"});
        shayaris.add(new String[]{"😅 Weekend Vibes", "Weekend इतना छोटा लगता है जैसे salary! 💸😂"});
        shayaris.add(new String[]{"🤣 Parents Love", "मम्मी की डाँट + पापा की चुप्पी = डर का combo offer! 😜"});
        shayaris.add(new String[]{"😆 Study Pressure", "पढ़ाई का pressure ऐसा कि dreams में भी maths आता है! 📐😂"});
        shayaris.add(new String[]{"😂 Chatting Expert", "Reply जल्दी आता है, बस जब teacher देख रही हो! 😅"});
        shayaris.add(new String[]{"😅 Cooking Mood", "खाना बनाने गया था, kitchen भी shocked हो गया! 🍳🤣"});
        shayaris.add(new String[]{"🤣 Funny Moment", "Mirror के सामने dance किया, mirror ने भी हँस दिया! 💃😂"});
        shayaris.add(new String[]{"😆 Office Humor", "Boss बोले – punctual रहो!\nमैं बोला – WiFi की तरह? 😜"});
        shayaris.add(new String[]{"😂 Mobile Charger", "Charger खो गया मतलब ज़िंदगी आधी खत्म! ⚡😭"});
        shayaris.add(new String[]{"🤣 Daily Routine", "सुबह उठो, फोन देखो, फिर guilt में डूबो! 📱😂"});
        shayaris.add(new String[]{"😜 Relatable Quote", "Life simple है, बस simplicity costly है! 😅"});
        shayaris.add(new String[]{"😂 True Story", "पढ़ाई नहीं की, पर notes को color जरूर किया! 🎨😂"});
        shayaris.add(new String[]{"🤣 Missed Call", "Missed call देखी, दिल बोला – किस्मत भी ऐसी ही है! 📞😜"});
        shayaris.add(new String[]{"😆 Traffic Jam", "Traffic में फँसे तो लगा meditation चल रहा है! 🚗🤣"});
        shayaris.add(new String[]{"😂 Funny Truth", "Weight बढ़ रहा है, excuses unlimited हैं! 🧁😅"});
        shayaris.add(new String[]{"😅 Crush Story", "उसने देखा नहीं, मैंने lifetime connection बना लिया! 💘🤣"});
        shayaris.add(new String[]{"🤣 Hair Problem", "बाल झड़ गए, अब हवा भी मज़ाक करती है! 💨😂"});
        shayaris.add(new String[]{"😜 Funny Fight", "दोस्त से झगड़ा हुआ, अब meme भेजकर मनाया! 🤣"});
        shayaris.add(new String[]{"😂 Sleep Talks", "नींद में बातें करता हूँ, dreams में conference चलती है! 💤😆"});
        shayaris.add(new String[]{"🤣 Tech Support", "Computer बोला – not responding,\nमैं बोला – same pinch! 💻😂"});
        shayaris.add(new String[]{"😆 Alarm Enemy", "Alarm हर सुबह challenge देता है, मैं जीत जाता हूँ! ⏰😎"});
        shayaris.add(new String[]{"😂 Festival Mood", "Diwali में cleaning से ज़्यादा argument होता है! 🧹🤣"});
        shayaris.add(new String[]{"😅 Online Meeting", "Camera off, pajama on – full professional! 💼😂"});
        shayaris.add(new String[]{"🤣 Morning Quote", "Good Morning message भेजा, खुद उठना भूल गया! 🌞😜"});
        shayaris.add(new String[]{"😜 Food Mood", "खाना देखकर emotions active हो जाते हैं! 🍛🤣"});
        shayaris.add(new String[]{"😂 Public WiFi", "Public WiFi connect हुआ तो लगा jackpot लग गया! 📶😆"});
        shayaris.add(new String[]{"🤣 Sleep Routine", "रात को सोचता हूँ – कल जल्दी उठूँगा,\nफिर वही 10 बजे! 💤😂"});
        shayaris.add(new String[]{"😆 Fun Time", "दोस्तों के साथ हर serious बात भी comedy बन जाती है! 😂"});
        shayaris.add(new String[]{"😂 Network Problem", "Love strong है, बस signal weak है! 📱😜"});
        shayaris.add(new String[]{"😅 Family Drama", "घर में drama इतना कि serial भी jealous है! 📺🤣"});
        shayaris.add(new String[]{"🤣 Doctor Advice", "Doctor बोला – tension मत लो!\nमैं बोला – EMI कौन देगा? 😆"});
        shayaris.add(new String[]{"😆 Forgetful Nature", "कुछ याद नहीं रहता, सिवाय खाना कब मिलेगा इसके! 🍔😂"});
        shayaris.add(new String[]{"😂 Lazy Talks", "काम देख के motivation भी बोला – ‘next time!’ 😅"});
        shayaris.add(new String[]{"🤣 Unexpected Call", "Unknown number आया, दिल ने कहा – scam है! 📞😂"});
        shayaris.add(new String[]{"😜 Study Excuse", "पढ़ाई बाद में करेंगे, पहले stress लेते हैं! 📚🤣"});
        shayaris.add(new String[]{"😂 Funny Behavior", "Mood ऐसा unpredictable कि Google भी confused है! 😜"});
        shayaris.add(new String[]{"😅 Sleep Love", "नींद से पुराना रिश्ता है, breakup रोज़ होता है! 💤💔"});
        shayaris.add(new String[]{"🤣 Internet Down", "WiFi गया, दिल भी offline हो गया! 📶😭"});



        Collections.shuffle(shayaris);

        for (String[] s : shayaris) {
            View card = getLayoutInflater().inflate(R.layout.item_shayari, shayariContainer, false);

            TextView titleView = card.findViewById(R.id.titleView);
            TextView shayariView = card.findViewById(R.id.shayariView);
            LinearLayout blackBody = card.findViewById(R.id.blackBody);

            Button btnCopy = card.findViewById(R.id.btnCopy);
            Button btnSave = card.findViewById(R.id.btnSave);
            Button btnShare = card.findViewById(R.id.btnShare);

            titleView.setText(s[0]);
            shayariView.setText(s[1]);

            btnCopy.setOnClickListener(v -> copyToClipboard(s[0] + "\n" + s[1]));
            btnSave.setOnClickListener(v -> saveCardAsImage(blackBody));
            btnShare.setOnClickListener(v -> shareCardAsImage(blackBody));

            shayariContainer.addView(card);
        }

        backArrow.setOnClickListener(v -> {
            startActivity(new Intent(activity_funny.this, Home_Activity.class));
            finish();
        });
    }

    private void copyToClipboard(String text) {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Shayari", text);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied 📋", Toast.LENGTH_SHORT).show();
    }

    private Bitmap getBitmapFromView(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0 || height == 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
            width = view.getMeasuredWidth();
            height = view.getMeasuredHeight();
            view.layout(0, 0, width, height);
        }
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        view.draw(canvas);
        return bitmap;
    }

    // Save card as image to Gallery
    private void saveCardAsImage(View view) {
        try {
            Bitmap bitmap = getBitmapFromView(view);
            String filename = "Shayari_" + System.currentTimeMillis() + ".png";
            OutputStream fos;

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                android.content.ContentValues values = new android.content.ContentValues();
                values.put(android.provider.MediaStore.Images.Media.DISPLAY_NAME, filename);
                values.put(android.provider.MediaStore.Images.Media.MIME_TYPE, "image/png");
                values.put(android.provider.MediaStore.Images.Media.RELATIVE_PATH, "Pictures/ShayariApp");
                Uri uri = getContentResolver().insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                fos = getContentResolver().openOutputStream(uri);
            } else {
                File imagesDir = new File(android.os.Environment.getExternalStoragePublicDirectory(
                        android.os.Environment.DIRECTORY_PICTURES), "ShayariApp");
                if (!imagesDir.exists()) imagesDir.mkdirs();
                File image = new File(imagesDir, filename);
                fos = new FileOutputStream(image);
                sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, Uri.fromFile(image)));
            }

            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.flush();
            fos.close();
            Toast.makeText(this, "Saved to Gallery 💾", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error saving ❌", Toast.LENGTH_SHORT).show();
        }
    }

    // ✅ Share Shayari card as image (100% working)
    private void shareCardAsImage(View view) {
        try {
            // 1️⃣ Convert view to bitmap
            Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            view.draw(canvas);

            // 2️⃣ Create cache folder if not exists
            File cachePath = new File(getCacheDir(), "shared_images");
            if (!cachePath.exists()) cachePath.mkdirs();

            // 3️⃣ Create a unique file name
            File imageFile = new File(cachePath, "shayari_" + System.currentTimeMillis() + ".png");

            try (FileOutputStream fos = new FileOutputStream(imageFile)) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            }

            // 4️⃣ Get file URI using FileProvider (MUST match Manifest)
            Uri uri = FileProvider.getUriForFile(
                    this,
                    getPackageName() + ".fileprovider", // ✅ automatic correct authority
                    imageFile
            );

            // 5️⃣ Create Share Intent
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("image/*");
            shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            // 6️⃣ Grant permission to all receiver apps
            List<ResolveInfo> resInfoList = getPackageManager()
                    .queryIntentActivities(shareIntent, PackageManager.MATCH_DEFAULT_ONLY);
            for (ResolveInfo resolveInfo : resInfoList) {
                String packageName = resolveInfo.activityInfo.packageName;
                grantUriPermission(packageName, uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
            }

            // 7️⃣ Start chooser
            startActivity(Intent.createChooser(shareIntent, "Share Shayari via"));

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "❌ Error sharing image: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        startActivity(new Intent(activity_funny.this, Home_Activity.class));
        finish();
    }
}
