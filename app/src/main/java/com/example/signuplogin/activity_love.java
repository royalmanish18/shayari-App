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

public class activity_love extends AppCompatActivity {

    LinearLayout shayariContainer;
    ImageButton backArrow;
    ScrollView scrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_love);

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
        shayaris.add(new String[]{"❤️ Heart Beat", "तेरे बिना अब चैन कहाँ, सुकून कहाँ,\nहर धड़कन में बस तू ही तू जुड़ा हुआ है।"});

        shayaris.add(new String[]{"💞 Infinite Love", "तेरे इश्क़ में वो ताक़त है,\nजो हर दर्द को भी मुस्कुराहट बना देती है।"});

        shayaris.add(new String[]{"🌹 Soul Connect", "तू पास हो या दूर, फर्क नहीं पड़ता,\nक्योंकि तेरी यादें हमेशा दिल के आस-पास रहती हैं।"});

        shayaris.add(new String[]{"💘 Just You", "तू मेरी सुबह की पहली सोच है,\nऔर रात की आख़िरी ख्वाहिश भी तू ही है।"});

        shayaris.add(new String[]{"💕 True Feel", "इश्क़ अगर सच्चा हो,\nतो दूरी भी मोहब्बत बढ़ा देती है।"});

        shayaris.add(new String[]{"🌙 Moonlight Love", "तेरे बिना रातें अधूरी लगती हैं,\nजैसे चाँद बिना आसमान सूना लगता है।"});

        shayaris.add(new String[]{"💖 Crazy Heart", "तू मुस्कुराए तो लगे पूरी दुनिया मेरी है,\nऔर तू रूठ जाए तो सब कुछ अधूरा लगे।"});

        shayaris.add(new String[]{"🌸 Pure Love", "तेरी आँखों में वो जादू है,\nजो मेरे हर ग़म को भुला देता है।"});

        shayaris.add(new String[]{"💞 Forever Us", "मुझे नहीं चाहिए दुनिया की दौलत,\nबस तेरा साथ उम्र भर चाहिए।"});

        shayaris.add(new String[]{"❤️ Love Life", "प्यार तो हर कोई करता है,\nपर तेरे जैसा एहसास कोई नहीं दे पाता।"});

        shayaris.add(new String[]{"💘 My World", "तू मेरी दुनिया नहीं, मेरा वजूद है,\nतेरे बिना मैं कुछ भी नहीं।"});

        shayaris.add(new String[]{"🌹 Romantic Soul", "तेरी हँसी मेरी कमजोरी है,\nऔर तेरा साथ मेरी ताकत।"});

        shayaris.add(new String[]{"💕 Magical Love", "तेरी आँखों में जो चमक है,\nवो मेरी ज़िंदगी को रौशन करती है।"});

        shayaris.add(new String[]{"💖 Deep Feel", "तेरे बिना ये दिल खाली लगता है,\nजैसे मंदिर बिना भगवान के।"});

        shayaris.add(new String[]{"💞 Endless Love", "तेरा नाम जुबान पर आए तो मुस्कान आ जाती है,\nबस इतना असर है तेरे नाम का।"});

        shayaris.add(new String[]{"🌙 Heart Touch", "रातों को नींद नहीं आती,\nक्योंकि ख्यालों में सिर्फ तू रहती है।"});

        shayaris.add(new String[]{"❤️ Love Promise", "वादा है तुझसे, इस दिल की धड़कन तक,\nहर पल सिर्फ तेरा नाम होगा।"});

        shayaris.add(new String[]{"🌸 Sweet Touch", "तेरे हाथों की लकीरों में बस गया हूँ मैं,\nअब कोई और मुक़द्दर नहीं चाहिए।"});

        shayaris.add(new String[]{"💘 Together Forever", "तेरे बिना अधूरी है ये ज़िंदगी,\nऔर तेरे साथ ही इसका मतलब है।"});

        shayaris.add(new String[]{"💞 Eternal Bond", "तू मेरा इश्क़ नहीं, इबादत है,\nजिसे हर सांस में जीता हूँ मैं।"});

        shayaris.add(new String[]{"🌹 Love Forever", "तेरा साथ ऐसा लगे जैसे बारिश की ठंडक,\nहर ग़म को धो दे एक झटके में।"});

        shayaris.add(new String[]{"❤️ Only You", "तू ना हो तो दिल को चैन नहीं आता,\nहर पल तेरी कमी महसूस होती है।"});

        shayaris.add(new String[]{"💖 Lovely Moment", "तेरे साथ हर लम्हा ख़ास बन जाता है,\nजैसे ज़िंदगी में कोई जादू घुल गया हो।"});

        shayaris.add(new String[]{"💕 Sweet Desire", "तेरी बातों में वो मिठास है,\nजो हर ग़म को भुला देती है।"});

        shayaris.add(new String[]{"🌙 Love Night", "तेरे ख्यालों में रात कट जाती है,\nऔर सुबह फिर तेरे इंतज़ार में।"});

        shayaris.add(new String[]{"💘 Love Aura", "तू मेरी मुस्कुराहट की वजह है,\nऔर मेरी आँखों की चमक भी तू ही।"});

        shayaris.add(new String[]{"🌸 Pure Bond", "प्यार तो बहुत देखा मैंने,\nपर तेरे जैसा सुकून किसी में नहीं मिला।"});

        shayaris.add(new String[]{"💖 Soulmate Vibe", "तू वो ख्वाब है जो हकीकत से भी खूबसूरत है।"});

        shayaris.add(new String[]{"❤️ Forever Mine", "तेरा होना ही मेरी ज़िंदगी की सबसे बड़ी जीत है।"});
        shayaris.add(new String[]{"💞 Tera Asar",
                "तेरे इश्क़ का असर कुछ यूँ है मुझ पर,\n" +
                        "अब कोई और अच्छा लगे ही नहीं,\n" +
                        "हर नज़र तुझे ही ढूंढती है,\n" +
                        "हर ख्याल में बस तू ही बसी है।"});

        shayaris.add(new String[]{"❤️ Heart Connection",
                "तेरी धड़कनों से ताल मिलाती हैं मेरी सांसें,\n" +
                        "तेरे बिना ज़िंदगी अधूरी सी लगती है,\n" +
                        "तू पास ना भी हो तो तेरी खुशबू रहती है,\n" +
                        "तेरे एहसास से ही तो ये रूह चलती है।"});

        shayaris.add(new String[]{"🌹 Ishq Wala Junoon",
                "तेरे प्यार का नशा ऐसा चढ़ा है मुझ पर,\n" +
                        "अब होश में आने का मन नहीं करता,\n" +
                        "तेरी हँसी ही मेरी ज़िंदगी बन गई है,\n" +
                        "तू ना दिखे तो दिल चैन नहीं करता।"});

        shayaris.add(new String[]{"💘 Tu Hi Wajah",
                "हर दुआ में तेरा ही नाम आता है,\n" +
                        "तेरे बिना कोई ख्वाब अधूरा लगता है,\n" +
                        "तू ही तो मेरी ज़िंदगी की वजह है,\n" +
                        "तेरे बिना अब कोई सफर पूरा नहीं लगता।"});

        shayaris.add(new String[]{"💕 Tere Bina",
                "तेरे बिना हर खुशी अधूरी लगती है,\n" +
                        "हर मुस्कान में तेरी कमी सी रहती है,\n" +
                        "तू ना हो तो लम्हे रुक जाते हैं,\n" +
                        "और ज़िंदगी वीरान लगती है।"});

        shayaris.add(new String[]{"💖 Tum Meri Duniya",
                "तू मेरी दुनिया है, मेरा जहां है,\n" +
                        "तेरे बिना हर रंग फीका सा लगता है,\n" +
                        "तेरी हँसी में ही मेरी ज़िंदगी बसती है,\n" +
                        "तेरा साथ ही मेरी सबसे बड़ी दुआ है।"});

        shayaris.add(new String[]{"🌙 Khamosh Ishq",
                "हमारे इश्क़ की कहानी खामोश सही,\n" +
                        "पर हर खामोशी में तेरा नाम छुपा है,\n" +
                        "शब्द नहीं पर एहसास बोलते हैं,\n" +
                        "हर धड़कन में तेरा जादू बसता है।"});

        shayaris.add(new String[]{"💞 Tere Liye",
                "तेरे लिए सब कुछ छोड़ सकता हूँ मैं,\n" +
                        "पर तुझे कभी नहीं छोड़ सकता,\n" +
                        "क्योंकि तू सिर्फ मेरी चाहत नहीं,\n" +
                        "तू मेरी ज़िंदगी का सब्र और सुकून है।"});

        shayaris.add(new String[]{"❤️ Dil Ka Sukoon",
                "तेरे पास रहना ही सुकून है मेरा,\n" +
                        "तेरे बिना सब अधूरा लगता है,\n" +
                        "तेरी मुस्कान मेरी ताक़त बन गई है,\n" +
                        "और तेरा होना मेरी ज़रूरत है।"});

        shayaris.add(new String[]{"🌸 Adhuri Mohabbat",
                "मोहब्बत अधूरी सही, पर सच्ची थी,\n" +
                        "तेरे बिना भी तुझसे जुड़ी थी,\n" +
                        "तू ना मिला तो क्या हुआ,\n" +
                        "तेरी यादें आज भी ज़िंदा हैं मुझ में।"});

        shayaris.add(new String[]{"💖 Tere Husn Ka Jadoo",
                "तेरे हुस्न की बात ही कुछ और है,\n" +
                        "हर नजर ठहर जाती है तुझ पर,\n" +
                        "तू चले तो हवा भी रुक जाती है,\n" +
                        "जैसे खुदा ने फुर्सत से बनाया हो तुझे।"});

        shayaris.add(new String[]{"💞 Pal Pal Tera",
                "हर पल तेरे ख्यालों में खो जाता हूँ,\n" +
                        "तेरी हँसी में खुद को पा जाता हूँ,\n" +
                        "तेरे बिना कुछ अधूरा सा लगता है,\n" +
                        "क्योंकि तू ही मेरी पहचान बन गई है।"});

        shayaris.add(new String[]{"🌹 Ek Tera Naam",
                "नाम तेरा जब ज़ुबान पर आता है,\n" +
                        "दिल मुस्कुरा उठता है बेइंतहा,\n" +
                        "तेरे नाम में ही जादू ऐसा है,\n" +
                        "कि हर दर्द भी मोहब्बत लगने लगता है।"});

        shayaris.add(new String[]{"💘 Tere Saath",
                "तेरे साथ हर ग़म भी खुशी बन जाता है,\n" +
                        "तेरा साथ मिले तो हर दर्द मिट जाता है,\n" +
                        "तेरे बिना कुछ अच्छा नहीं लगता,\n" +
                        "क्योंकि तू ही मेरी ज़िंदगी की वजह है।"});

        shayaris.add(new String[]{"❤️ Pyaar Ka Rang",
                "तेरे प्यार ने ऐसा रंग चढ़ाया है मुझ पर,\n" +
                        "कि अब हर चीज़ में तू ही दिखाई देता है,\n" +
                        "तेरी मुस्कान ने दिल को जीत लिया है,\n" +
                        "अब इस दिल में और कोई जगह नहीं।"});

        shayaris.add(new String[]{"🌙 Dil Se Dil Tak",
                "तेरे दिल से जुड़ा है अब मेरा दिल,\n" +
                        "तेरी हर धड़कन मेरी धड़कन सी लगती है,\n" +
                        "अब खुदा भी चाहे तो जुदा नहीं कर सकता,\n" +
                        "क्योंकि अब तेरा नाम मेरी रूह में बसता है।"});

        shayaris.add(new String[]{"💖 Pyar Ka Magic",
                "तेरी हँसी में एक जादू छुपा है,\n" +
                        "जो हर ग़म को भुला देता है,\n" +
                        "तेरे एक मुस्कान पर दिल बेचैन हो जाता है,\n" +
                        "और तेरा चेहरा मेरा सुकून बन जाता है।"});

        shayaris.add(new String[]{"💞 Tumhare Bina",
                "तुम्हारे बिना अब रहना मुश्किल है,\n" +
                        "हर लम्हा अधूरा और हर सांस अधूरी लगती है,\n" +
                        "तुम ना हो तो वक्त रुक सा जाता है,\n" +
                        "और ज़िंदगी बेसुर सी लगती है।"});

        shayaris.add(new String[]{"🌸 Khushbu Teri",
                "तेरे इश्क़ की खुशबू ऐसी बस गई है मुझ में,\n" +
                        "अब मैं खुद से भी तेरा एहसास करता हूँ,\n" +
                        "तेरे बिना रहना अब मुमकिन नहीं,\n" +
                        "क्योंकि तू मेरी आदत बन गई है।"});

        shayaris.add(new String[]{"💘 Wafa Ka Rang",
                "तेरी वफ़ा का रंग कुछ ऐसा चढ़ा है,\n" +
                        "अब ज़िंदगी में और कोई रंग नहीं सूहाता,\n" +
                        "तेरी यादें मेरा आईना बन गई हैं,\n" +
                        "जिसमें हर रोज़ मैं तुझे देखता हूँ।"});
        shayaris.add(new String[]{"💞 Ishq Ka Safar",
                "इश्क़ का सफर शुरू हुआ तेरे नाम से,\n" +
                        "हर सांस महकी तेरे पैग़ाम से,\n" +
                        "तू ही तो रूह की आवाज़ है मेरी,\n" +
                        "हर दुआ निकली तेरे सलाम से।"});

        shayaris.add(new String[]{"❤️ Dil Ki Mehfil",
                "दिल की महफ़िल सजी तेरे ख्याल से,\n" +
                        "हर रात गुज़री तेरे हाल से,\n" +
                        "तेरी मुस्कान मेरी रौशनी बन गई,\n" +
                        "ज़िंदगी महकी तेरे कमाल से।"});

        shayaris.add(new String[]{"🌹 Tere Naam Ka Jadoo",
                "तेरे नाम का जादू ऐसा चला,\n" +
                        "हर दर्द भी अब सुकून लगा,\n" +
                        "जबसे तू आई ज़िंदगी में मेरी,\n" +
                        "हर लम्हा खुदा का एहसान लगा।"});

        shayaris.add(new String[]{"💘 Mohabbat Ki Lakeer",
                "मोहब्बत की लकीर खींच दी तूने दिल पे,\n" +
                        "अब कोई मिटा नहीं सकता ये असर,\n" +
                        "हर ख्वाब में तेरा चेहरा बसता है,\n" +
                        "तू ही तो मेरी दुनिया का सफर।"});

        shayaris.add(new String[]{"💕 Tere Aanchal Ki Chhaya",
                "तेरे आँचल की छाया में सुकून पाया मैंने,\n" +
                        "हर ग़म को तेरी मुस्कान में भुलाया मैंने,\n" +
                        "तेरी एक नज़र से दुनिया बदल गई मेरी,\n" +
                        "हर ख्वाहिश को तुझसे सजाया मैंने।"});

        shayaris.add(new String[]{"🌙 Khamoshi Ka Ishq",
                "तेरी खामोशी में भी प्यार झलकता है,\n" +
                        "हर नज़र में मेरा इकरार बसता है,\n" +
                        "तू बोले या ना बोले कुछ भी,\n" +
                        "तेरा एहसास हर बात कहता है।"});

        shayaris.add(new String[]{"💞 Dil Ki Awaaz",
                "दिल की आवाज़ बन गई है तू,\n" +
                        "हर सांस में बस गई है तू,\n" +
                        "तेरे बिना अब कुछ भी अधूरा है,\n" +
                        "क्योंकि मेरी रूह में समा गई है तू।"});

        shayaris.add(new String[]{"❤️ Tere Pyar Ki Khushbu",
                "तेरे प्यार की खुशबू कुछ यूँ बसी है,\n" +
                        "हर फूल में तेरी झलक सी हँसी है,\n" +
                        "तेरा नाम लेते ही दिल खिल उठता है,\n" +
                        "जैसे ज़िंदगी ने नई रोशनी दी है।"});

        shayaris.add(new String[]{"🌹 Tera Deedar",
                "तेरा दीदार ही मेरी आरज़ू है,\n" +
                        "तेरा नाम ही मेरी बंदगी है,\n" +
                        "तेरे बिना जो पल गुज़रता है,\n" +
                        "वो ज़िंदगी नहीं, बस तन्हाई है।"});

        shayaris.add(new String[]{"💖 Pyar Ka Saaz",
                "प्यार का साज़ बजा तेरे नाम से,\n" +
                        "हर धड़कन गूँजी तेरे पैग़ाम से,\n" +
                        "तू मुस्कुराए तो रौशन हो जाए जहां,\n" +
                        "तेरी हँसी ही मेरी पहचान से।"});

        shayaris.add(new String[]{"💘 Tere Hothon Ki Muskaan",
                "तेरे होंठों की मुस्कान में जान बसती है,\n" +
                        "तेरी नज़रों में मेरी पहचान बसती है,\n" +
                        "तेरा चेहरा जब सामने आता है,\n" +
                        "तो हर मुश्किल आसान लगती है।"});

        shayaris.add(new String[]{"🌸 Ishq Mein Rab Mila",
                "इश्क़ में रब का एहसास मिला,\n" +
                        "तेरे चेहरे में खुदा का नूर मिला,\n" +
                        "तेरे होने से ज़िंदगी रोशन है,\n" +
                        "तेरे बिना हर सपना अधूरा मिला।"});

        shayaris.add(new String[]{"❤️ Tera Saath",
                "तेरा साथ मिला तो सब कुछ मिल गया,\n" +
                        "हर दर्द, हर ग़म धूल में मिल गया,\n" +
                        "तू पास हो तो दुनिया हसीन लगे,\n" +
                        "तेरे बिना सब कुछ अधूरा लग गया।"});

        shayaris.add(new String[]{"🌹 Dil Ki Baat",
                "दिल की बात लफ़्ज़ों में नहीं आती,\n" +
                        "बस तेरी आँखों में उतर जाती है,\n" +
                        "तेरे इश्क़ ने सिखा दिया जीना मुझे,\n" +
                        "वरना ज़िंदगी यूँ ही गुजर जाती है।"});

        shayaris.add(new String[]{"💞 Tere Ishq Ka Rang",
                "तेरे इश्क़ का रंग ऐसा चढ़ा है,\n" +
                        "हर दर्द अब मीठा लगा है,\n" +
                        "तू हँस दे तो फूल खिल उठते हैं,\n" +
                        "तेरी मुस्कान में खुदा दिखा है।"});

        shayaris.add(new String[]{"💘 Rooh Se Juda",
                "रूह से जुदा नहीं तू कभी,\n" +
                        "हर सांस में बसती है तेरी कमी,\n" +
                        "तेरे बिना अधूरी है ये ज़िंदगी,\n" +
                        "तेरे साथ ही पूरी होती है हर खुशी।"});

        shayaris.add(new String[]{"🌙 Chand Si Tu",
                "चाँद जैसी तू, नूर तेरा कमाल है,\n" +
                        "तेरे बिना ये दिल बेहाल है,\n" +
                        "हर रात तेरी याद में गुज़रती है,\n" +
                        "तेरी सूरत ही मेरी मिसाल है।"});

        shayaris.add(new String[]{"💖 Tu Mera Armaan",
                "तू मेरा अरमान है, तू मेरी दुआ है,\n" +
                        "तेरे बिना सब कुछ सूना सा है,\n" +
                        "तेरा नाम जुबां से ना उतरे कभी,\n" +
                        "तू ही मेरी मोहब्बत की वफ़ा है।"});

        shayaris.add(new String[]{"🌸 Tere Naino Ka Jadoo",
                "तेरे नैनों का जादू ऐसा चला,\n" +
                        "दिल बेकरार हुआ तेरा दीवाना बना,\n" +
                        "तेरी हँसी की चमक ने रोशन कर दिया,\n" +
                        "हर अंधेरा अब उजाला बना।"});

        shayaris.add(new String[]{"❤️ Tere Naam Se Zindagi",
                "तेरे नाम से ज़िंदगी जुड़ी है मेरी,\n" +
                        "तेरे एहसास में बसी है हर खुशी,\n" +
                        "तेरे बिना अब कोई मंज़िल नहीं,\n" +
                        "क्योंकि तू ही मेरी हर बंदगी।"});
        shayaris.add(new String[]{"💞 मोहब्बत का रंग",
                "मोहब्बत वो एहसास है जो लफ़्ज़ों में नहीं आती, \n" +
                        "जो दिल से निकलती है और आँखों में समा जाती। 💖"});

        shayaris.add(new String[]{"❤️ दिल की बात",
                "तेरे बिना अधूरी है हर मुस्कान मेरी, \n" +
                        "तेरे साथ ही पूरी है पहचान मेरी। 💕"});

        shayaris.add(new String[]{"🌙 चाँद सी वो",
                "तेरी मुस्कान में चाँद की ठंडक है, \n" +
                        "तेरी बातों में गुलाब की मिठास है। 🌹"});

        shayaris.add(new String[]{"🔥 इश्क़ की आग",
                "इश्क़ वो दरिया है जिसमें डूबना लाज़मी है, \n" +
                        "साँस भी ले लो तो नाम तेरा आना ज़रूरी है। ❤️‍🔥"});

        shayaris.add(new String[]{"💋 तेरी अदाएँ",
                "तेरी हर अदा पर दिल कुर्बान हो जाता है, \n" +
                        "हर नजर में बस तू ही तू नज़र आता है। 💞"});

        shayaris.add(new String[]{"🌸 ख्वाबों की रानी",
                "तेरे ख्वाबों में रोज़ आना अब आदत सी हो गई, \n" +
                        "तेरी यादों में खो जाना राहत सी हो गई। 💖"});

        shayaris.add(new String[]{"🌹 प्यार की सौगात",
                "प्यार की राहों में काँटे भी फूल बन जाते हैं, \n" +
                        "जब साथ हो तुम, तो ग़म भी भुला जाते हैं। 💞"});

        shayaris.add(new String[]{"💫 तेरा असर",
                "तेरी मुस्कान का असर कुछ ऐसा है जानम, \n" +
                        "दिल भी मुस्कुरा उठे जब तू सामने आती है। 💕"});

        shayaris.add(new String[]{"❤️ तेरा नाम",
                "तेरा नाम होंठों पर आए तो सुकून मिल जाए, \n" +
                        "तेरे बिना अब कोई पल भी ना भाए। 💞"});

        shayaris.add(new String[]{"💖 तेरे इश्क़ में",
                "तेरे इश्क़ में खो गए कुछ ऐसे हम, \n" +
                        "अब खुद से ज़्यादा तू ही लगती है हमदम। 💘"});
        shayaris.add(new String[]{"💞 तेरी चाहत",
                "तेरी चाहत में वो असर है, जो साँसों में बस जाए, \n" +
                        "हर धड़कन में तेरा नाम खुद-ब-खुद गुनगुनाए। ❤️"});

        shayaris.add(new String[]{"🌹 पहला इश्क़",
                "तेरे इश्क़ में ऐसा रंग चढ़ा है जान, \n" +
                        "अब तेरे बिना कुछ भी अधूरा सा लगता है हर सामान। 💘"});

        shayaris.add(new String[]{"💫 तेरा एहसास",
                "हर पल तेरा एहसास दिल को सुकून देता है, \n" +
                        "तेरी मुस्कान मेरी ज़िंदगी को नया जूनून देता है। 💞"});

        shayaris.add(new String[]{"❤️ सिर्फ तू",
                "नज़रों में जो बसा है, वो सिर्फ तू है, \n" +
                        "हर ख्वाब में, हर पल में, हर सांस में तू है। 💋"});

        shayaris.add(new String[]{"🌙 चाँदनी रातें",
                "जब चाँद भी शरमाए तेरी मुस्कान देख कर, \n" +
                        "तब समझो मोहब्बत अपने मुकाम पर है। 💖"});

        shayaris.add(new String[]{"💐 तेरी यादें",
                "तेरी यादें वो दवा हैं जो हर दर्द मिटा देती हैं, \n" +
                        "तेरे बिना ये ज़िंदगी अधूरी सी लगती है। 💞"});

        shayaris.add(new String[]{"💞 तेरे होंठों की हँसी",
                "तेरे होंठों की हँसी मेरी दुआ बन गई, \n" +
                        "तेरी आँखों की चमक मेरी खुदा बन गई। 💘"});

        shayaris.add(new String[]{"❤️ तेरा इकरार",
                "तेरा इकरार ही मेरी दुनिया है जानम, \n" +
                        "तेरे बिना दिल भी अब बेजान है सनम। 💞"});

        shayaris.add(new String[]{"🌸 तेरा नाम",
                "तेरे नाम से शुरू होती है मेरी हर कहानी, \n" +
                        "तेरे बिना अधूरी है मेरी ज़िंदगानी। 💖"});

        shayaris.add(new String[]{"💋 तेरी याद में",
                "तेरी यादों में खोए रहते हैं हर पल, \n" +
                        "तेरे बिना लगता है जैसे रुक गया कल। 💞"});

        shayaris.add(new String[]{"🔥 इश्क़ की आग",
                "तेरे इश्क़ की आग में जलता है दिल मेरा, \n" +
                        "फिर भी तुझे पाने की तमन्ना कम नहीं होती। ❤️‍🔥"});

        shayaris.add(new String[]{"🌹 नज़रों का नशा",
                "तेरी नज़रों में जो नशा है वो शराबों में कहाँ, \n" +
                        "तेरे इशारों में जो बात है वो ख्वाबों में कहाँ। 💞"});

        shayaris.add(new String[]{"💞 तू और मैं",
                "तू और मैं जैसे आत्मा और शरीर का मेल, \n" +
                        "तेरे बिना लगता है अधूरा हर खेल। 💖"});

        shayaris.add(new String[]{"❤️ तेरी मुस्कान",
                "तेरी मुस्कान में छिपा है सुकून सारा, \n" +
                        "तेरे बिना लगता है दिल बेकरार सारा। 💕"});

        shayaris.add(new String[]{"💫 बेखुदी",
                "तेरे इश्क़ में बेखुदी का आलम है, \n" +
                        "हर वक्त बस तेरा ही नाम ज़ुबां पर है। ❤️"});

        shayaris.add(new String[]{"🌷 दिल का रिश्ता",
                "दिल से दिल का जो रिश्ता जुड़ा है, \n" +
                        "वो ना वक्त तोड़ सका ना दूरी मिटा सका। 💞"});

        shayaris.add(new String[]{"💘 ख्वाब तेरा",
                "हर ख्वाब में तेरा चेहरा दिखाई देता है, \n" +
                        "तेरे बिना हर दिन अधूरा सा लगता है। 💖"});

        shayaris.add(new String[]{"❤️ तेरे होंठों पे नाम मेरा",
                "तेरे होंठों पे जब नाम मेरा आता है, \n" +
                        "तो दिल को लगता है खुदा मुस्कुराता है। 💕"});

        shayaris.add(new String[]{"🌙 तेरी आँखें",
                "तेरी आँखों की गहराई में डूब जाना चाहता हूँ, \n" +
                        "तेरे होंठों की मुस्कान में खो जाना चाहता हूँ। 💞"});

        shayaris.add(new String[]{"💋 इश्क़ में डूबा दिल",
                "दिल इश्क़ में डूबा है तेरे ख्यालों में, \n" +
                        "हर पल तू ही तू है मेरे सवालों में। 💖"});

        shayaris.add(new String[]{"🌸 तू ही ज़िंदगी",
                "तू ही मेरी सुबह, तू ही मेरी शाम है, \n" +
                        "तेरे बिना ज़िंदगी अधूरी और बेजान है। ❤️"});

        shayaris.add(new String[]{"💞 सच्चा प्यार",
                "सच्चा प्यार वही है जो बिना बोले समझ जाए, \n" +
                        "तेरी हर खामोशी को भी दिल से पढ़ जाए। 💕"});

        shayaris.add(new String[]{"🌹 तेरी धड़कन",
                "तेरी धड़कन से चलती है मेरी साँसें, \n" +
                        "तेरे बिना अधूरी है मेरी तमाम आसें। 💞"});

        shayaris.add(new String[]{"💖 तेरे बिना",
                "तेरे बिना अब ये दिल कहीं नहीं लगता, \n" +
                        "तेरे बिना अब कोई ख्वाब नहीं सजता। 💔"});

        shayaris.add(new String[]{"💫 इकरार-ए-मोहब्बत",
                "इकरार-ए-मोहब्बत लफ़्ज़ों से नहीं होता, \n" +
                        "ये एहसास तो आँखों से बयां होता है। 💞"});

        shayaris.add(new String[]{"❤️ तेरी आदत",
                "तेरी आदत सी लग गई है मुझे, \n" +
                        "अब खुद से ज़्यादा तू भाने लगी है मुझे। 💋"});

        shayaris.add(new String[]{"🌸 प्यार का जादू",
                "तेरे इश्क़ का जादू कुछ ऐसा चला, \n" +
                        "कि खुद को भूल कर तुझमें समा गया दिल मेरा। 💘"});

        shayaris.add(new String[]{"💞 तेरी यादें",
                "तेरी यादों का साया सदा साथ रहता है, \n" +
                        "तेरे बिना भी तू पास लगता है। 💕"});

        shayaris.add(new String[]{"💋 पहली मुलाकात",
                "पहली मुलाकात का जादू आज भी कायम है, \n" +
                        "तेरे चेहरे की वो चमक आज भी नायाब है। 💞"});

        shayaris.add(new String[]{"💖 तू मेरे पास",
                "तू मेरे पास है तो सब कुछ है, \n" +
                        "तेरे बिना हर खुशी अधूरी सी लगती है। 💕"});

        shayaris.add(new String[]{"🌹 तेरे बिना जीना",
                "तेरे बिना जीना अब मुमकिन नहीं, \n" +
                        "तेरी यादों से अब कोई बचा नहीं। 💞"});

        shayaris.add(new String[]{"💞 मोहब्बत का मौसम",
                "मोहब्बत का मौसम तेरे आने से बदल गया, \n" +
                        "दिल में बस तेरा नाम अंकित हो गया। ❤️"});

        shayaris.add(new String[]{"❤️ तेरे ख्यालों में",
                "तेरे ख्यालों में डूबा रहता हूँ हरदम, \n" +
                        "तेरे बिना लगता है दिल बेजान सनम। 💘"});

        shayaris.add(new String[]{"💋 तेरा स्पर्श",
                "तेरे स्पर्श में वो जादू है जान, \n" +
                        "जो रूह तक को सुकून दे जाए। 💞"});

        shayaris.add(new String[]{"🌙 तेरे लफ़्ज़",
                "तेरे लफ़्ज़ों में वो मिठास है, \n" +
                        "जो दिल को छू जाए हर साँस में। 💖"});

        shayaris.add(new String[]{"💫 इश्क़ का असर",
                "इश्क़ का असर कुछ ऐसा हुआ, \n" +
                        "हर दर्द भी अब मीठा लगने लगा। 💞"});

        shayaris.add(new String[]{"💞 तेरी हँसी",
                "तेरी हँसी से रोशन है मेरी सुबह, \n" +
                        "तेरे बिना अधूरी है मेरी हर दुआ। ❤️"});

        shayaris.add(new String[]{"💘 प्यार की राह",
                "प्यार की राहों में कांटे भी फूल लगते हैं, \n" +
                        "जब साथ तेरा हो, तो ग़म भी भूल जाते हैं। 💕"});

        shayaris.add(new String[]{"🌹 तेरी बातें",
                "तेरी बातें जैसे मीठी धुन कोई, \n" +
                        "जो दिल को छू जाए हर घड़ी। 💞"});

        shayaris.add(new String[]{"💖 तेरी चाह",
                "तेरी चाह ने मुझे दीवाना बना दिया, \n" +
                        "तेरे प्यार ने मुझे ज़िंदा कर दिया। ❤️"});

        shayaris.add(new String[]{"💞 तेरा वजूद",
                "तेरे वजूद से ही है मेरी पहचान, \n" +
                        "तेरे बिना अधूरी है मेरी जान। 💋"});

        shayaris.add(new String[]{"💫 दिल की धड़कन",
                "दिल की धड़कन अब तेरा नाम लेती है, \n" +
                        "हर साँस तुझे पाने की दुआ देती है। 💞"});
        shayaris.add(new String[]{"❤️ तू ही सब कुछ",
                "तेरे बिना अब कोई ख्वाब नहीं सजता,\nदिल धड़कता है मगर चैन नहीं मिलता।"});

        shayaris.add(new String[]{"💞 तेरा इंतज़ार",
                "तू नहीं तो सब अधूरा सा लगता है,\nहर मुस्कान में तेरा चेहरा ढूँढता है।"});

        shayaris.add(new String[]{"🌙 तेरी आँखें",
                "तेरी आँखों में वो बात है जो लफ़्ज़ों में नहीं,\nहर पल उनमें डूब जाने का मन करता है।"});

        shayaris.add(new String[]{"💋 पहली मुलाक़ात",
                "वो पहली मुलाक़ात आज भी याद है,\nतेरी मुस्कान में ही मेरी दुनिया बस गई थी।"});

        shayaris.add(new String[]{"🔥 इश्क़ का नशा",
                "तेरे इश्क़ का नशा ऐसा चढ़ा है जानम,\nअब तो खुद से ज़्यादा तू समझ आने लगा है।"});

        shayaris.add(new String[]{"💖 तेरे बिना",
                "तेरे बिना हर खुशी अधूरी लगती है,\nजैसे धड़कन बिना ज़िंदगी अधूरी लगती है।"});

        shayaris.add(new String[]{"🌸 तेरी मुस्कान",
                "तेरी मुस्कान मेरी जान ले जाती है,\nहर ग़म को हँसी में बदल जाती है।"});

        shayaris.add(new String[]{"❤️ सिर्फ तू",
                "तू नहीं तो कुछ भी नहीं इस जहाँ में,\nहर ख्वाब में बस तू है मेरी दुआ में।"});

        shayaris.add(new String[]{"💫 ख्वाब तेरा",
                "रात को आँखें बंद होती हैं, पर नींद नहीं आती,\nहर ख्वाब में बस तू ही तू समा जाती।"});

        shayaris.add(new String[]{"💞 तेरी खुशबू",
                "तेरी खुशबू अब भी इस दिल में बसी है,\nहर साँस तेरे नाम से जुड़ी सी है।"});

        shayaris.add(new String[]{"🌹 मोहब्बत तेरी",
                "तेरी मोहब्बत ने सिखाया क्या होता है सुकून,\nअब तेरे बिना सब कुछ लगता है फिज़ूल।"});

        shayaris.add(new String[]{"💋 तेरा नाम",
                "तेरा नाम जब भी लबों पे आता है,\nदिल खुद-ब-खुद मुस्कुरा जाता है।"});

        shayaris.add(new String[]{"🔥 तेरे बिना चैन नहीं",
                "तेरे बिना कुछ भी अच्छा नहीं लगता,\nहर पल तेरा ही ख्याल आता है।"});

        shayaris.add(new String[]{"💞 तू मेरा है",
                "तू मेरा है, ये एहसास बहुत प्यारा है,\nतेरे बिना हर लम्हा बेज़ारा है।"});

        shayaris.add(new String[]{"🌙 तेरे लफ़्ज़",
                "तेरे लफ़्ज़ों में जादू है इतना,\nकि दर्द भी सुकून बन जाए।"});

        shayaris.add(new String[]{"❤️ इश्क़ तुझसे",
                "इश्क़ तुझसे है, बस तुझसे रहेगा,\nदिल ये तेरे नाम से ही धड़केगा।"});

        shayaris.add(new String[]{"💋 तू और मैं",
                "तू और मैं, बस यही कहानी हो,\nदुनिया में बस हमारी ही निशानी हो।"});

        shayaris.add(new String[]{"💞 तेरी धड़कन",
                "तेरी धड़कन मेरी साँसों में बसती है,\nतेरे बिना ये ज़िंदगी थम सी जाती है।"});

        shayaris.add(new String[]{"🌹 तेरा चेहरा",
                "तेरा चेहरा जब नज़र आए, सब भूल जाता हूँ,\nतेरी हँसी में खुद को ढूँढ पाता हूँ।"});

        shayaris.add(new String[]{"💫 तेरा साथ",
                "तेरा साथ मिले बस इतना काफ़ी है,\nज़िंदगी की हर राह आसान हो जाती है।"});
        shayaris.add(new String[]{"❤️ तेरी मुस्कान",
                "तेरी मुस्कान में वो जादू है, \nजो दर्द में भी सुकून दे जाता है।"});

        shayaris.add(new String[]{"💞 तेरे बिना",
                "तेरे बिना अब कोई सवेरा अच्छा नहीं लगता, \nहर खुशी भी अब अधूरी सी लगती है।"});

        shayaris.add(new String[]{"🌙 तेरा ख्याल",
                "हर रात तेरा ख्याल आता है, \nनींद भी अब तेरे बहाने से जाती है।"});

        shayaris.add(new String[]{"💋 पहली मोहब्बत",
                "पहली मोहब्बत कभी नहीं भूलती, \nवो याद बनकर ज़िंदगी में रह जाती है।"});

        shayaris.add(new String[]{"🔥 तेरे इशारे",
                "तेरे इशारे में ऐसा नशा है जान, \nदिल नहीं, अब तो रूह भी तेरे क़ब्ज़े में है।"});

        shayaris.add(new String[]{"💫 वो हँसी",
                "वो हँसी अब भी याद आती है, \nजो सिर्फ़ मेरे लिए हुआ करती थी।"});

        shayaris.add(new String[]{"🌹 तेरी आदत",
                "तेरी आदत लग गई थी ऐसे, \nअब तेरे बिना कोई भी सुकून नहीं मिलता।"});

        shayaris.add(new String[]{"💖 अधूरी दास्तां",
                "हमारी कहानी अधूरी रह गई, \nपर नाम अब भी तेरा ही जुड़ा है मेरे साथ।"});

        shayaris.add(new String[]{"💞 तेरी आँखें",
                "तेरी आँखों की गहराई में डूब जाऊँ, \nपर डर है कहीं तू भूल ना जाए मुझे।"});

        shayaris.add(new String[]{"🌸 तेरी खुशबू",
                "तेरी खुशबू अब भी मेरे कमरे में है, \nपर तू नहीं, बस तेरा एहसास बाकी है।"});

        shayaris.add(new String[]{"❤️ तेरी याद",
                "तेरी यादें अब भी मुस्कुरा देती हैं, \nजब तू पास नहीं होती, फिर भी दिल धड़कता है।"});

        shayaris.add(new String[]{"🔥 मोहब्बत का दर्द",
                "मोहब्बत का दर्द ही सबसे मीठा है, \nजो दिल को तोड़ कर भी मुस्कुरा देता है।"});

        shayaris.add(new String[]{"💋 तेरी हँसी",
                "तेरी हँसी अब किसी और के लिए है, \nपर मेरा दिल अब भी उसी मुस्कान पे क़ैद है।"});

        shayaris.add(new String[]{"💞 तेरे वादे",
                "तेरे वादे अब भी याद हैं मुझे, \nबस तेरा साथ अब किसी और को मिल गया।"});

        shayaris.add(new String[]{"🌙 तेरा नाम",
                "तेरा नाम जब कोई लेता है, \nदिल खुद-ब-खुद मुस्कुरा उठता है।"});

        shayaris.add(new String[]{"💫 तेरी यादों में",
                "तेरी यादों में जीना सीखा है हमने, \nमोहब्बत में मरना भी आसान लगता है।"});

        shayaris.add(new String[]{"💋 तेरी धड़कन",
                "तेरी धड़कनों का रिदम अब भी सुनता हूँ, \nभले तू दूर हो, पर दिल अब भी तेरा है।"});

        shayaris.add(new String[]{"🌸 तेरा स्पर्श",
                "तेरा स्पर्श आज भी महसूस होता है, \nजैसे तू अभी पास ही बैठी हो।"});

        shayaris.add(new String[]{"❤️ तेरी चाहत",
                "तेरी चाहत अब इबादत बन गई है, \nतेरे बिना हर दिन सज़ा लगती है।"});

        shayaris.add(new String[]{"💞 वो लम्हा",
                "वो लम्हा जब तू मुस्कुराई थी, \nशायद वही मेरी ज़िंदगी का सबसे खूबसूरत पल था।"});

        shayaris.add(new String[]{"💖 अधूरा इश्क़",
                "वो अधूरा इश्क़ अब दास्तां बन गया, \nतेरा नाम अब भी हर दुआ में आता है।"});

        shayaris.add(new String[]{"🌹 तेरे बिना सुकून",
                "तेरे बिना अब कोई सुकून नहीं मिलता, \nहर मुस्कान में तेरा ही चेहरा आता है।"});

        shayaris.add(new String[]{"💫 खामोशी",
                "तेरी खामोशी भी कुछ कहती है, \nपर अब सुनने वाला कोई नहीं।"});

        shayaris.add(new String[]{"💋 तेरा इंतज़ार",
                "तेरा इंतज़ार अब आदत बन गया है, \nहर शाम तेरा नाम हवा में ढूँढता हूँ।"});

        shayaris.add(new String[]{"🔥 इश्क़ अधूरा",
                "इश्क़ अधूरा रह गया मगर यादें पूरी हैं, \nतू ना सही, पर एहसास ज़िंदा है अब भी।"});

        shayaris.add(new String[]{"❤️ तेरा साथ",
                "तेरा साथ अगर किस्मत में नहीं, \nतो तेरा नाम ही काफी है मेरी ज़िंदगी में।"});

        shayaris.add(new String[]{"🌸 तेरा असर",
                "तेरा असर कुछ ऐसा है मुझ पर, \nकि खुद से ज़्यादा तू महसूस होता है।"});

        shayaris.add(new String[]{"💞 तू ही तू",
                "जहाँ देखूँ वहाँ तू ही तू है, \nतेरे बिना अब कुछ भी नहीं है।"});

        shayaris.add(new String[]{"💋 तेरी आवाज़",
                "तेरी आवाज़ अब भी दिल में गूँजती है, \nजैसे रूह को सुकून मिल गया हो।"});

        shayaris.add(new String[]{"🔥 दिल की चाहत",
                "दिल की चाहत अब भी वही है, \nबस तू अब किसी और की कहानी है।"});

        shayaris.add(new String[]{"🌙 तेरे कदम",
                "तेरे कदम जहाँ पड़े थे कभी, \nवो रास्ते अब तक सुगंधित हैं।"});

        shayaris.add(new String[]{"💞 इकरार",
                "अगर इकरार किया था तूने मोहब्बत का, \nतो इंकार क्यों किया साथ चलने का?"});

        shayaris.add(new String[]{"❤️ आखिरी मुलाकात",
                "आखिरी बार जब देखा था तुझे, \nतब तू मुस्कुरा रही थी, और मैं टूट रहा था।"});

        shayaris.add(new String[]{"💋 तेरी नज़रों का नशा",
                "तेरी नज़रों में जो नशा है, \nवो किसी शराब में नहीं।"});

        shayaris.add(new String[]{"🌸 अधूरी कहानी",
                "हमारी कहानी अधूरी ही सही, \nपर इसमें तू है, यही काफी है।"});

        shayaris.add(new String[]{"💞 तेरी यादें",
                "तेरी यादें अब मेरी ज़िंदगी हैं, \nहर साँस में बस तू ही तू है।"});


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
            startActivity(new Intent(activity_love.this, Home_Activity.class));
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
        startActivity(new Intent(activity_love.this, Home_Activity.class));
        finish();
    }
}
