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

public class activity_other extends AppCompatActivity {

    LinearLayout shayariContainer;
    ImageButton backArrow;
    ScrollView scrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_other);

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
        // 1. Holi Shayari 🌈
        shayaris.add(new String[]{"🎉 Holi की खुशियाँ", "रंगों की बौछार हो, खुशियों की बहार हो,\nआपके जीवन में प्यार और मिठास की भरमार हो।"});
        shayaris.add(new String[]{"🌸 Holi की मस्ती", "रंगों से खेलो, गुलाल उड़ाओ,\nहर दिल में खुशी और उमंग भर डालो।"});
        shayaris.add(new String[]{"🎨 रंगों की होली", "लाल, नीला, पीला और हरा,\nहर रंग में हो प्यार और त्योहार का जश्न।"});

// 2. Diwali Shayari 🪔
        shayaris.add(new String[]{"🪔 Diwali की रौशनी", "दीपों की रौशनी से रोशन हो आपका घर,\nसफलता और खुशियों से भरा रहे जीवन आपका।"});
        shayaris.add(new String[]{"✨ दीपावली की शुभकामनाएं", "इस दीपावली आपके जीवन में खुशियों की बारिश हो,\nअंधेरों में रौशनी हमेशा बनी रहे।"});
        shayaris.add(new String[]{"🎆 पटाखों की हो मस्ती", "पटाखों की धमक, मिठाईयों का स्वाद,\nदीपावली का त्यौहार हो सबसे खास।"});

// 3. Eid Shayari 🌙
        shayaris.add(new String[]{"🌙 Eid Mubarak", "ईद का चाँद लेकर आया खुशियाँ,\nआपके घर में मिठास और प्यार की बहार हो।"});
        shayaris.add(new String[]{"🎁 Eid की मिठास", "ईद के इस पावन अवसर पर,\nआपको और आपके परिवार को ढेर सारी खुशियाँ मिले।"});

// 4. Christmas Shayari 🎄
        shayaris.add(new String[]{"🎄 Merry Christmas", "क्रिसमस की रौशनी में जगमगाए आपका घर,\nप्यार और मस्ती से भरी रहे ये त्यौहार।"});
        shayaris.add(new String[]{"🎅 क्रिसमस की बधाई", "सांता क्लॉज की खुशियाँ और उपहार,\nआपके जीवन में लाएँ सुख और प्यार।"});

// 5. Raksha Bandhan Shayari 🤝
        shayaris.add(new String[]{"🎁 Raksha Bandhan की बधाई", "भाई-बहन का प्यार अटूट रहे,\nरक्षा का यह बंधन हमेशा मजबूत रहे।"});
        shayaris.add(new String[]{"💖 Rakhi की शुभकामनाएं", "बहन का प्यार, भाई की सुरक्षा,\nये बंधन हमेशा रहे अनमोल।"});

// 6. New Year Shayari 🎆
        shayaris.add(new String[]{"🎇 नया साल मुबारक", "नया साल नई खुशियाँ, नई उम्मीदें,\nहर दिन आपके लिए लाए सफलता और आनंद।"});
        shayaris.add(new String[]{"🌟 Happy New Year", "बीते साल की गलतियों को भूल जाओ,\nइस नए साल में अपने सपनों को साकार करो।"});

// 7. Birthday Shayari 🎂
        shayaris.add(new String[]{"🎉 जन्मदिन की शुभकामनाएं", "आपका जन्मदिन खुशियों और प्यार से भरा हो,\nसफलता आपके कदम चूमे।"});
        shayaris.add(new String[]{"🎂 Happy Birthday", "आज का दिन आपके लिए खास हो,\nहर ख्वाहिश पूरी हो और हर सपना सच हो।"});

// 8. Independence / Republic Day Shayari 🇮🇳
        shayaris.add(new String[]{"🇮🇳 स्वतंत्रता दिवस", "जयहिंद! देश की मिट्टी की खुशबू,\nहमारे दिलों में हमेशा रहे स्वाभिमान।"});
        shayaris.add(new String[]{"🇮🇳 गणतंत्र दिवस", "धरती पर सितारे की तरह चमके हमारा भारत,\nहमेशा ऊँचा रहे हमारा तिरंगा।"});

// 9. Thanksgiving Shayari 🍁
        shayaris.add(new String[]{"🦃 Thanksgiving", "शुक्रिया उन पलों का, जो खुशियाँ लाए,\nशुक्रिया उन लोगों का, जो हमेशा साथ रहे।"});
        shayaris.add(new String[]{"🍂 Thanksgiving की शुभकामनाएं", "इस Thanksgiving पर आपके जीवन में प्यार,\nसुख और उमंग बनी रहे।"});

// 10. Summer Shayari ☀️
        shayaris.add(new String[]{"🌞 गर्मियों का मज़ा", "धूप में खेलो, ठंडी मिठाई खाओ,\nगर्मी की मस्ती हर दिल को भाए।"});
        shayaris.add(new String[]{"🏖️ Summer Holidays", "समर होलीडे में मौज मस्ती करो,\nसूरज की किरणें खुशियों की तरह चमको।"});
        shayaris.add(new String[]{"🍉 Summer Refresh", "तरबूज और नींबू पानी, ठंडी हवा,\nगर्मी में भी जीवन में भर दो मिठास।"});

// 11. Winter Shayari ❄️
        shayaris.add(new String[]{"⛄ सर्दियों की रौनक", "सर्दियों की ठंडी हवा में गर्म चाय,\nदोस्ती और प्यार से भरा घर हर दिन।"});
        shayaris.add(new String[]{"❄️ Winter Magic", "ठंडी रातें और गर्म कंबल,\nसर्दियों की मस्ती में दिल भी खुश रहे।"});

// 12. General Celebration Shayari 🎊
        shayaris.add(new String[]{"🎉 उत्सव की खुशियाँ", "हर त्यौहार लाए आपके जीवन में खुशियाँ,\nहर दिन हो प्यार और उमंग से भरा।"});
        shayaris.add(new String[]{"🌟 ख़ास अवसर", "हर अवसर खास हो, हर दिन त्योहार जैसा हो,\nआपका जीवन हमेशा रंगीन और खुशहाल रहे।"});
        shayaris.add(new String[]{"🎇 जश्न की उमंग", "हर दिन जश्न की तरह हो, हर पल खुशियों से भरा,\nआपके जीवन में हमेशा उत्सव का रंग छाया रहे।"});
// 13. Holi Fun Shayari 🌈
        shayaris.add(new String[]{"🎨 रंगों की होली", "गुलाल उड़ा, पानी की बौछार,\nहँसी और मस्ती से भरा हर त्यौहार।"});
        shayaris.add(new String[]{"🌸 Holi की उमंग", "रंग लगाओ, गाने गाओ,\nदोस्तों के साथ होली मनाओ।"});

// 14. Diwali Sweetness 🪔
        shayaris.add(new String[]{"🍬 मिठाइयों की खुशबू", "रंग-बिरंगी मिठाइयाँ, दीपों की रौशनी,\nदीपावली में हो आपके जीवन की हर खुशी।"});
        shayaris.add(new String[]{"🎇 पटाखों का धमाल", "पटाखों की गूँज, घर की रौशनी,\nखुशियों से भरा हो हर दीवाली का पल।"});

// 15. Eid Joy 🌙
        shayaris.add(new String[]{"🌙 Eid की खुशियाँ", "चाँद की रोशनी और मिठाइयों का स्वाद,\nईद पर हर दिल में खुशियों का आदान।"});
        shayaris.add(new String[]{"🎁 Eid Mubarak", "मोहब्बत और भाईचारे की मिठास,\nईद पर सबके चेहरे पर हो खुशियों की बात।"});

// 16. Christmas Cheer 🎄
        shayaris.add(new String[]{"🎅 Santa का मज़ा", "सांता के साथ खुशियाँ बाँटो,\nउपहारों में प्यार की मिठास लाओ।"});
        shayaris.add(new String[]{"🎄 Christmas का जादू", "घरों में रौशनी, दिलों में प्यार,\nक्रिसमस का त्यौहार हो सबके लिए खास।"});

// 17. Raksha Bandhan Love 🤝
        shayaris.add(new String[]{"💖 भाई-बहन का प्यार", "राखी का बंधन हमेशा बना रहे,\nभाई और बहन का प्यार अटूट रहे।"});
        shayaris.add(new String[]{"🎁 Rakhi की खुशियाँ", "स्नेह और सुरक्षा का बंधन,\nहर साल इस दिन को मनाएं हम सभी।"});

// 18. New Year Celebration 🎆
        shayaris.add(new String[]{"🎇 नया साल", "नए साल में नई उम्मीदें,\nसपने सच हों और खुशियाँ भरपूर।"});
        shayaris.add(new String[]{"🌟 Happy New Year", "बीते साल की गलतियों को भूल जाओ,\nइस साल अपने सपनों को साकार करो।"});

// 19. Birthday Wishes 🎂
        shayaris.add(new String[]{"🎉 जन्मदिन का जश्न", "केक काटो, खुशियाँ बांटो,\nजन्मदिन पर हर ख्वाहिश पूरी हो।"});
        shayaris.add(new String[]{"🎁 Birthday Special", "आपका दिन हो खास और यादगार,\nसफलता और प्यार से भरा हर बार।"});

// 20. Independence Day 🇮🇳
        shayaris.add(new String[]{"🇮🇳 आज़ादी की खुशियाँ", "तिरंगा ऊँचा रहे हर दिल में,\nस्वतंत्रता का गर्व हर पल महसूस हो।"});
        shayaris.add(new String[]{"🎆 स्वतंत्रता दिवस", "देशभक्ति का जज़्बा हमेशा रहे,\nहमारा भारत महान हमेशा चमके।"});

// 21. Republic Day 🇮🇳
        shayaris.add(new String[]{"🇮🇳 गणतंत्र दिवस", "ध्वज फहराओ, गर्व जताओ,\nदेश की शान में हमेशा साथ निभाओ।"});
        shayaris.add(new String[]{"🎇 Republic Day", "शौर्य और वीरता का उत्सव मनाओ,\nगणतंत्र दिवस पर देशभक्ति दिखाओ।"});

// 22. Thanksgiving 🍁
        shayaris.add(new String[]{"🦃 Thanksgiving", "शुक्रिया उन पलों का जो खुशियाँ लाए,\nशुक्रिया उन लोगों का जो साथ हमेशा रहें।"});
        shayaris.add(new String[]{"🍂 Thanksgiving का जश्न", "प्रेम और आभार का त्यौहार हो,\nआपके जीवन में हमेशा सुख-समृद्धि बनी रहे।"});

// 23. Summer Fun ☀️
        shayaris.add(new String[]{"🌞 Summer की धूप", "धूप में खेलो, ठंडी मिठाई खाओ,\nगर्मी में भी जीवन में खुशियाँ लाओ।"});
        shayaris.add(new String[]{"🏖️ Summer Holidays", "समर होलीडे में मौज करो,\nसूरज की किरणों में हर दिन चमको।"});
        shayaris.add(new String[]{"🍉 Summer Refresh", "तरबूज और नींबू पानी, ठंडी हवा,\nगर्मी में भी खुशियों का मज़ा पाओ।"});

// 24. Winter Magic ❄️
        shayaris.add(new String[]{"⛄ Winter की मस्ती", "ठंडी हवा और गर्म कंबल,\nसर्दियों में दोस्तों के साथ खुशियाँ मनाओ।"});
        shayaris.add(new String[]{"❄️ Winter का जादू", "सर्दियों की रातें, गर्म चाय के साथ,\nहर पल हो दिल को भाए।"});

// 25. General Celebration 🎊
        shayaris.add(new String[]{"🎉 उत्सव का रंग", "हर दिन जश्न का मौका लाए,\nखुशियों और प्यार से भरा हो हर पल।"});
        shayaris.add(new String[]{"🌟 खास अवसर", "हर अवसर हो यादगार और प्यारा,\nआपके जीवन में हमेशा खुशियाँ रहें।"});
        shayaris.add(new String[]{"🎇 जश्न की उमंग", "हर त्यौहार हो रंगीन, हर दिल में उमंग,\nजीवन का हर दिन हो उत्सव की तरह।"});
// 26. Holi Special 🌈
        shayaris.add(new String[]{"🎉 रंगों का त्योहार", "गुलाल और पानी की मस्ती,\nहर दिल में हो खुशियों की बौछार।"});
        shayaris.add(new String[]{"🌸 Holi की धूम", "दोस्तों के संग खेलो होली,\nहर रंग में भरे प्यार और खुशी।"});
        shayaris.add(new String[]{"🎨 रंगीन पल", "लाल, नीला, पीला और हरा,\nहर रंग में जीवन में खुशियाँ लाओ।"});

// 27. Diwali Vibes 🪔
        shayaris.add(new String[]{"✨ दीपावली की मिठास", "घरों में दीप जलाएं, खुशियाँ मनाएं,\nसफलता और समृद्धि से जीवन भर जाए।"});
        shayaris.add(new String[]{"🎆 पटाखों की रौशनी", "पटाखों की चमक, घर की रौनक,\nहर घर में खुशियों की बौछार।"});
        shayaris.add(new String[]{"🍬 मिठाईयों की मिठास", "रंग-बिरंगी मिठाइयाँ, दीपों की रौशनी,\nदीपावली में हर दिल में उमंग।"});

// 28. Eid Joy 🌙
        shayaris.add(new String[]{"🌙 Eid का त्योहार", "चाँद की रोशनी और मिठाइयों का स्वाद,\nईद पर हर दिल में खुशियों का आदान।"});
        shayaris.add(new String[]{"🎁 Eid Mubarak", "मोहब्बत और भाईचारे की मिठास,\nईद पर सबके चेहरे पर खुशियों की बात।"});
        shayaris.add(new String[]{"🌟 Eid Celebration", "ईद की दुआओं से भरा हो जीवन,\nहर दिन प्यार और उमंग से झिलमिलाए।"});

// 29. Christmas 🎄
        shayaris.add(new String[]{"🎅 Santa की खुशी", "सांता क्लॉज लाए उपहार,\nघर-आँगन में प्यार और खुशी की बहार।"});
        shayaris.add(new String[]{"🎄 Merry Christmas", "क्रिसमस की रौशनी और गीत,\nहर दिल में भर दें उमंग और मस्ती की रीत।"});
        shayaris.add(new String[]{"✨ Christmas Magic", "सर्दियों की ठंडी रातों में,\nगर्मी और खुशियों की मिठास पाएं।"});

// 30. Raksha Bandhan 🤝
        shayaris.add(new String[]{"💖 भाई-बहन का बंधन", "राखी के इस पावन दिन,\nभाई-बहन का प्यार रहे हमेशा अटल।"});
        shayaris.add(new String[]{"🎁 Rakhi Celebration", "बहन का प्यार, भाई की सुरक्षा,\nस्नेह का यह बंधन हो अनमोल।"});
        shayaris.add(new String[]{"🌟 Raksha Bandhan Special", "स्नेह और प्यार की मिठास,\nहर घर में राखी का जश्न मनाएं।"});

// 31. New Year 🎆
        shayaris.add(new String[]{"🎇 नया साल खुशियों भरा", "नए साल में नई उम्मीदें,\nसपने सच हों और जीवन सफल बने।"});
        shayaris.add(new String[]{"🌟 Happy New Year", "बीते साल की गलतियों को भूल जाओ,\nइस साल अपने सपनों को साकार करो।"});
        shayaris.add(new String[]{"✨ New Year Celebration", "हर दिन हो उत्सव की तरह रंगीन,\nहर पल जीवन में खुशियों से भरा।"});

// 32. Birthday 🎂
        shayaris.add(new String[]{"🎉 जन्मदिन की बधाई", "केक काटो और खुशियाँ मनाओ,\nहर ख्वाहिश पूरी हो और सपने सच हो।"});
        shayaris.add(new String[]{"🎁 Birthday Wishes", "आज का दिन आपके लिए खास हो,\nसफलता और प्यार से भरा हर बार।"});
        shayaris.add(new String[]{"🌟 Birthday Celebration", "जन्मदिन का जश्न हो यादगार,\nहर पल खुशियों से भरा जीवन आपका।"});

// 33. Independence Day 🇮🇳
        shayaris.add(new String[]{"🇮🇳 स्वतंत्रता का जश्न", "तिरंगा ऊँचा रहे, देश की शान बढ़े,\nस्वतंत्रता की खुशियाँ हर दिल में भर जाएं।"});
        shayaris.add(new String[]{"🎆 Independence Day", "देशभक्ति और वीरता का त्यौहार,\nहर भारतीय के दिल में गर्व जगाए।"});
        shayaris.add(new String[]{"🌟 Freedom Celebration", "स्वतंत्रता का यह दिन यादगार बने,\nदेशभक्ति की भावना हर जगह रहे।"});

// 34. Republic Day 🇮🇳
        shayaris.add(new String[]{"🇮🇳 गणतंत्र दिवस की बधाई", "ध्वज फहराओ, गर्व जताओ,\nदेश की शान में हमेशा साथ निभाओ।"});
        shayaris.add(new String[]{"🎇 Republic Day", "शौर्य और वीरता का उत्सव मनाओ,\nगणतंत्र दिवस पर देशभक्ति दिखाओ।"});
        shayaris.add(new String[]{"🌟 Republic Day Celebration", "हर भारतीय दिल से कहे जय हिंद,\nदेशभक्ति का जज़्बा हमेशा ऊँचा रहे।"});

// 35. Thanksgiving 🍁
        shayaris.add(new String[]{"🦃 Thanksgiving Celebration", "शुक्रिया उन पलों का, जो खुशियाँ लाए,\nशुक्रिया उन लोगों का, जो हमेशा साथ रहें।"});
        shayaris.add(new String[]{"🍂 Thanksgiving Wishes", "प्रेम और आभार का त्यौहार हो,\nआपके जीवन में हमेशा सुख-समृद्धि बनी रहे।"});
        shayaris.add(new String[]{"🌟 Thanksgiving Joy", "शुक्रिया हर उस चीज़ का जो हमें मिली,\nखुशियों और प्यार से भरा दिन हो।"});

// 36. Summer ☀️
        shayaris.add(new String[]{"🌞 Summer Fun", "धूप में खेलो, ठंडी मिठाई खाओ,\nगर्मी में भी जीवन में खुशियाँ लाओ।"});
        shayaris.add(new String[]{"🏖️ Summer Holidays", "समर होलीडे में मौज करो,\nसूरज की किरणों में हर दिन चमको।"});
        shayaris.add(new String[]{"🍉 Summer Refresh", "तरबूज और नींबू पानी, ठंडी हवा,\nगर्मी में भी खुशियों का मज़ा पाओ।"});

// 37. Winter ❄️
        shayaris.add(new String[]{"⛄ Winter Masti", "ठंडी हवा और गर्म कंबल,\nसर्दियों में दोस्तों के साथ खुशियाँ मनाओ।"});
        shayaris.add(new String[]{"❄️ Winter Magic", "सर्दियों की रातें, गर्म चाय के साथ,\nहर पल हो दिल को भाए।"});
        shayaris.add(new String[]{"🌟 Winter Celebration", "सर्दियों का जादू हर दिल में बसाए,\nगर्माहट और मस्ती से जीवन भर जाए।"});

// 38. General Celebration 🎊
        shayaris.add(new String[]{"🎉 Festival Joy", "हर दिन जश्न का मौका लाए,\nखुशियों और प्यार से भरा हो हर पल।"});
        shayaris.add(new String[]{"🌟 Special Occasion", "हर अवसर हो यादगार और प्यारा,\nआपके जीवन में हमेशा खुशियाँ रहें।"});
        shayaris.add(new String[]{"🎇 Celebration Vibes", "हर त्यौहार हो रंगीन, हर दिल में उमंग,\nजीवन का हर दिन हो उत्सव की तरह।"});
// 39. Holi मस्ती 🌈
        shayaris.add(new String[]{"🌸 Holi Fun", "रंग बिखेरो, हँसी फैलाओ,\nदोस्तों और परिवार के संग होली मनाओ।"});
        shayaris.add(new String[]{"🎨 रंगों का त्योहार", "लाल, नीला, पीला, हरा,\nहर रंग में जीवन में खुशियाँ भर दो।"});

// 40. Diwali दीपावली 🪔
        shayaris.add(new String[]{"✨ Diwali Lights", "दीपों की रौशनी से रोशन हो घर,\nसफलता और खुशियों से भरा हो हर घर।"});
        shayaris.add(new String[]{"🎆 पटाखों का धमाल", "पटाखों की गूँज, मिठाइयों का स्वाद,\nदीपावली का हर पल हो खास।"});

// 41. Eid Celebration 🌙
        shayaris.add(new String[]{"🌟 Eid Special", "चाँद की रोशनी और मिठाइयों की मिठास,\nईद पर हर दिल में हो खुशियों की बहार।"});
        shayaris.add(new String[]{"🎁 Eid Mubarak", "भाईचारे और प्यार का त्योहार,\nईद के दिन सबके चेहरे पर हो हँसी।"});

// 42. Christmas Joy 🎄
        shayaris.add(new String[]{"🎅 Santa का जादू", "सांता के उपहार, घर की रौशनी,\nखुशियों से भरा हर क्रिसमस का दिन।"});
        shayaris.add(new String[]{"✨ Christmas Magic", "घरों में रोशनी, दिलों में प्यार,\nक्रिसमस का जश्न हो हर जगह।"});

// 43. Raksha Bandhan 🤝
        shayaris.add(new String[]{"💖 भाई-बहन का प्यार", "राखी का बंधन अटूट रहे,\nभाई-बहन का प्यार हमेशा बना रहे।"});
        shayaris.add(new String[]{"🎁 Rakhi Celebration", "स्नेह और सुरक्षा का बंधन,\nहर साल इस दिन को मनाएं।"});

// 44. New Year 🎆
        shayaris.add(new String[]{"🎇 New Year Celebration", "नए साल में नई उम्मीदें,\nसपने सच हों और खुशियाँ भरपूर।"});
        shayaris.add(new String[]{"🌟 Happy New Year", "बीते साल की गलतियों को भूल जाओ,\nइस साल अपने सपनों को साकार करो।"});

// 45. Birthday 🎂
        shayaris.add(new String[]{"🎉 Birthday Fun", "केक काटो, खुशियाँ मनाओ,\nहर ख्वाहिश पूरी हो और सपने सच हो।"});
        shayaris.add(new String[]{"🎁 Birthday Wishes", "आपका दिन हो खास और यादगार,\nसफलता और प्यार से भरा हो हर बार।"});

// 46. Independence Day 🇮🇳
        shayaris.add(new String[]{"🇮🇳 स्वतंत्रता का जश्न", "तिरंगा ऊँचा रहे, देश की शान बढ़े,\nस्वतंत्रता की खुशियाँ हर दिल में भर जाएं।"});
        shayaris.add(new String[]{"🎆 Independence Day", "देशभक्ति का उत्सव हर घर में,\nभारत की शान हमेशा चमकती रहे।"});

// 47. Republic Day 🇮🇳
        shayaris.add(new String[]{"🇮🇳 गणतंत्र दिवस", "ध्वज फहराओ, गर्व जताओ,\nदेश की शान में हमेशा साथ निभाओ।"});
        shayaris.add(new String[]{"🌟 Republic Day Celebration", "शौर्य और वीरता का उत्सव मनाओ,\nगणतंत्र दिवस पर हर भारतीय गर्व महसूस करे।"});

// 48. Thanksgiving 🍁
        shayaris.add(new String[]{"🦃 Thanksgiving Joy", "शुक्रिया उन पलों का जो खुशियाँ लाए,\nशुक्रिया उन लोगों का जो हमेशा साथ रहे।"});
        shayaris.add(new String[]{"🍂 Thanksgiving Wishes", "प्रेम और आभार का त्योहार हो,\nआपके जीवन में सुख और समृद्धि बनी रहे।"});

// 49. Summer ☀️
        shayaris.add(new String[]{"🌞 Summer Vibes", "धूप में खेलो, ठंडी मिठाई खाओ,\nगर्मी में भी जीवन में खुशियाँ लाओ।"});
        shayaris.add(new String[]{"🏖️ Summer Holidays", "समर होलीडे में मौज करो,\nसूरज की किरणों में हर दिन चमको।"});
        shayaris.add(new String[]{"🍉 Summer Refresh", "तरबूज और नींबू पानी, ठंडी हवा,\nगर्मी में भी खुशियों का मज़ा पाओ।"});

// 50. Winter ❄️
        shayaris.add(new String[]{"⛄ Winter Magic", "ठंडी हवाएँ, गर्म चाय,\nसर्दियों में मस्ती और प्यार साथ लाएं।"});
        shayaris.add(new String[]{"❄️ Winter Fun", "सर्दियों की रातें, गर्म कंबल,\nहर पल हो दिल को भाए।"});
        shayaris.add(new String[]{"🌟 Winter Celebration", "सर्दियों का जादू हर दिल में बसाए,\nगर्माहट और मस्ती से जीवन भर जाए।"});

// 51. General Celebration 🎊
        shayaris.add(new String[]{"🎉 Festival Joy", "हर दिन जश्न का मौका लाए,\nखुशियों और प्यार से भरा हो हर पल।"});
        shayaris.add(new String[]{"🌟 Special Occasion", "हर अवसर हो यादगार और प्यारा,\nआपके जीवन में हमेशा खुशियाँ रहें।"});
        shayaris.add(new String[]{"🎇 Celebration Vibes", "हर त्यौहार हो रंगीन, हर दिल में उमंग,\nजीवन का हर दिन हो उत्सव की तरह।"});
// 52. Holi Celebration 🌈
        shayaris.add(new String[]{"🌸 Holi Masti", "रंगों की बहार, खुशियों का त्योहार,\nहर दिल में उमंग और प्यार छा जाए।"});
        shayaris.add(new String[]{"🎨 रंगों का जश्न", "दोस्तों संग गुलाल उड़ाओ,\nहर रंग में हँसी और मस्ती लाओ।"});

// 53. Diwali Delight 🪔
        shayaris.add(new String[]{"✨ दीपावली की रौशनी", "घर-आँगन में दीप जलाओ,\nहर दिन खुशी और मिठास से भर जाओ।"});
        shayaris.add(new String[]{"🎆 पटाखों की धमक", "पटाखों की गूँज, मिठाइयों की खुशबू,\nदीपावली हर घर में रंग भर दे।"});

// 54. Eid Vibes 🌙
        shayaris.add(new String[]{"🌟 Eid की मिठास", "चाँद की रोशनी और भाईचारे की मिठास,\nईद पर हर दिल में खुशी की बहार हो।"});
        shayaris.add(new String[]{"🎁 Eid Mubarak", "प्यार और दुआओं का त्योहार,\nईद पर हर चेहरे पर मुस्कान हो।"});

// 55. Christmas 🎄
        shayaris.add(new String[]{"🎅 Santa की खुशी", "सांता के उपहार और प्यार की मिठास,\nक्रिसमस पर हर घर में उमंग और रौशनी।"});
        shayaris.add(new String[]{"✨ Merry Christmas", "सर्दियों की रातें रोशन हो जाएं,\nहर दिल में खुशियों की मिठास छा जाए।"});

// 56. Raksha Bandhan 🤝
        shayaris.add(new String[]{"💖 भाई-बहन का बंधन", "राखी का प्यार हमेशा बना रहे,\nस्नेह और सुरक्षा का बंधन अटूट रहे।"});
        shayaris.add(new String[]{"🎁 Rakhi Special", "बहन का प्यार, भाई की सुरक्षा,\nहर घर में राखी का त्योहार मनाओ।"});

// 57. New Year 🎆
        shayaris.add(new String[]{"🎇 नया साल", "नए साल में नई उम्मीदें और खुशियाँ,\nसपने सच हों और जीवन सफल बने।"});
        shayaris.add(new String[]{"🌟 Happy New Year", "बीते साल की गलतियों को भूल जाओ,\nइस साल अपने सपनों को साकार करो।"});

// 58. Birthday 🎂
        shayaris.add(new String[]{"🎉 जन्मदिन का जश्न", "केक काटो और खुशियाँ मनाओ,\nहर ख्वाहिश पूरी हो और सपने सच हो।"});
        shayaris.add(new String[]{"🎁 Birthday Wishes", "आपका दिन खास हो, हर पल यादगार,\nसफलता और प्यार से भरा हर बार।"});

// 59. Independence Day 🇮🇳
        shayaris.add(new String[]{"🇮🇳 स्वतंत्रता दिवस", "तिरंगा ऊँचा रहे और देश की शान बढ़े,\nहर भारतीय दिल में गर्व महसूस करे।"});
        shayaris.add(new String[]{"🎆 Independence Day Celebration", "देशभक्ति और वीरता का त्योहार,\nस्वतंत्रता की खुशियाँ हर घर में।"});

// 60. Republic Day 🇮🇳
        shayaris.add(new String[]{"🇮🇳 गणतंत्र दिवस", "ध्वज फहराओ, गर्व जताओ,\nदेश की शान में हमेशा साथ निभाओ।"});
        shayaris.add(new String[]{"🌟 Republic Day", "शौर्य और वीरता का उत्सव मनाओ,\nगणतंत्र दिवस पर देशभक्ति दिखाओ।"});

// 61. Thanksgiving 🍁
        shayaris.add(new String[]{"🦃 Thanksgiving", "शुक्रिया उन पलों का जो खुशियाँ लाए,\nशुक्रिया उन लोगों का जो हमेशा साथ रहें।"});
        shayaris.add(new String[]{"🍂 Thanksgiving Wishes", "प्रेम और आभार का त्यौहार हो,\nआपके जीवन में सुख और समृद्धि बनी रहे।"});

// 62. Summer ☀️
        shayaris.add(new String[]{"🌞 Summer Fun", "धूप में खेलो, ठंडी मिठाई खाओ,\nगर्मी में भी जीवन में खुशियाँ लाओ।"});
        shayaris.add(new String[]{"🏖️ Summer Holidays", "समर होलीडे में मौज करो,\nसूरज की किरणों में हर दिन चमको।"});
        shayaris.add(new String[]{"🍉 Summer Refresh", "तरबूज और नींबू पानी, ठंडी हवा,\nगर्मी में भी खुशियों का मज़ा पाओ।"});

// 63. Winter ❄️
        shayaris.add(new String[]{"⛄ Winter Magic", "ठंडी हवाएँ और गर्म चाय,\nसर्दियों में मस्ती और प्यार साथ लाएं।"});
        shayaris.add(new String[]{"❄️ Winter Fun", "सर्दियों की रातें, गर्म कंबल,\nहर पल दिल को भाए।"});
        shayaris.add(new String[]{"🌟 Winter Celebration", "सर्दियों का जादू हर दिल में बसाए,\nगर्माहट और मस्ती से जीवन भर जाए।"});

// 64. General Celebration 🎊
        shayaris.add(new String[]{"🎉 Festival Joy", "हर दिन जश्न का मौका लाए,\nखुशियों और प्यार से भरा हो हर पल।"});
        shayaris.add(new String[]{"🌟 Special Occasion", "हर अवसर हो यादगार और प्यारा,\nआपके जीवन में हमेशा खुशियाँ रहें।"});
        shayaris.add(new String[]{"🎇 Celebration Vibes", "हर त्यौहार हो रंगीन, हर दिल में उमंग,\nजीवन का हर दिन हो उत्सव की तरह।"});
// 65. Lohri Celebration 🔥
        shayaris.add(new String[]{"🔥 Lohri की खुशियाँ", "गेंदों की टोलियां, आग की गर्मी,\nलोहड़ी में खुशियों की हो भरमार।"});
        shayaris.add(new String[]{"🎶 Lohri Dance", "भांगड़ा और गिद्दा का धमाल,\nहर दिल में हो उमंग और प्यार।"});

// 66. Makar Sankranti 🎈
        shayaris.add(new String[]{"🪁 Makar Sankranti", "पतंगों की उड़ान और मिष्ठान का स्वाद,\nत्योहार में हो खुशियों की बौछार।"});
        shayaris.add(new String[]{"🌞 Sankranti Joy", "सूरज की किरणें लाए सुख और प्यार,\nमकर संक्रांति पर हर दिल खुशहाल।"});

// 67. Pongal Celebration 🌾
        shayaris.add(new String[]{"🌾 Pongal की मिठास", "खेतों की हरियाली और मीठा पोंगल,\nत्योहार में हो उमंग और खुशियाँ।"});
        shayaris.add(new String[]{"🎉 Pongal Wishes", "सपनों की फसल लाए सफलता,\nपोंगल पर हर घर में खुशियों की बहार।"});

// 68. Ganesh Chaturthi 🐘
        shayaris.add(new String[]{"🐘 Ganesh Chaturthi", "गणपति बप्पा मोरया, खुशियों की बहार लाओ,\nहर घर में सफलता और सुख बढ़ाओ।"});
        shayaris.add(new String[]{"🎶 Ganpati Celebration", "भजन और आरती की मधुर धुन,\nगणेश उत्सव में हर दिल में उमंग।"});

// 69. Navratri Celebration 💃
        shayaris.add(new String[]{"💃 Navratri Joy", "गरबा और डांडिया का धमाल,\nहर रात हो खुशियों से भरा।"});
        shayaris.add(new String[]{"🌟 Navratri Wishes", "देवी माँ की कृपा बनी रहे,\nहर दिल में प्यार और शक्ति भर जाए।"});

// 70. Karwa Chauth 🌙
        shayaris.add(new String[]{"💖 Karwa Chauth", "सास-सुहाग की मिठास,\nकरवा चौथ का व्रत निभाए खुशियाँ।"});
        shayaris.add(new String[]{"🌹 Karwa Chauth Wishes", "ससुराल और घर में खुशियाँ छा जाएँ,\nहर पति-पत्नी का प्यार बढ़ जाए।"});

// 71. Bhai Dooj 🤝
        shayaris.add(new String[]{"💖 Bhai Dooj", "भाई-बहन का प्यार और स्नेह,\nभाई दूज का त्योहार खुशियाँ लाए।"});
        shayaris.add(new String[]{"🎁 Bhai Dooj Wishes", "स्नेह और मिठास का त्योहार,\nहर घर में भाई-बहन की खुशियाँ रहें।"});

// 72. Christmas Extra 🎄
        shayaris.add(new String[]{"🎄 Christmas Celebration", "सांता के उपहार और घर की रौशनी,\nक्रिसमस की खुशी से हर दिल झूमे।"});
        shayaris.add(new String[]{"✨ Christmas Wishes", "सर्दियों की रातें खुशियों भरी,\nहर पल प्यार और उमंग से भरा।"});

// 73. Valentine’s Day 💌
        shayaris.add(new String[]{"💖 Valentine’s Day", "प्यार की मिठास, फूलों की खुशबू,\nहर दिल में हो उमंग और रोमांस।"});
        shayaris.add(new String[]{"🌹 Valentine Wishes", "दिल से दिल तक पहुँचाएँ प्यार,\nवैलेंटाइन पर हर पल खुशियाँ मनाएँ।"});

// 74. Halloween 🎃
        shayaris.add(new String[]{"🎃 Halloween Fun", "भूत-प्रेत और डरावनी रात,\nहेलोवीन की मस्ती हर घर में खास।"});
        shayaris.add(new String[]{"👻 Halloween Celebration", "कैंडी, डर और मस्ती का त्योहार,\nहेलोवीन पर हो हर पल यादगार।"});

// 75. Earth Day 🌍
        shayaris.add(new String[]{"🌍 Earth Day", "धरती माँ की रक्षा करें,\nप्रकृति की सुंदरता में हर दिन खुशियाँ।"});
        shayaris.add(new String[]{"🍃 Earth Day Wishes", "पेड़-पौधों को बचाएँ, पानी बचाएँ,\nहर दिन प्रकृति का उत्सव मनाएँ।"});

// 76. Teacher’s Day 🍎
        shayaris.add(new String[]{"🍎 Teacher’s Day", "शिक्षक हमारे ज्ञान के दीपक,\nउनकी मेहनत और प्यार को सलाम।"});
        shayaris.add(new String[]{"🌟 Teacher Appreciation", "गुरु के सिखाये पाठ, जीवन में रोशनी लाएँ,\nशिक्षक दिवस पर दिल से धन्यवाद।"});

// 77. Mother’s Day 🌸
        shayaris.add(new String[]{"🌸 Mother’s Day", "माँ का प्यार अनमोल है,\nमाँ को प्यार और सम्मान दें।"});
        shayaris.add(new String[]{"💖 Mother Appreciation", "माँ की ममता और स्नेह,\nहर दिल में हो उसकी मिठास।"});

// 78. Father’s Day 👔
        shayaris.add(new String[]{"👔 Father’s Day", "पिता का प्यार और मार्गदर्शन,\nहर जीवन में सफलता और खुशी लाए।"});
        shayaris.add(new String[]{"🌟 Father Appreciation", "पिता की मेहनत और सहयोग,\nहर दिल में उसका आदर हमेशा रहे।"});

// 79. Friendship Day 🤗
        shayaris.add(new String[]{"🤗 Friendship Day", "दोस्ती का बंधन सबसे प्यारा,\nहर दोस्ती जीवन में खुशियाँ लाए।"});
        shayaris.add(new String[]{"💖 Friend Wishes", "दोस्तों के संग हँसी और मस्ती,\nदोस्ती के दिन पर हर पल खुशहाल।"});

// 80. Guru Purnima 🌕
        shayaris.add(new String[]{"🌕 Guru Purnima", "गुरु का सम्मान और आशीर्वाद,\nजीवन में ज्ञान और उजाला लाए।"});
        shayaris.add(new String[]{"💖 Guru Purnima Wishes", "गुरु के आशीर्वाद से जीवन हो सफल,\nहर दिन हो ज्ञान और खुशियों भरा।"});
// 81. Baisakhi 🌾
        shayaris.add(new String[]{"🌾 Baisakhi Wishes", "खेतों में हरियाली, खुशियों की फसल,\nबैसाखी में सबका जीवन खुशहाल।"});
        shayaris.add(new String[]{"🎉 Baisakhi Celebration", "नाच-गाना और मस्ती का त्यौहार,\nहर दिल में हो उमंग और प्यार।"});

// 82. Mahashivratri 🕉️
        shayaris.add(new String[]{"🕉️ Mahashivratri", "भोलेनाथ की भक्ति और आशीर्वाद,\nहर मन में हो शांति और सुख की बहार।"});
        shayaris.add(new String[]{"🌟 Shivratri Wishes", "रुद्राभिषेक और भजन-कीर्तन,\nमहाशिवरात्रि पर हर दिल खुशहाल।"});

// 83. Janmashtami 🥳
        shayaris.add(new String[]{"🥳 Janmashtami Fun", "माखन चोर कृष्ण की लीलाएँ,\nहर घर में खुशियों की बहार।"});
        shayaris.add(new String[]{"🌸 Krishna Janmashtami", "रासलीला और भजन की मधुर धुन,\nजनमाष्टमी पर सबका मन हर्षाए।"});

// 84. Ganesh Chaturthi 🎉
        shayaris.add(new String[]{"🐘 Ganpati Bappa", "मोदक और भजन की मिठास,\nगणेश उत्सव हर दिल में उमंग लाए।"});
        shayaris.add(new String[]{"🎶 Ganesh Celebration", "भक्तों की खुशियाँ, हर घर में रौनक,\nगणपति बप्पा मोरया का नारा गूँजें।"});

// 85. Onam 🌾
        shayaris.add(new String[]{"🌾 Onam Wishes", "पोंगल और फूलों की खुशबू,\nओणम पर हर घर में हो उमंग।"});
        shayaris.add(new String[]{"🎉 Onam Celebration", "संपन्नता और खुशी का त्यौहार,\nहर दिल में हो प्यार और मिठास।"});

// 86. Pongal 🌞
        shayaris.add(new String[]{"🌞 Pongal Joy", "खेतों की हरियाली, मीठा पोंगल,\nत्योहार में खुशियों की भरमार।"});
        shayaris.add(new String[]{"🎉 Pongal Wishes", "सपनों की फसल लाए सफलता,\nपोंगल पर हर घर में खुशियाँ।"});

// 87. Chhath Puja 🌅
        shayaris.add(new String[]{"🌅 Chhath Puja", "सूर्य देव की आराधना,\nचठ पूजा में हर दिल को शांति और शक्ति।"});
        shayaris.add(new String[]{"🌟 Chhath Wishes", "सपनों की रोशनी, परिवार की खुशियाँ,\nहर दिन हो उज्ज्वल और मंगलमय।"});

// 88. Karva Chauth 🌙
        shayaris.add(new String[]{"💖 Karva Chauth", "सास-सुहाग की मिठास,\nकरवा चौथ का व्रत निभाए खुशियाँ।"});
        shayaris.add(new String[]{"🌹 Karva Chauth Wishes", "ससुराल और घर में खुशियाँ छा जाएँ,\nहर पति-पत्नी का प्यार बढ़ जाए।"});

// 89. Bhai Dooj 🤝
        shayaris.add(new String[]{"💖 Bhai Dooj", "भाई-बहन का प्यार और स्नेह,\nभाई दूज का त्योहार खुशियाँ लाए।"});
        shayaris.add(new String[]{"🎁 Bhai Dooj Wishes", "स्नेह और मिठास का त्योहार,\nहर घर में भाई-बहन की खुशियाँ रहें।"});

// 90. National Holidays 🌟
        shayaris.add(new String[]{"🇮🇳 National Holiday", "देशभक्ति और गर्व से भरा दिन,\nहर भारतीय दिल में उमंग और प्यार।"});
        shayaris.add(new String[]{"🎆 Holiday Celebration", "त्योहार और छुट्टी का मज़ा,\nहर पल खुशियों और मस्ती से भरा।"});

// 91. Earth Day 🌍
        shayaris.add(new String[]{"🌍 Earth Day", "धरती माँ की रक्षा करें,\nप्रकृति की सुंदरता में हर दिन खुशियाँ।"});
        shayaris.add(new String[]{"🍃 Earth Day Wishes", "पेड़-पौधों को बचाएँ, पानी बचाएँ,\nहर दिन प्रकृति का उत्सव मनाएँ।"});

// 92. World Environment Day 🌱
        shayaris.add(new String[]{"🌱 Environment Day", "हरियाली और स्वच्छता का त्यौहार,\nपर्यावरण को बचाएँ, खुशियाँ पाएं।"});
        shayaris.add(new String[]{"🌿 Environment Wishes", "प्रकृति का सम्मान करें,\nहर दिन हरा-भरा और सुखद बनाएं।"});

// 93. National Science Day 🔬
        shayaris.add(new String[]{"🔬 Science Day", "ज्ञान और विज्ञान की महिमा,\nहर दिल में हो उत्सुकता और रोशनी।"});
        shayaris.add(new String[]{"🌟 Science Day Wishes", "नई खोजें, नई सोच,\nजीवन में विज्ञान से भरपूर उम्मीद।"});

// 94. International Yoga Day 🧘
        shayaris.add(new String[]{"🧘 Yoga Day", "योग से स्वास्थ्य और सुख,\nहर दिन हो तन-मन और आत्मा खुशहाल।"});
        shayaris.add(new String[]{"🌟 Yoga Wishes", "शांति और संतुलन का दिन,\nयोग से जीवन में ऊर्जा और उमंग।"});

// 95. Children’s Day 👶
        shayaris.add(new String[]{"👶 Children’s Day", "बचपन की मासूमियत और खुशियाँ,\nहर बच्चा मुस्कुराए और खुशहाल रहे।"});
        shayaris.add(new String[]{"🌟 Children Wishes", "खेल-खेल में सीखें, हँसी में बढ़ें,\nबचपन का हर दिन यादगार बने।"});

// 96. Teacher’s Day 🍎
        shayaris.add(new String[]{"🍎 Teacher’s Day", "गुरु का आशीर्वाद और ज्ञान,\nहर जीवन में सफलता और प्रकाश लाए।"});
        shayaris.add(new String[]{"🌟 Teacher Appreciation", "शिक्षक दिवस पर सम्मान और प्यार,\nज्ञान का दीपक हमेशा जलता रहे।"});

// 97. Mother’s Day 🌸
        shayaris.add(new String[]{"🌸 Mother’s Day", "माँ का प्यार अनमोल,\nहर दिल में उसका आशीर्वाद हमेशा रहे।"});
        shayaris.add(new String[]{"💖 Mother Appreciation", "माँ की ममता और स्नेह,\nजीवन में खुशियाँ और सुखद पल लाए।"});

// 98. Father’s Day 👔
        shayaris.add(new String[]{"👔 Father’s Day", "पिता का मार्गदर्शन और प्यार,\nहर जीवन में सफलता और उमंग।"});
        shayaris.add(new String[]{"🌟 Father Appreciation", "पिता का योगदान और मेहनत,\nहर दिल में उसका सम्मान हमेशा रहे।"});

// 99. Friendship Day 🤗
        shayaris.add(new String[]{"🤗 Friendship Day", "दोस्ती का बंधन सबसे प्यारा,\nहर दोस्ती जीवन में खुशियाँ लाए।"});
        shayaris.add(new String[]{"💖 Friend Wishes", "दोस्तों संग हँसी और मस्ती,\nदोस्ती के दिन पर हर पल खुशहाल।"});

// 100. Guru Purnima 🌕
        shayaris.add(new String[]{"🌕 Guru Purnima", "गुरु का सम्मान और आशीर्वाद,\nजीवन में ज्ञान और उजाला लाए।"});
        shayaris.add(new String[]{"💖 Guru Purnima Wishes", "गुरु के आशीर्वाद से जीवन हो सफल,\nहर दिन हो ज्ञान और खुशियों भरा।"});
// 101. Trading / Money / Business 💹
        shayaris.add(new String[]{"💰 Trading Motivation", "जो रिस्क लेता है वही जीतता है,\nबाजार की चाल समझो, सफलता खुद आएगी।"});
        shayaris.add(new String[]{"📈 Stock Market Wisdom", "धैर्य और समझ से करो निवेश,\nहर छोटा कदम बड़ा मुनाफ़ा दे सकता है।"});
        shayaris.add(new String[]{"💹 Business Hustle", "मेहनत और योजना से करो व्यापार,\nहर चुनौती को मौका बनाओ, और बढ़ो आगे।"});

// 102. Programming / Coding 💻
        shayaris.add(new String[]{"💻 Coding Life", "कोडिंग वो भाषा है जो दुनिया बदल सकती है,\nहर bug सीखने का मौका है।"});
        shayaris.add(new String[]{"👨‍💻 Programmer Motivation", "रातें जागो, कोड लिखो,\nएक दिन ये मेहनत तुम्हारे सपनों को सच कर देगी।"});
        shayaris.add(new String[]{"🖥️ Tech Wisdom", "कोड में सब कुछ लॉजिकल होता है,\nजैसे जीवन में हर समस्या का समाधान।"});

// 103. Bihar Police / Law Enforcement 🚓
        shayaris.add(new String[]{"🚓 Bihar Police Pride", "देश की सुरक्षा हमारी शान है,\nकानून और न्याय का पालन हमारा धर्म।"});
        shayaris.add(new String[]{"💪 Police Motivation", "धैर्य और साहस से निभाते कर्तव्य,\nहर नागरिक का भरोसा बनाना हमारी जिम्मेदारी।"});
        shayaris.add(new String[]{"🌟 Law Enforcement Shayari", "सुरक्षा और सेवा हमारी पहचान है,\nहर चुनौती में हम अडिग रहते हैं।"});

// 104. Army / Soldier / Patriotism 🇮🇳
        shayaris.add(new String[]{"🇮🇳 Army Pride", "देश की रक्षा में हम हमेशा तैयार,\nवीरता और सम्मान हमारी पहचान।"});
        shayaris.add(new String[]{"💪 Soldier’s Spirit", "सैनिक का दिल देश के लिए धड़कता है,\nहर मुश्किल में देश की शान बढ़ाते हैं।"});
        shayaris.add(new String[]{"🌟 Patriotism Shayari", "वीरता और बलिदान से भरा जीवन,\nदेशभक्ति से हर दिल रोशन होता है।"});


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
            startActivity(new Intent(activity_other.this, Home_Activity.class));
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
        startActivity(new Intent(activity_other.this, Home_Activity.class));
        finish();
    }
}
