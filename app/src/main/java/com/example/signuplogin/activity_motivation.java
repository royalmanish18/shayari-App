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

public class activity_motivation extends AppCompatActivity {

    LinearLayout shayariContainer;
    ImageButton backArrow;
    ScrollView scrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_motivation);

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
        shayaris.add(new String[]{"💪 सफलता का मंत्र",
                "कदम बढ़ाते रहो तो राहें खुद बन जाएँगी,\nहार नहीं मानोगे तो जीत तुम्हारे साथ आएगी।"});

        shayaris.add(new String[]{"🌟 सपनों की उड़ान",
                "सपने वो नहीं जो नींद में आएँ,\nसपने वो हैं जो नींद उड़ाएँ।"});

        shayaris.add(new String[]{"🔥 खुद पर विश्वास",
                "खुद पर भरोसा रखो, दुनिया बदल जाएगी,\nजो हिम्मत हार जाए, वो राह कभी नहीं पाएगी।"});

        shayaris.add(new String[]{"🌈 उम्मीद की किरण",
                "हर अंधेरी रात के बाद सूरज उगता है,\nतुम भी उठो, तुम्हारा समय आने वाला है।"});

        shayaris.add(new String[]{"💫 मेहनत का फल",
                "मेहनत का कोई विकल्प नहीं,\nहर قطرा पसीने का फल मीठा होता है।"});

        shayaris.add(new String[]{"💪 हिम्मत का संदेश",
                "जब लगे राह मुश्किल है, तो हिम्मत और बढ़ाओ,\nक्योंकि सूरज सिर्फ अँधेरे के बाद चमकता है।"});

        shayaris.add(new String[]{"🌟 अपने सपने",
                "सपनों को सच करने के लिए रातें जागो,\nहर मुश्किल को चुनौती समझो, डर को मत मानो।"});

        shayaris.add(new String[]{"🔥 अडिग रहो",
                "जो गिरते हैं, वही उठते हैं,\nऔर जो उठते हैं, वही इतिहास रचते हैं।"});

        shayaris.add(new String[]{"🌈 संघर्ष की ताकत",
                "संघर्ष जितना बड़ा होगा, सफलता उतनी ही महान होगी,\nहौसले को कम मत होने दो।"});

        shayaris.add(new String[]{"💫 विश्वास की राह",
                "विश्वास रखो अपने अंदर की शक्ति पर,\nतुमसे बड़ी कोई ताकत इस दुनिया में नहीं।"});

        shayaris.add(new String[]{"💪 आगे बढ़ो",
                "अगर रुकोगे तो पीछे रह जाओगे,\nअगर बढ़ते रहोगे तो मंज़िल तुम्हारा इंतजार कर रही है।"});

        shayaris.add(new String[]{"🌟 परिवर्तन",
                "जो बदलता है वही आगे बढ़ता है,\nजो रुका रहता है वही पीछे रह जाता है।"});

        shayaris.add(new String[]{"🔥 मेहनत और इरादा",
                "इरादा मजबूत रखो, मेहनत लगातार करो,\nसपने अपनी मंज़िल खुद तय करेंगे।"});

        shayaris.add(new String[]{"🌈 सकारात्मक सोच",
                "सोच बदलो, दुनिया बदल जाएगी,\nहर मुश्किल सिर्फ़ एक नई सीख है।"});

        shayaris.add(new String[]{"💫 आत्म-विश्वास",
                "तुम वह हो जो सोचते हो,\nतुम कर सकते हो, बस खुद पर भरोसा रखो।"});

        shayaris.add(new String[]{"💪 लक्ष्य की ओर",
                "लक्ष्य के बिना जीवन अधूरा है,\nहर दिन लक्ष्य की ओर एक कदम बढ़ाओ।"});

        shayaris.add(new String[]{"🌟 जीत की कहानी",
                "हार मत मानो, यही तुम्हें जीत तक ले जाएगा,\nहर गिरावट तुम्हें मजबूत बनाती है।"});

        shayaris.add(new String[]{"🔥 समय की कीमत",
                "समय सबसे बड़ा गुरु है,\nजो इसका सम्मान करता है, वही सफलता पाता है।"});

        shayaris.add(new String[]{"🌈 आत्म-सशक्तिकरण",
                "अपने अंदर की आग को मत बुझाओ,\nतुम ही अपने भविष्य के निर्माता हो।"});

        shayaris.add(new String[]{"💫 संघर्ष का फल",
                "संघर्ष जितना कठिन होगा, फल उतना ही मीठा होगा,\nडर को छोड़ो और आगे बढ़ो।"});
        shayaris.add(new String[]{"💪 नई शुरुआत",
                "हर दिन एक नया अवसर है,\nकल की गलतियाँ छोड़ो और आज से शुरू करो।"});

        shayaris.add(new String[]{"🌟 मेहनत का फल",
                "मेहनत इतनी करो कि सफलता खुद रास्ता खोज ले,\nहार को बहाना मत बनाओ।"});

        shayaris.add(new String[]{"🔥 लक्ष्य की ओर",
                "लक्ष्य बड़ा रखो, मेहनत लगातार करो,\nचुनौतियाँ सिर्फ तुम्हें मजबूत बनाती हैं।"});

        shayaris.add(new String[]{"🌈 आत्म-विश्वास",
                "खुद पर भरोसा रखो, दुनिया खुद बदल जाएगी,\nजो सोचेगा वही कर सकता है।"});

        shayaris.add(new String[]{"💫 अडिग रहो",
                "मुश्किलें आएंगी, गिरना भी पड़ सकता है,\nलेकिन उठो और फिर से कोशिश करो।"});

        shayaris.add(new String[]{"💪 सकारात्मक सोच",
                "सोच बदलो, जिंदगी बदल जाएगी,\nहर समस्या के पीछे अवसर छिपा होता है।"});

        shayaris.add(new String[]{"🌟 संघर्ष की ताकत",
                "संघर्ष जितना बड़ा होगा, सफलता उतनी ही महान होगी,\nधैर्य रखो और हार मत मानो।"});

        shayaris.add(new String[]{"🔥 खुद पर भरोसा",
                "अगर तुम खुद पर भरोसा रखो,\nतो कोई भी कठिनाई तुम्हें रोक नहीं सकती।"});

        shayaris.add(new String[]{"🌈 सपनों की उड़ान",
                "सपने वही हैं जो नींद उड़ाएँ,\nजो दिल में हों और हिम्मत जगाएँ।"});

        shayaris.add(new String[]{"💫 बदलाव",
                "जो बदलते हैं वही आगे बढ़ते हैं,\nजो रुके रहते हैं वही पीछे रह जाते हैं।"});

        shayaris.add(new String[]{"💪 मेहनत का रास्ता",
                "रास्ता आसान नहीं होगा, लेकिन मेहनत जारी रखो,\nहर कदम तुम्हें मंज़िल के करीब ले जाएगा।"});

        shayaris.add(new String[]{"🌟 असफलता भी गुरु है",
                "असफलता सिर्फ सीख देती है,\nजो अनुभव से हार नहीं मानता, वही जीतता है।"});

        shayaris.add(new String[]{"🔥 विश्वास की शक्ति",
                "विश्वास रखो, कोशिश करो,\nहर असंभव संभव बन सकता है।"});

        shayaris.add(new String[]{"🌈 धैर्य",
                "धैर्य रखो, सफलता धीरे-धीरे मिलती है,\nलेकिन जो मिलता है वो हमेशा के लिए होता है।"});

        shayaris.add(new String[]{"💫 साहस",
                "साहस वह है जो डर के बावजूद आगे बढ़े,\nजो जोखिम लेता है वही इतिहास बनाता है।"});

        shayaris.add(new String[]{"💪 खुद की ताकत",
                "तुम वह हो जो सोचते हो,\nतुम ही अपनी जिंदगी के निर्माता हो।"});

        shayaris.add(new String[]{"🌟 उम्मीद",
                "उम्मीद की किरण हमेशा अंधेरों में भी दिखती है,\nबस उसे पहचानना और पकड़ना सीखो।"});

        shayaris.add(new String[]{"🔥 जीत की राह",
                "हार मत मानो, उठो और आगे बढ़ो,\nहर चुनौती तुम्हें मजबूत बनाती है।"});

        shayaris.add(new String[]{"🌈 समय की कीमत",
                "समय सबसे बड़ा शिक्षक है,\nजो इसका सम्मान करता है वही सफल होता है।"});

        shayaris.add(new String[]{"💫 प्रेरणा",
                "हर कठिनाई में छिपा है एक अवसर,\nजो पहचान लेता है वही आगे बढ़ता है।"});

        shayaris.add(new String[]{"💪 आत्म-निर्भरता",
                "खुद पर भरोसा ही सबसे बड़ी ताकत है,\nजो अपने पंखों पर उड़ सकता है, वही असली आज़ाद है।"});

        shayaris.add(new String[]{"🌟 हिम्मत",
                "हिम्मत मत हारो, कठिनाइयाँ सिर्फ परीक्षण हैं,\nजो सामना करता है वही आगे बढ़ता है।"});

        shayaris.add(new String[]{"🔥 मेहनत और लगन",
                "लगन से काम करो, मेहनत से डराओ मत,\nसफलता अपने आप तुम्हारे कदम चूमेगी।"});

        shayaris.add(new String[]{"🌈 आत्म-सम्मान",
                "अपने सम्मान को कभी मत गिरने दो,\nजो खुद को कमजोर समझे, दुनिया भी उसे कमजोर समझेगी।"});

        shayaris.add(new String[]{"💫 नए अवसर",
                "हर दिन नए अवसर लेकर आता है,\nपुरानी गलतियों को छोड़ो और आगे बढ़ो।"});

        shayaris.add(new String[]{"💪 सपनों की ताकत",
                "सपनों की ताकत से ही इंसान इतिहास बनाता है,\nजो सोचता है, वही कर सकता है।"});

        shayaris.add(new String[]{"🌟 निराशा से लड़ो",
                "निराशा आएगी, गिरावट भी होगी,\nलेकिन जो उठकर फिर चलता है वही विजेता है।"});

        shayaris.add(new String[]{"🔥 सीख",
                "हर गलती एक सीख है,\nजो सीखता है वही आगे बढ़ता है।"});

        shayaris.add(new String[]{"🌈 विश्वास",
                "विश्वास रखो अपने प्रयास पर,\nहर कठिनाई तुम्हारे लिए अवसर बन जाएगी।"});

        shayaris.add(new String[]{"💫 जुनून",
                "जुनून वो है जो थकावट में भी आगे बढ़ाए,\nजोश वो है जो डर को पीछे छोड़ दे।"});

        shayaris.add(new String[]{"💪 मेहनत का इनाम",
                "मेहनत का इनाम हमेशा मिलता है,\nबस धैर्य और लगन बनाए रखो।"});

        shayaris.add(new String[]{"🌟 अपनी राह",
                "अपनी राह खुद चुनो,\nजो दूसरों के पीछे चलेगा, वो कभी मंज़िल नहीं पाएगा।"});

        shayaris.add(new String[]{"🔥 चुनौतियाँ",
                "चुनौतियाँ इंसान को तोड़ने नहीं आतीं,\nवो इंसान को मजबूत बनाने आती हैं।"});

        shayaris.add(new String[]{"🌈 आत्म-विश्वास",
                "खुद पर विश्वास रखो, डर को दूर भगाओ,\nतुमसे बड़ा कोई नहीं।"});

        shayaris.add(new String[]{"💫 आगे बढ़ो",
                "रास्ता चाहे कठिन हो, कदम बढ़ाते रहो,\nहर मंज़िल तुमसे मिलने को तैयार है।"});

        shayaris.add(new String[]{"💪 सफलता की कुंजी",
                "सफलता की कुंजी है मेहनत + धैर्य + आत्म-विश्वास,\nजो ये अपनाएगा, वही जीत पाएगा।"});

        shayaris.add(new String[]{"🌟 नई ऊर्जा",
                "हर सुबह एक नई ऊर्जा लेकर आती है,\nउससे प्रेरणा लेकर आज कुछ बड़ा करो।"});

        shayaris.add(new String[]{"🔥 बदलाव",
                "जो बदलते हैं वही आगे बढ़ते हैं,\nजो रुके रहते हैं वही पीछे रह जाते हैं।"});

        shayaris.add(new String[]{"🌈 सपनों का पीछा",
                "सपनों का पीछा करो, डर को पीछे छोड़ दो,\nजो पीछे नहीं हटता, वही जीतता है।"});

        shayaris.add(new String[]{"💫 आत्म-सशक्तिकरण",
                "अपने अंदर की ताकत पहचानो,\nतुम अपने जीवन के निर्माता हो।"});

        shayaris.add(new String[]{"💪 उम्मीद की रोशनी",
                "हर अंधेरी रात के बाद सूरज उगता है,\nउम्मीद की रोशनी हमेशा साथ है।"});

        shayaris.add(new String[]{"🌟 संघर्ष",
                "संघर्ष जितना बड़ा होगा, सफलता उतनी ही मीठी होगी,\nहार मत मानो, आगे बढ़ते रहो।"});

        shayaris.add(new String[]{"🔥 मेहनत",
                "मेहनत कभी व्यर्थ नहीं जाती,\nहर कदम सफलता की ओर ले जाता है।"});
        shayaris.add(new String[]{"💪 संघर्ष की राह", "रुकना नहीं है, थकना नहीं है,\nहर गिरावट हमें मजबूत बनाती है।"});
        shayaris.add(new String[]{"🌟 मेहनत का फल", "मेहनत की चिंगारी, धैर्य की रौशनी,\nसफलता की राह खुद दिखाई देती है।"});
        shayaris.add(new String[]{"🔥 आत्म-विश्वास", "खुद पर विश्वास रखो, डर को पीछे छोड़ो,\nजो सोचेगा वही कर सकता है।"});
        shayaris.add(new String[]{"🌈 नई शुरुआत", "कल की गलती को भूल जाओ, आज फिर उठो,\nहर सुबह नए अवसर की सौगात लाती है।"});
        shayaris.add(new String[]{"💫 धैर्य की ताकत", "धैर्य रखो, तूफ़ान गुजर जाएंगे,\nहर अंधेरी रात के बाद सूरज चमकेगा।"});
        shayaris.add(new String[]{"💪 सपनों की उड़ान", "सपने वो हैं जो नींद उड़ाएँ,\nजो दिल में हों और हिम्मत जगाएँ।"});
        shayaris.add(new String[]{"🌟 जीत का मंत्र", "हार से मत डरियो, हार भी सीख देती है,\nजो उठकर चलता है, वही इतिहास रचता है।"});
        shayaris.add(new String[]{"🔥 विश्वास की राह", "विश्वास रखो अपने प्रयास पर,\nहर कठिनाई तुम्हारे लिए अवसर बन जाएगी।"});
        shayaris.add(new String[]{"🌈 साहस", "साहस वो है जो डर के बावजूद आगे बढ़े,\nजो जोखिम लेता है वही अपनी पहचान बनाता है।"});
        shayaris.add(new String[]{"💫 परिवर्तन", "जो बदलते हैं वही आगे बढ़ते हैं,\nजो रुके रहते हैं वही पीछे रह जाते हैं।"});
        shayaris.add(new String[]{"💪 निराशा से लड़ो", "निराशा आएगी, गिरावट भी होगी,\nजो उठकर फिर चलता है वही विजेता है।"});
        shayaris.add(new String[]{"🌟 आत्म-सशक्तिकरण", "अपने अंदर की आग को मत बुझाओ,\nतुम ही अपने भविष्य के निर्माता हो।"});
        shayaris.add(new String[]{"🔥 मेहनत और लगन", "लगन से काम करो, मेहनत से डराओ मत,\nसफलता अपने आप तुम्हारे कदम चूमेगी।"});
        shayaris.add(new String[]{"🌈 हिम्मत और उम्मीद", "हिम्मत रखो, उम्मीद बनाए रखो,\nअंधेरों के बाद ही उजाले का आनंद है।"});
        shayaris.add(new String[]{"💫 आत्म-विश्वास की मशाल", "विश्वास की मशाल जलाए रखो,\nरास्ते खुद-ब-खुद रोशन हो जाएंगे।"});
        shayaris.add(new String[]{"💪 लक्ष्य की ओर", "लक्ष्य के बिना जीवन अधूरा है,\nहर दिन लक्ष्य की ओर एक कदम बढ़ाओ।"});
        shayaris.add(new String[]{"🌟 कठिनाइयाँ", "कठिनाइयाँ तो आएँगी ही,\nजो सामना करेगा वही आगे बढ़ेगा।"});
        shayaris.add(new String[]{"🔥 सफलता की राह", "सफलता की राह आसान नहीं,\nलेकिन जो ठान लेता है वही मंज़िल पाता है।"});
        shayaris.add(new String[]{"🌈 आत्म-निर्भरता", "खुद पर भरोसा ही सबसे बड़ी ताकत है,\nजो अपने पंखों पर उड़ सकता है, वही असली आज़ाद है।"});
        shayaris.add(new String[]{"💫 सीख", "हर गलती एक सीख है,\nजो सीखता है वही आगे बढ़ता है।"});
        shayaris.add(new String[]{"💪 ऊर्जा", "हर सुबह एक नई ऊर्जा लेकर आती है,\nउसे पकड़ो और अपने सपनों की ओर बढ़ो।"});
        shayaris.add(new String[]{"🌟 बदलाव", "जो बदलते हैं वही आगे बढ़ते हैं,\nजो रुके रहते हैं वही पीछे रह जाते हैं।"});
        shayaris.add(new String[]{"🔥 मेहनत का इनाम", "मेहनत का इनाम हमेशा मिलता है,\nबस धैर्य और लगन बनाए रखो।"});
        shayaris.add(new String[]{"🌈 संघर्ष", "संघर्ष जितना बड़ा होगा, फल उतना ही मीठा होगा,\nहार मत मानो।"});
        shayaris.add(new String[]{"💫 जीत की ओर", "हार से मत डर, उठो और आगे बढ़,\nमंज़िल तुम्हारे इंतजार में है।"});
        shayaris.add(new String[]{"💪 आत्म-बल", "खुद में विश्वास रखो, शक्ति अनंत है,\nजो खुद को जानता है, वही असली विजेता है।"});
        shayaris.add(new String[]{"🌟 समय का महत्व", "समय सबसे बड़ा गुरु है,\nजो इसका सम्मान करता है, वही आगे बढ़ता है।"});
        shayaris.add(new String[]{"🔥 अपनी राह", "अपनी राह खुद चुनो,\nजो दूसरों के पीछे चलेगा, वो कभी मंज़िल नहीं पाएगा।"});
        shayaris.add(new String[]{"🌈 उम्मीद", "उम्मीद की किरण हमेशा अंधेरों में भी दिखती है,\nबस उसे पहचानना सीखो।"});
        shayaris.add(new String[]{"💫 साहसिक कदम", "डर को पीछे छोड़ो, साहस से बढ़ो,\nहर कदम तुम्हें मंज़िल के करीब ले जाएगा।"});
        shayaris.add(new String[]{"💪 जुनून", "जुनून वो है जो थकावट में भी आगे बढ़ाए,\nजोश वो है जो डर को पीछे छोड़ दे।"});
        shayaris.add(new String[]{"🌟 सकारात्मक सोच", "सोच बदलो, दृष्टिकोण बदल जाएगा,\nहर कठिनाई अवसर में बदल जाएगी।"});
        shayaris.add(new String[]{"🔥 आत्म-सम्मान", "अपने आत्म-सम्मान को कभी मत गिरने दो,\nजो खुद को कमजोर समझे, दुनिया भी उसे कमजोर समझेगी।"});
        shayaris.add(new String[]{"🌈 मेहनत और समय", "मेहनत का सही समय कभी व्यर्थ नहीं जाता,\nसफलता एक दिन खुद तुम्हारे पास आएगी।"});
        shayaris.add(new String[]{"💫 निरंतर प्रयास", "लगातार प्रयास ही सफलता की कुंजी है,\nहर गिरावट एक नई सीख देती है।"});
        shayaris.add(new String[]{"💪 लक्ष्य की राह", "लक्ष्य की ओर कदम बढ़ाओ,\nहर मुश्किल तुम्हें मजबूत बनाती है।"});
        shayaris.add(new String[]{"🌟 आत्म-विश्वास की शक्ति", "खुद पर भरोसा रखो, तुम किसी से कम नहीं,\nतुम अपनी तक़दीर खुद लिख सकते हो।"});
        shayaris.add(new String[]{"🔥 बदलाव की शुरुआत", "बदलाव खुद से शुरू होता है,\nजो खुद बदलता है, वही दुनिया बदलता है।"});
        shayaris.add(new String[]{"🌈 संघर्ष का फल", "संघर्ष जितना कठिन होगा, सफलता उतनी ही मीठी होगी,\nधैर्य रखो और हार मत मानो।"});
        shayaris.add(new String[]{"💫 प्रेरणा", "हर कठिनाई में छिपा है अवसर,\nजो पहचान लेता है वही आगे बढ़ता है।"});
        shayaris.add(new String[]{"💪 सफलता की कुंजी", "सफलता की कुंजी मेहनत + धैर्य + आत्म-विश्वास है,\nजो इसे अपनाएगा, वही जीत पाएगा।"});
        shayaris.add(new String[]{"🌟 हिम्मत और धैर्य", "हिम्मत रखो, धैर्य बनाए रखो,\nहर अंधेरा एक दिन उजाला बन जाएगा।"});
        shayaris.add(new String[]{"🔥 अपनी ताकत", "अपने अंदर की शक्ति को पहचानो,\nतुम ही अपने जीवन के निर्माता हो।"});
        shayaris.add(new String[]{"🌈 सपनों का पीछा", "सपनों का पीछा करो, डर को पीछे छोड़ दो,\nजो पीछे नहीं हटता, वही जीतता है।"});
        shayaris.add(new String[]{"💫 आत्म-सशक्तिकरण", "अपने अंदर की आग को बुझने मत दो,\nतुम ही अपनी जिंदगी की मशाल हो।"});
        shayaris.add(new String[]{"💪 उठो और बढ़ो",
                "जिंदगी में गिरना भी जरूरी है,\nक्योंकि गिरकर ही इंसान उड़ना सीखता है।"});

        shayaris.add(new String[]{"🌟 आत्म-विश्वास",
                "खुद पर भरोसा रखो, हर मुश्किल आसान हो जाएगी,\nजो खुद को जानता है वही जीतता है।"});

        shayaris.add(new String[]{"🔥 मेहनत का महत्व",
                "मेहनत का कोई विकल्प नहीं,\nजो लगातार प्रयास करता है वही सफलता पाता है।"});

        shayaris.add(new String[]{"🌈 धैर्य की ताकत",
                "धैर्य रखो, तूफ़ान भी गुजर जाएंगे,\nहर रात के बाद सूरज अपनी रोशनी लाता है।"});

        shayaris.add(new String[]{"💫 सपनों का पीछा",
                "सपनों का पीछा करो, डर को पीछे छोड़ दो,\nजो पीछे नहीं हटता, वही विजेता बनता है।"});

        shayaris.add(new String[]{"💪 नई शुरुआत",
                "कल की गलती को भूल जाओ,\nआज से फिर से शुरुआत करो।"});

        shayaris.add(new String[]{"🌟 विश्वास की शक्ति",
                "विश्वास रखो अपने अंदर की शक्ति पर,\nतुमसे बड़ी कोई ताकत इस दुनिया में नहीं।"});

        shayaris.add(new String[]{"🔥 संघर्ष की राह",
                "संघर्ष जितना कठिन होगा, सफलता उतनी ही मीठी होगी,\nहार मत मानो, आगे बढ़ते रहो।"});

        shayaris.add(new String[]{"🌈 साहसिक कदम",
                "जो कदम डर के बावजूद बढ़ते हैं,\nवो ही इतिहास रचते हैं।"});

        shayaris.add(new String[]{"💫 आत्म-सशक्तिकरण",
                "अपने अंदर की आग को मत बुझाओ,\nतुम ही अपने भविष्य के निर्माता हो।"});

        shayaris.add(new String[]{"💪 चुनौती स्वीकारो",
                "चुनौतियाँ डराने नहीं, बल्कि मजबूत बनाने आती हैं,\nजो सामना करेगा वही जीत पाएगा।"});

        shayaris.add(new String[]{"🌟 प्रेरणा",
                "हर कठिनाई में छिपा है अवसर,\nजो पहचान लेता है वही आगे बढ़ता है।"});

        shayaris.add(new String[]{"🔥 समय का महत्व",
                "समय सबसे बड़ा गुरु है,\nजो इसका सम्मान करता है वही सफल होता है।"});

        shayaris.add(new String[]{"🌈 मेहनत और लगन",
                "लगन से काम करो, मेहनत से डराओ मत,\nसफलता खुद कदम चूमेगी।"});

        shayaris.add(new String[]{"💫 आत्म-विश्वास की मशाल",
                "विश्वास की मशाल जलाए रखो,\nरास्ते खुद-ब-खुद रोशन हो जाएंगे।"});

        shayaris.add(new String[]{"💪 लक्ष्य की ओर",
                "लक्ष्य के बिना जीवन अधूरा है,\nहर दिन लक्ष्य की ओर एक कदम बढ़ाओ।"});

        shayaris.add(new String[]{"🌟 कठिनाइयाँ",
                "कठिनाइयाँ तो आएँगी ही,\nजो सामना करेगा वही आगे बढ़ेगा।"});

        shayaris.add(new String[]{"🔥 सफलता की राह",
                "सफलता की राह आसान नहीं,\nलेकिन जो ठान लेता है वही मंज़िल पाता है।"});

        shayaris.add(new String[]{"🌈 आत्म-निर्भरता",
                "खुद पर भरोसा ही सबसे बड़ी ताकत है,\nजो अपने पंखों पर उड़ सकता है, वही असली आज़ाद है।"});

        shayaris.add(new String[]{"💫 सीख",
                "हर गलती एक सीख है,\nजो सीखता है वही आगे बढ़ता है।"});

        shayaris.add(new String[]{"💪 ऊर्जा",
                "हर सुबह एक नई ऊर्जा लेकर आती है,\nउसे पकड़ो और अपने सपनों की ओर बढ़ो।"});

        shayaris.add(new String[]{"🌟 बदलाव",
                "जो बदलते हैं वही आगे बढ़ते हैं,\nजो रुके रहते हैं वही पीछे रह जाते हैं।"});

        shayaris.add(new String[]{"🔥 मेहनत का इनाम",
                "मेहनत का इनाम हमेशा मिलता है,\nबस धैर्य और लगन बनाए रखो।"});

        shayaris.add(new String[]{"🌈 संघर्ष",
                "संघर्ष जितना बड़ा होगा, फल उतना ही मीठा होगा,\nहार मत मानो।"});

        shayaris.add(new String[]{"💫 जीत की ओर",
                "हार से मत डर, उठो और आगे बढ़,\nमंज़िल तुम्हारे इंतजार में है।"});

        shayaris.add(new String[]{"💪 आत्म-बल",
                "खुद में विश्वास रखो, शक्ति अनंत है,\nजो खुद को जानता है, वही असली विजेता है।"});

        shayaris.add(new String[]{"🌟 समय की कीमत",
                "समय सबसे बड़ा शिक्षक है,\nजो इसका सम्मान करता है वही आगे बढ़ता है।"});

        shayaris.add(new String[]{"🔥 अपनी राह",
                "अपनी राह खुद चुनो,\nजो दूसरों के पीछे चलेगा, वो कभी मंज़िल नहीं पाएगा।"});

        shayaris.add(new String[]{"🌈 उम्मीद",
                "उम्मीद की किरण हमेशा अंधेरों में भी दिखती है,\nबस उसे पहचानना सीखो।"});

        shayaris.add(new String[]{"💫 साहसिक कदम",
                "डर को पीछे छोड़ो, साहस से बढ़ो,\nहर कदम तुम्हें मंज़िल के करीब ले जाएगा।"});

        shayaris.add(new String[]{"💪 जुनून",
                "जुनून वो है जो थकावट में भी आगे बढ़ाए,\nजोश वो है जो डर को पीछे छोड़ दे।"});

        shayaris.add(new String[]{"🌟 सकारात्मक सोच",
                "सोच बदलो, दृष्टिकोण बदल जाएगा,\nहर कठिनाई अवसर में बदल जाएगी।"});

        shayaris.add(new String[]{"🔥 आत्म-सम्मान",
                "अपने आत्म-सम्मान को कभी मत गिरने दो,\nजो खुद को कमजोर समझे, दुनिया भी उसे कमजोर समझेगी।"});

        shayaris.add(new String[]{"🌈 मेहनत और समय",
                "मेहनत का सही समय कभी व्यर्थ नहीं जाता,\nसफलता एक दिन खुद तुम्हारे पास आएगी।"});

        shayaris.add(new String[]{"💫 निरंतर प्रयास",
                "लगातार प्रयास ही सफलता की कुंजी है,\nहर गिरावट एक नई सीख देती है।"});

        shayaris.add(new String[]{"💪 लक्ष्य की राह",
                "लक्ष्य की ओर कदम बढ़ाओ,\nहर मुश्किल तुम्हें मजबूत बनाती है।"});

        shayaris.add(new String[]{"🌟 आत्म-विश्वास की शक्ति",
                "खुद पर भरोसा रखो, तुम किसी से कम नहीं,\nतुम अपनी तक़दीर खुद लिख सकते हो।"});

        shayaris.add(new String[]{"🔥 बदलाव की शुरुआत",
                "बदलाव खुद से शुरू होता है,\nजो खुद बदलता है, वही दुनिया बदलता है।"});

        shayaris.add(new String[]{"🌈 संघर्ष का फल",
                "संघर्ष जितना कठिन होगा, सफलता उतनी ही मीठी होगी,\nधैर्य रखो और हार मत मानो।"});

        shayaris.add(new String[]{"💫 प्रेरणा",
                "हर कठिनाई में छिपा है अवसर,\nजो पहचान लेता है वही आगे बढ़ता है।"});

        shayaris.add(new String[]{"💪 सफलता की कुंजी",
                "सफलता की कुंजी मेहनत + धैर्य + आत्म-विश्वास है,\nजो इसे अपनाएगा, वही जीत पाएगा।"});

        shayaris.add(new String[]{"🌟 हिम्मत और धैर्य",
                "हिम्मत रखो, धैर्य बनाए रखो,\nहर अंधेरा एक दिन उजाला बन जाएगा।"});

        shayaris.add(new String[]{"🔥 अपनी ताकत",
                "अपने अंदर की शक्ति को पहचानो,\nतुम ही अपने जीवन के निर्माता हो।"});
        shayaris.add(new String[]{"💪 विश्वास की ताकत",
                "विश्वास रखो अपने अंदर की शक्ति पर,\nजो खुद पर भरोसा करता है, वही जीतता है।"});

        shayaris.add(new String[]{"🌟 कठिन रास्ते",
                "रास्ता कठिन हो तो डरना नहीं,\nजो कदम बढ़ाता है, वही मंज़िल पाता है।"});

        shayaris.add(new String[]{"🔥 धैर्य और मेहनत",
                "धैर्य रखो और लगातार मेहनत करो,\nसफलता तुम्हारे कदमों में होगी।"});

        shayaris.add(new String[]{"🌈 सपनों की उड़ान",
                "सपने वो हैं जो नींद उड़ाएँ,\nजो दिल में हों और हिम्मत जगाएँ।"});

        shayaris.add(new String[]{"💫 हार से सीख",
                "हार से मत डर, हर गिरावट एक सीख है,\nजो उठकर आगे बढ़ता है वही विजेता है।"});

        shayaris.add(new String[]{"💪 आत्म-सशक्तिकरण",
                "अपने अंदर की आग को बुझने मत दो,\nतुम ही अपने भविष्य के निर्माता हो।"});

        shayaris.add(new String[]{"🌟 नया दिन",
                "हर नया दिन एक अवसर है,\nगलतियों को भूलो और आगे बढ़ो।"});

        shayaris.add(new String[]{"🔥 कठिनाइयाँ",
                "कठिनाइयाँ डराने नहीं आतीं,\nवो इंसान को मजबूत बनाने आती हैं।"});

        shayaris.add(new String[]{"🌈 साहसिक कदम",
                "जो डर के बावजूद कदम बढ़ाते हैं,\nवो ही इतिहास रचते हैं।"});

        shayaris.add(new String[]{"💫 लक्ष्य की ओर",
                "लक्ष्य के बिना जीवन अधूरा है,\nहर दिन लक्ष्य की ओर कदम बढ़ाओ।"});

        shayaris.add(new String[]{"💪 नई ऊर्जा",
                "हर सुबह नई ऊर्जा लेकर आती है,\nउसका स्वागत करो और अपने सपनों के पीछे भागो।"});

        shayaris.add(new String[]{"🌟 सफलता की राह",
                "सफलता की राह आसान नहीं,\nजो ठान लेता है वही मंज़िल पाता है।"});

        shayaris.add(new String[]{"🔥 आत्म-विश्वास",
                "खुद पर भरोसा रखो, तुम किसी से कम नहीं,\nतुम अपनी तक़दीर खुद लिख सकते हो।"});

        shayaris.add(new String[]{"🌈 बदलाव की शुरुआत",
                "बदलाव खुद से शुरू होता है,\nजो खुद बदलता है, वही दुनिया बदलता है।"});

        shayaris.add(new String[]{"💫 मेहनत का फल",
                "मेहनत का कोई विकल्प नहीं,\nजो लगातार प्रयास करता है वही सफलता पाता है।"});

        shayaris.add(new String[]{"💪 संघर्ष का महत्व",
                "संघर्ष जितना कठिन होगा, सफलता उतनी ही मीठी होगी,\nहार मत मानो।"});

        shayaris.add(new String[]{"🌟 उम्मीद की किरण",
                "उम्मीद की किरण हमेशा अंधेरों में भी दिखती है,\nबस उसे पहचानना और पकड़ना सीखो।"});

        shayaris.add(new String[]{"🔥 साहस",
                "साहस वो है जो डर के बावजूद आगे बढ़े,\nजो जोखिम लेता है वही अपनी पहचान बनाता है।"});

        shayaris.add(new String[]{"🌈 आत्म-सम्मान",
                "अपने आत्म-सम्मान को कभी मत गिरने दो,\nजो खुद को कमजोर समझे, दुनिया भी उसे कमजोर समझेगी।"});

        shayaris.add(new String[]{"💫 प्रेरणा",
                "हर कठिनाई में छिपा है अवसर,\nजो पहचान लेता है वही आगे बढ़ता है।"});

        shayaris.add(new String[]{"💪 अपनी ताकत",
                "अपने अंदर की शक्ति को पहचानो,\nतुम ही अपने जीवन के निर्माता हो।"});

        shayaris.add(new String[]{"🌟 हिम्मत और धैर्य",
                "हिम्मत रखो, धैर्य बनाए रखो,\nहर अंधेरा एक दिन उजाला बन जाएगा।"});

        shayaris.add(new String[]{"🔥 नई शुरुआत",
                "कल की गलती को भूल जाओ,\nआज से फिर से शुरुआत करो।"});

        shayaris.add(new String[]{"🌈 निरंतर प्रयास",
                "लगातार प्रयास ही सफलता की कुंजी है,\nहर गिरावट एक नई सीख देती है।"});

        shayaris.add(new String[]{"💫 सकारात्मक सोच",
                "सोच बदलो, दृष्टिकोण बदल जाएगा,\nहर कठिनाई अवसर में बदल जाएगी।"});

        shayaris.add(new String[]{"💪 आत्म-बल",
                "खुद में विश्वास रखो, शक्ति अनंत है,\nजो खुद को जानता है, वही असली विजेता है।"});

        shayaris.add(new String[]{"🌟 समय का महत्व",
                "समय सबसे बड़ा शिक्षक है,\nजो इसका सम्मान करता है वही आगे बढ़ता है।"});

        shayaris.add(new String[]{"🔥 सपनों का पीछा",
                "सपनों का पीछा करो, डर को पीछे छोड़ दो,\nजो पीछे नहीं हटता, वही जीतता है।"});

        shayaris.add(new String[]{"🌈 मेहनत और लगन",
                "लगन से काम करो, मेहनत से डराओ मत,\nसफलता खुद कदम चूमेगी।"});

        shayaris.add(new String[]{"💫 आत्म-विश्वास की मशाल",
                "विश्वास की मशाल जलाए रखो,\nरास्ते खुद-ब-खुद रोशन हो जाएंगे।"});

        shayaris.add(new String[]{"💪 जीत की ओर",
                "हार से मत डर, उठो और आगे बढ़,\nमंज़िल तुम्हारे इंतजार में है।"});

        shayaris.add(new String[]{"🌟 चुनौती स्वीकारो",
                "चुनौतियाँ डराने नहीं, बल्कि मजबूत बनाने आती हैं,\nजो सामना करेगा वही जीत पाएगा।"});

        shayaris.add(new String[]{"🔥 नई ऊर्जा",
                "हर सुबह नई ऊर्जा लेकर आती है,\nउसका स्वागत करो और अपने सपनों के पीछे भागो।"});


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
            startActivity(new Intent(activity_motivation.this, Home_Activity.class));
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
        startActivity(new Intent(activity_motivation.this, Home_Activity.class));
        finish();
    }
}
