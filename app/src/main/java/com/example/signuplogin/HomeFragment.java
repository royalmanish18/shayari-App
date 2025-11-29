package com.example.signuplogin;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HomeFragment extends Fragment {

    private LinearLayout shayariContainer;
    private final Set<Integer> shownShayariIndexes = new HashSet<>(); // ✅ कौन सी shayari दिख चुकी है

    private static class ShayariItem {
        String title, text;
        ShayariItem(String title, String text) {
            this.title = title;
            this.text = text;
        }
    }

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);
        shayariContainer = view.findViewById(R.id.shayariContainer);

        View btnRomantic = view.findViewById(R.id.btnRomantic);
        View btnFunny = view.findViewById(R.id.btnFunny);
        View btnSad = view.findViewById(R.id.btnSad);
        View btnFriend = view.findViewById(R.id.btnFriend);
        View btnAttitude = view.findViewById(R.id.btnAttitude);
        View btnLove = view.findViewById(R.id.btnLove);
        View btnMotivation = view.findViewById(R.id.btnMotivation);
        View btnOther = view.findViewById(R.id.btnOther);

        ScrollView scrollView = view.findViewById(R.id.scrollView);
        ImageButton btnScrollTop = view.findViewById(R.id.btnScrollTop);

        btnScrollTop.setVisibility(View.GONE);
        scrollView.getViewTreeObserver().addOnScrollChangedListener(() -> {
            if (scrollView.getScrollY() > 300) {
                btnScrollTop.setVisibility(View.VISIBLE);
            } else {
                btnScrollTop.setVisibility(View.GONE);
            }
        });

        btnScrollTop.setOnClickListener(v -> scrollView.smoothScrollTo(0, 0));

        // 🔹 Shayari list
        List<ShayariItem> shayariList = new ArrayList<>();
        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरी मुस्कान मेरी पहचान बन गई 😍\n" +
                        "तेरी धड़कन मेरी जान बन गई 💓\n" +
                        "कभी सोचा न था इस कदर चाहेंगे तुझे 💫\n" +
                        "पर तू मेरी ज़िंदगी की जान बन गई 💖"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरी मुस्कान में बसता है मेरा जहाँ \uD83D\uDE0D\n" +
                        "तेरी बातों में खो जाता है मेरा दिल यहाँ \uD83D\uDCAB\n" +
                        "हर ख्वाब में तेरा ही चेहरा नजर आता है \uD83C\uDF19\n" +
                        "तेरे बिना अब तो जीना मुश्किल लगता है ❤️"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरे बिना दिल को चैन नहीं आता \uD83D\uDC9E\n" +
                        "हर पल बस तेरा ख्याल सताता \uD83D\uDCAD\n" +
                        "इश्क़ वो दरिया है जिसमें डूबना भी सुकून है \uD83C\uDF0A\n" +
                        "तेरे नाम से अब हर साँस जुड़ा नज़र आता \uD83D\uDC96"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरी आँखों में जो नशा है वो शराब से नहीं \uD83C\uDF77\n" +
                        "तेरे लफ़्ज़ों में जो मिठास है वो जवाब से नहीं \uD83D\uDCAC\n" +
                        "तू पास हो तो दुनिया हसीन लगती है \uD83C\uDF38\n" +
                        "तेरे बिना ज़िंदगी में कोई किताब सी नहीं \uD83D\uDCD6"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरी हँसी मेरे ग़म को मिटा देती है \uD83D\uDE0A\n" +
                        "तेरी आवाज़ मेरे दिल को सजा देती है \uD83D\uDC93\n" +
                        "हर दिन तुझे देखने को दिल तड़पता है \uD83D\uDCAB\n" +
                        "तू मिल जाए तो किस्मत भी झुका देती है \uD83C\uDF39"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरी यादों से दिल महक जाता है \uD83C\uDF37\n" +
                        "हर दर्द भी अब मीठा लग जाता है \uD83D\uDC96\n" +
                        "तू दूर होके भी पास लगती है \uD83C\uDF19\n" +
                        "तेरी हर बात पे दिल फिसल जाता है \uD83D\uDE0D"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "जब तू हँसती है तो फूल खिल जाते हैं \uD83C\uDF38\n" +
                        "तेरे बोलने से मौसम बदल जाते हैं \uD83C\uDF26️\n" +
                        "तेरी मुस्कान में कुछ ऐसा जादू है \uD83D\uDC9E\n" +
                        "कि ग़म भी मुस्कुराने लग जाते हैं \uD83D\uDCAB"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरी यादों की खुशबू अब भी बाकी है \uD83C\uDF39\n" +
                        "तेरी बातों की मिठास अब भी बाकी है \uD83D\uDCAC\n" +
                        "कभी सोचा न था इतना चाहेंगे तुझे ❤️\n" +
                        "पर अब तेरे बिना ज़िंदगी अधूरी बाकी है \uD83D\uDC94"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरे होंठों की मुस्कान में जादू बसता है \uD83D\uDCAB\n" +
                        "तेरी आँखों में एक समंदर मचलता है \uD83C\uDF0A\n" +
                        "तेरे प्यार का असर कुछ ऐसा हुआ है ❤️\n" +
                        "कि अब हर धड़कन में तेरा नाम धड़कता है \uD83D\uDC93"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरा नाम लूँ तो लबों पे हँसी आ जाती है \uD83D\uDE0A\n" +
                        "तेरे ख्यालों से हर थकान मिट जाती है \uD83C\uDF08\n" +
                        "तू जो पास हो तो सब कुछ हसीन लगता है \uD83D\uDC9E\n" +
                        "तेरे बिना तो दुनिया वीरान लगती है \uD83D\uDCAD"));

        shayariList.add(new ShayariItem("💞 ❤️ प्यार भरी शायरी ❤️",
                "तेरे प्यार ने हमें पहचान दी है \uD83D\uDC96\n" +
                        "तेरे बिना ये ज़िंदगी सुनसान सी है \uD83C\uDF19\n" +
                        "हर धड़कन में तू ही बसी है अब ❤️\n" +
                        "तेरे बिना सब अधूरा सा एहसास है \uD83D\uDCAB"));
        // sad shayri

        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "कभी जो साथ थे, अब खामोशियां रह गईं 😔\n" +
                        "वो बातें, वो मुलाक़ातें — बस यादें रह गईं 💭\n" +
                        "ज़िंदगी में कुछ लोग ऐसे भी मिलते हैं 🌸\n" +
                        "जो दिल तोड़कर भी दिल में बस जाते हैं 💔"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "किसी ने पूछा दर्द की कीमत क्या है \uD83D\uDE14\n" +
                        "कहा – जब अपना बदल जाए तो पता चलता है \uD83D\uDCAD\n" +
                        "टूटे हुए दिल की खामोशी भी बोलती है \uD83C\uDF19\n" +
                        "हर ग़म के पीछे एक कहानी होती है \uD83D\uDC94"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "तन्हाई में भी तेरी याद आती है \uD83C\uDF27️\n" +
                        "हर खुशी अब अधूरी लगती है \uD83D\uDC94\n" +
                        "मोहब्बत अगर सच्ची हो तो दर्द भी प्यारा लगता है ❤️\u200D\uD83D\uDD25\n" +
                        "क्योंकि वही बताता है कि दिल अब भी ज़िंदा है \uD83D\uDC93"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "जो मुस्कुराता है, ज़रूरी नहीं खुश भी हो \uD83D\uDE1E\n" +
                        "कभी आँसू छुपाने पड़ते हैं \uD83D\uDCA7\n" +
                        "दिल की तन्हाई कभी कम नहीं होती \uD83C\uDF19\n" +
                        "हर ख्वाहिश अधूरी रह जाती है \uD83D\uDC94"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "हर किसी को वक्त का सहारा नहीं मिलता ⏳\n" +
                        "कभी-कभी अपनों से भी दूर होना पड़ता है \uD83D\uDCAD\n" +
                        "ज़िंदगी में ग़म भी गहराई लाते हैं \uD83C\uDF0A\n" +
                        "और वही सिखाते हैं कि सब्र जरूरी है \uD83D\uDCAB"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "टूटे हुए दिल भी कभी मुस्कुराते हैं \uD83D\uDE22\n" +
                        "कभी ग़म के बाद सुकून मिलता है \uD83C\uDF05\n" +
                        "हर दर्द एक नई सीख देता है \uD83D\uDC96\n" +
                        "जो समझ सके वही इसे दिल से महसूस करता है \uD83D\uDC93"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "अब तो खामोशियाँ भी कुछ कहने लगी हैं \uD83C\uDF19\n" +
                        "कहीं भीड़ में भी तन्हाई सताने लगी है \uD83D\uDC94\n" +
                        "कुछ यादें हमेशा दिल के करीब रहती हैं \uD83D\uDCAD\n" +
                        "जो कभी जाने नहीं देती \uD83C\uDF38"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "तेरा नाम दिल से मिटाना आसान नहीं \uD83D\uDC94\n" +
                        "तेरे बिना हर पल वीरान सा लगता है \uD83C\uDF27️\n" +
                        "इश्क़ वो जहर है जो मीठा भी लगता है \uD83D\uDCAB\n" +
                        "और हर दर्द याद दिलाता है कि तुम यहाँ थे ❤️"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "कभी जो अपना था, अब अजनबी लगता है \uD83D\uDC94\n" +
                        "हर बात अब दर्द देती है \uD83D\uDCAD\n" +
                        "यादों की खुशबू अब भी बाकी है \uD83C\uDF39\n" +
                        "तू चला गया पर असर अभी भी बाकी है \uD83D\uDC93"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "दिल में जो जख्म हैं, वो कोई समझ न पाए \uD83C\uDF27️\n" +
                        "कभी खुद से ही बातें करनी पड़ें \uD83D\uDE1E\n" +
                        "दूरियों ने दर्द की गहराई बढ़ा दी \uD83D\uDC94\n" +
                        "और तन्हाई अब साथी बन गई \uD83C\uDF19"));
        shayariList.add(new ShayariItem("💔 दर्द 💔",
                "ग़म के बाद ही खुशी की अहमियत पता चलती है \uD83D\uDCAB\n" +
                        "जो दर्द सह सके वही सच्चा इन्सान है \uD83D\uDCAA\n" +
                        "हर रात के बाद नया सवेरा आता है \uD83C\uDF1E\n" +
                        "और हर अंधेरा किसी नए सिखावन की तैयारी करता है \uD83D\uDC96"));

        // single life
        shayariList.add(new ShayariItem("\uD83C\uDF19 अकेलापन शायरी",
                "भीड़ में भी तन्हा हूँ मैं \uD83D\uDE14\n" +
                        "हर चेहरा अब अजनबी सा लगता है \uD83D\uDCAD\n" +
                        "कभी जो पास था, अब दूरियों में खो गया \uD83D\uDC94\n" +
                        "बस उसकी यादों का साया रह गया \uD83C\uDF19"));
        shayariList.add(new ShayariItem("\uD83C\uDF19 अकेलापन शायरी",
                "अकेलेपन में भी उम्मीद की किरण है \uD83C\uDF05\n" +
                        "हर अंधेरा रोशनी की राह दिखाता है \uD83D\uDCAB\n" +
                        "कभी ग़म, कभी खुशी साथ रहती है \uD83D\uDC96\n" +
                        "और तन्हाई भी एक साथी बन जाती है \uD83D\uDC93"));
        shayariList.add(new ShayariItem("\uD83C\uDF19 अकेलापन शायरी",
                "खामोश लम्हों में तेरा नाम आता है \uD83C\uDF19\n" +
                        "दिल के जख्म अब भी ताज़ा रहते हैं \uD83D\uDC94\n" +
                        "कभी तेरा ख्याल मुस्कुराने पर मजबूर करता है \uD83D\uDE0A\n" +
                        "तो कभी आँसू छुपाने को मजबूर करता है \uD83D\uDE22"));
        shayariList.add(new ShayariItem("\uD83C\uDF19 अकेलापन शायरी",
                "अकेलापन सिखाता है बहुत कुछ \uD83D\uDCAB\n" +
                        "कभी खुद से बातें करनी पड़ती हैं \uD83D\uDCAD\n" +
                        "कभी यादें ही साथी बन जाती हैं \uD83C\uDF38\n" +
                        "और दिल को संभालना पड़ता है \uD83D\uDC96"));

        // motivation shayari
        shayariList.add(new ShayariItem("💪 🔥 मोटिवेशनल शायरी 🔥",
                "हार कर भी जीतने का मज़ा ही कुछ और है 💥\n" +
                        "ज़िंदगी में गिरकर संभलना ज़रूरी है 💫\n" +
                        "जो थक गए, वो रुक गए रास्ते में 🚶‍♂️\n" +
                        "जो चलते रहे, वही मंज़िल तक पहुँचे 🌄"));
        shayariList.add(new ShayariItem("💪 🔥 मोटिवेशनल शायरी 🔥",
                "हार मत मान, कोशिश करते रहो \uD83D\uDCAA\n" +
                        "हर गिरावट तुम्हें मजबूत बनाती है \uD83C\uDF04\n" +
                        "जो रुका नहीं वही जीत पाया \uD83C\uDFC6\n" +
                        "और जो थमा वही पीछे रह गया \uD83D\uDCA5"));
        shayariList.add(new ShayariItem("💪 🔥 मोटिवेशनल शायरी 🔥",
                "मंज़िल उन्हीं को मिलती है जिनके इरादे मजबूत हैं \uD83D\uDCAB\n" +
                        "रास्ते खुद झुक जाते हैं \uD83D\uDEE4️\n" +
                        "जो चलते हैं वही इतिहास बनाते हैं \uD83D\uDD25\n" +
                        "और जो रुक गए वही पीछे रह जाते हैं ⏳"));
        shayariList.add(new ShayariItem("💪 🔥 मोटिवेशनल शायरी 🔥",
                "गिरना भी ज़रूरी है उठने के लिए \uD83D\uDCAA\n" +
                        "हर कठिनाई सिखाती है नया सबक \uD83C\uDF05\n" +
                        "जो मेहनत करता है \uD83C\uDF1F\n" +
                        "वही जीत का स्वाद चखता है \uD83C\uDFC6"));
        shayariList.add(new ShayariItem("💪 🔥 मोटिवेशनल शायरी 🔥",
                "वक्त को मौका मत दो ⏳\n" +
                        "खुद को काबिल बनाओ \uD83D\uDCAB\n" +
                        "जो खुद पर भरोसा रखे \uD83D\uDCAA\n" +
                        "वही हर तूफ़ान में टिकता है \uD83C\uDF0A"));
        shayariList.add(new ShayariItem("💪 🔥 मोटिवेशनल शायरी 🔥",
                "मुश्किलें आती हैं \uD83D\uDCA5\n" +
                        "पर डरना नहीं चाहिए \uD83C\uDF04\n" +
                        "हर बाधा सीख देती है \uD83D\uDCAB\n" +
                        "और मजबूत बनाती है \uD83D\uDCAA"));
        shayariList.add(new ShayariItem("💪 🔥 मोटिवेशनल शायरी 🔥",
                "सफलता उन्हीं को मिलती है \uD83C\uDFC6\n" +
                        "जो कभी हार नहीं मानते \uD83D\uDCAB\n" +
                        "कदम बढ़ाते रहते हैं \uD83D\uDD25\n" +
                        "और अपने सपनों को सच करते हैं \uD83C\uDF08"));

        // attitude shayari
        shayariList.add(new ShayariItem("😎 Attitude Shayari 😎",
                "ना ताज चाहिए ना तख्त चाहिए 👑\n" +
                        "बस इज़्जत और नाम काफी है मेरे लिए 💯\n" +
                        "औकात देखनी है तो वक़्त आने दो ⏳\n" +
                        "शेर हमेशा अकेला घूमता है 🦁"));
        shayariList.add(new ShayariItem("😎 Attitude Shayari 😎",
                "दुनिया कहे जो भी, हमें क्या फ़र्क़ पड़ता है \uD83D\uDE0E\n" +
                        "हम वो हैं जो अपनी राह खुद चुनते हैं \uD83D\uDCAA\n" +
                        "जो समझे वही समझे, बाकी तो फ़िल्मी हैं \uD83C\uDFAC\n" +
                        "हमारी अदाओं का जवाब कोई नहीं देता \uD83D\uDCAB"));
        shayariList.add(new ShayariItem("😎 Attitude Shayari 😎",
                "हम वो शख़्स हैं, जो मुस्कुरा कर जीत जाते हैं \uD83D\uDE0A\n" +
                        "लोगों की बातें बस हवा में उड़ा देते हैं \uD83C\uDF2C️\n" +
                        "हमारे attitude की बातें अलग ही level की हैं \uD83D\uDCA5\n" +
                        "और दुनिया हमारी स्टाइल देख कर चौंक जाती है \uD83D\uDE0F"));
        // funny shayari
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "हम भी शरीफ थे कभी 🤓\n" +
                        "लोगों ने बिगाड़ दिया हमें 😜\n" +
                        "अब हर जवाब में मस्ती मिलती है 😆"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "पढ़ाई में तो हम fail हुए \uD83D\uDE05\n" +
                        "पर memes बनाना हमने master कर लिया \uD83E\uDD23\n" +
                        "ज़िंदगी में stress कम और हँसी ज्यादा है \uD83D\uDE04\n" +
                        "यारों के jokes पर हम हमेशा crack हो जाते हैं \uD83D\uDE02"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "भाई लोग कहते हैं – time waste मत करो ⏳\n" +
                        "हम कहते हैं – हँसी waste मत करो \uD83D\uDE0F\n" +
                        "क्योंकि life में fun होना भी जरूरी है \uD83E\uDD23\n" +
                        "और हम full on fun enjoy करते हैं \uD83D\uDE0E"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "हम dieting पर हैं, बस attitude में \uD83D\uDE0F\n" +
                        "और Burger देख कर आँखें चमक जाती हैं \uD83C\uDF54\n" +
                        "हमारे rules सिर्फ मिठाई के लिए break होते हैं \uD83C\uDF70\n" +
                        "बाकी सब बातों में हम super strict हैं \uD83D\uDCAA"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "कॉफी पीते ही लगता है – दुनिया हमारी है ☕\n" +
                        "पर WiFi बंद हुआ तो दर्द हमारी है \uD83D\uDE05\n" +
                        "हम technology के slave हैं \uD83D\uDE0E\n" +
                        "पर attitude भी हमारा मज़ेदार है \uD83D\uDE0F"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "हम gym जाते हैं, selfies के लिए \uD83D\uDCF8\n" +
                        "weights उठाते हैं, likes के लिए \uD83D\uDCAA\n" +
                        "पर calories भूल जाते हैं \uD83E\uDD23\n" +
                        "और cake देखते ही weak हो जाते हैं \uD83C\uDF82"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "हम lazy हैं, पर stylish भी हैं \uD83D\uDE0F\n" +
                        "सोफे पर लेटे रहते हैं, dreams बड़े हैं \uD83D\uDCAB\n" +
                        "लोग कहते हैं – क्या कर रहे हो? \uD83E\uDD37\u200D♂️\n" +
                        "हम कहते हैं – relax, attitude on है \uD83D\uDE0E"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "हमारा boss कहे – काम करो \uD83D\uDE05\n" +
                        "हमारा जवाब – memes करो \uD83D\uDE02\n" +
                        "ज़िंदगी में fun भी जरूरी है \uD83D\uDE04\n" +
                        "और हम इसे ignore नहीं कर सकते \uD83D\uDE0F"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "हम fast food के fan हैं \uD83C\uDF55\n" +
                        "healthy होने का सोचते हैं कभी कभी \uD83D\uDE0F\n" +
                        "पर fries और burger देख कर \uD83E\uDD24\n" +
                        "हमारे rules भी टूट जाते हैं \uD83D\uDE02"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "हम procrastinate नहीं करते, बस future plan करते हैं \uD83D\uDE0E\n" +
                        "लेकिन अभी भी सोफे पर हैं \uD83D\uDE05\n" +
                        "क्योंकि life में fun priority है \uD83D\uDE04\n" +
                        "और हँसी हमारी strength है \uD83E\uDD23"));
        shayariList.add(new ShayariItem("😂 Funny Shayari 😂",
                "हम punctual नहीं, पर funny हैं \uD83D\uDE0F\n" +
                        "समय पे नहीं आते, jokes पे हँसते हैं \uD83D\uDE02\n" +
                        "दुनिया कहे stress mat lo \uD83D\uDE0E\n" +
                        "हम कहते हैं chill करो, attitude strong है \uD83D\uDCAA"));

        // family shayri
        shayariList.add(new ShayariItem("\uD83D\uDC98 रिश्तों पर शायरी",
                "रिश्ते वो नहीं जो हर दिन दिखें \uD83D\uDCDE\n" +
                        "रिश्ते वो हैं जो दिल से जुड़ें ❤️\n" +
                        "सच्चे रिश्ते वक्त से नहीं, एहसास से बनते हैं \uD83D\uDCAB\n" +
                        "और वही हमेशा साथ रहते हैं \uD83D\uDC96"));
        shayariList.add(new ShayariItem("\uD83D\uDC98 रिश्तों पर शायरी",
                "कभी किसी रिश्ते को वक्त के हवाले मत करो ⏳\n" +
                        "सच्चा प्यार और दोस्ती हमेशा दिल में रहते हैं \uD83D\uDC9E\n" +
                        "जो दिल से जुड़े हैं वो कभी दूर नहीं होते \uD83C\uDF19\n" +
                        "और यादें हमेशा साथ रहती हैं \uD83C\uDF38"));

        // happy shayri
        shayariList.add(new ShayariItem("😂 खुशी भरी शायरी 😂",
                "मुस्कुराना आदत बना लो \uD83D\uDE0A\n" +
                        "हर ग़म को भी मज़ाक में उड़ा दो \uD83D\uDE04\n" +
                        "ज़िंदगी छोटी है, खुशियाँ बटोर लो \uD83C\uDF38\n" +
                        "हर पल को जी भर के जी लो \uD83D\uDCAB"));
        shayariList.add(new ShayariItem("😂 खुशी भरी शायरी 😂",
                "छोटी-छोटी खुशियाँ ही असली खुशी हैं \uD83C\uDF37\n" +
                        "हर पल मुस्कुराना सीखो \uD83D\uDE04\n" +
                        "ग़म को भी हँसी में बदल दो \uD83D\uDCAB\n" +
                        "और दिल से जियो ❤️"));
        // friend shayari
        shayariList.add(new ShayariItem("😄 👬 दोस्ती शायरी 👬",
                "दोस्ती वो नहीं जो हर वक्त दिखे 👀\n" +
                        "दोस्ती वो है जो दिल से महसूस हो ❤️\n" +
                        "न वक्त, न दूरी तोड़ सकती है इसे ⏳\n" +
                        "क्योंकि सच्चे दोस्त कभी अलग नहीं होते ✨"));
        shayariList.add(new ShayariItem("😄 👬 दोस्ती शायरी 👬",
                "दोस्ती वो एहसास है जो हर रिश्ता भूल जाता है \uD83E\uDD1D\n" +
                        "सच्चा दोस्त वही जो ग़म में साथ दे \uD83D\uDC96\n" +
                        "वक्त और दूरी से फर्क नहीं पड़ता \uD83D\uDCAB\n" +
                        "सच्चे दोस्त दिल से जुड़े रहते हैं ❤️"));
        shayariList.add(new ShayariItem("😄 👬 दोस्ती शायरी 👬",
                "दोस्त वो नहीं जो हर वक्त पास हो \uD83D\uDC40\n" +
                        "बल्कि वो है जो दूर रहकर भी याद करे \uD83D\uDC9E\n" +
                        "हँसी में और ग़म में साथ दे \uD83D\uDE0A\n" +
                        "और हमेशा दिल में बसा रहे \uD83D\uDC93"));
        shayariList.add(new ShayariItem("😄 👬 दोस्ती शायरी 👬",
                "दोस्ती में ना कोई दिन, ना कोई त्यौहार चाहिए \uD83C\uDF89\n" +
                        "बस दिल से दिल जुड़ा रहे ❤️\n" +
                        "सच्चे दोस्त कभी अलग नहीं होते \uD83D\uDCAB\n" +
                        "और यादें हमेशा साथ रहती हैं \uD83D\uDC96"));
        shayariList.add(new ShayariItem("😄 👬 दोस्ती शायरी 👬",
                "दोस्त वही जो मुश्किल समय में सहारा बने \uD83D\uDCAA\n" +
                        "जो हाथ थामे तो डर नहीं लगता \uD83E\uDD1D\n" +
                        "जो हर दुख में मुस्कुराने का मौका दे \uD83D\uDE0A\n" +
                        "और हर खुशी में साथ हँसने लगे \uD83D\uDE04"));
        shayariList.add(new ShayariItem("😄 👬 दोस्ती शायरी 👬",
                "दोस्ती वो रिश्ता है जो समझने से बनता है \uD83D\uDCAB\n" +
                        "ना दिखावा, ना शर्तें \uD83D\uDC96\n" +
                        "बस दिल से दिल जुड़ना चाहिए ❤️\n" +
                        "और यही सबसे खास एहसास है \uD83C\uDF38"));
        shayariList.add(new ShayariItem("😄 👬 दोस्ती शायरी 👬",
                "दोस्ती की मिठास कभी फीकी नहीं होती \uD83C\uDF6C\n" +
                        "वो हर मौसम में खुशबू फैलाती है \uD83C\uDF37\n" +
                        "सच्चा दोस्त वो है जो दिल को छू जाए \uD83D\uDC93\n" +
                        "और हमेशा याद रहे \uD83D\uDCAB"));


        // life shayari
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "ज़िंदगी मुस्कुराने का नाम है 😊\n" +
                        "हर दर्द में भी कुछ तो इनाम है 💫\n" +
                        "ग़म को भी गले लगाओ खुले दिल से 💪\n" +
                        "क्योंकि हर अंधेरे के बाद सवेरा आम है 🌞"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "ज़िंदगी हँसने का नाम है \uD83D\uDE0A\n" +
                        "हर गिरावट में उठने का काम है \uD83D\uDCAA\n" +
                        "जो बीत गया उसे भूल जा \uD83D\uDCD6\n" +
                        "जो आने वाला है उस पर यकीन रख \uD83C\uDF08"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "जमुश्किलें आती हैं तो सबक दे जाती हैं \uD83C\uDF04\n" +
                        "हर दर्द हमें मजबूत बनाता है \uD83D\uDCAB\n" +
                        "हर रात के बाद सवेरा होता है \uD83C\uDF1E\n" +
                        "इसलिए हार कभी मत मानना \uD83D\uDCA5"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "वक्त हर चीज़ बदल देता है ⏳\n" +
                        "कभी ग़म, कभी खुशी लाता है \uD83D\uDC96\n" +
                        "जो खुद पर यकीन रखता है \uD83D\uDCAA\n" +
                        "वो हर तूफ़ान में टिक जाता है \uD83C\uDF0A"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "छोटी-छोटी खुशियाँ ही असली खुशी हैं \uD83C\uDF38\n" +
                        "कभी ग़म में भी मुस्कुराना सीखो \uD83D\uDE0A\n" +
                        "ज़िंदगी एक किताब है \uD83D\uDCD6\n" +
                        "हर पन्ना नया सबक देता है \uD83D\uDCAB"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "सपनों को सच करने की हिम्मत रखो \uD83D\uDCA5\n" +
                        "हर गिरावट तुम्हें सीख देती है \uD83D\uDCAA\n" +
                        "जो रुका नहीं वही मंज़िल पाता है \uD83C\uDF05\n" +
                        "और जो चलता रहा वही इतिहास बनाता है \uD83C\uDFC6"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "ज़िंदगी एक खेल है, खेलना सीखो \uD83C\uDFB2\n" +
                        "हर हार में भी जीत की राह देखो \uD83D\uDD25\n" +
                        "जो खुद पर भरोसा रखता है \uD83D\uDCAB\n" +
                        "वो हर मुश्किल को आसान बना देता है \uD83D\uDCAA"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "हर सुबह नई उम्मीद लेकर आती है \uD83C\uDF1E\n" +
                        "जो बीत गया उसे छोड़ दो \uD83D\uDCAD\n" +
                        "हर दिन एक नई शुरुआत है ✨\n" +
                        "बस मुस्कुराते रहो \uD83D\uDE0A"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "वक्त सिखाता है कि सब्र जरूरी है ⏳\n" +
                        "हर दर्द हमें मजबूत बनाता है \uD83D\uDCAB\n" +
                        "हर अंधेरा किसी नए सवेरा की तैयारी है \uD83C\uDF04\n" +
                        "इसलिए उम्मीद कभी मत छोड़ो \uD83D\uDC96"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "ज़िंदगी में गिरना भी ज़रूरी है \uD83D\uDCA5\n" +
                        "उठकर फिर चलना सीखो \uD83C\uDF05\n" +
                        "जो खुद को संभाल सके \uD83D\uDCAA\n" +
                        "वही मंज़िल तक पहुँचता है \uD83C\uDFC6"));
        shayariList.add(new ShayariItem("🌸 🌅 ज़िंदगी शायरी 🌅",
                "हर पल को जी भर के जियो \uD83C\uDF38\n" +
                        "हर दर्द से सीखो \uD83D\uDCAB\n" +
                        "खुशियाँ छोटी चीज़ों में छुपी हैं \uD83D\uDE0A\n" +
                        "बस दिल से महसूस करना सीखो ❤️"));
        // 101. Trading / Money / Business 💹
        shayariList.add(new ShayariItem("💰 Trading Motivation",
                "जो रिस्क लेता है वही जीतता है 📈\n" +
                        "बाजार की चाल समझो, सफलता खुद आएगी 💹\n" +
                        "धैर्य और समझ से करो निवेश 💰\n" +
                        "हर छोटा कदम बड़ा मुनाफ़ा दे सकता है 💵"));

        shayariList.add(new ShayariItem("📈 Stock Market Wisdom",
                "निवेश में समझ और धैर्य का खेल 🎯\n" +
                        "जल्दबाज़ी मत करो, समय सब कुछ दिखाए ⏳\n" +
                        "हर गिरावट सीखने का मौका है 💡\n" +
                        "सही योजना से ही मिलेगा बड़ा लाभ 💹"));

        shayariList.add(new ShayariItem("💹 Business Hustle",
                "मेहनत और योजना से करो व्यापार 💪\n" +
                        "हर चुनौती को अवसर समझो 🌟\n" +
                        "सफलता का रास्ता मुश्किलों से होकर जाता है 🏆\n" +
                        "हार मत मानो, बढ़ते रहो 🚀"));

// 102. Programming / Coding 💻
        shayariList.add(new ShayariItem("💻 Coding Life",
                "कोडिंग वो भाषा है जो दुनिया बदल सकती है 🌍\n" +
                        "हर bug सीखने का मौका है 🐞\n" +
                        "रातें जागो, मेहनत करो 🌙\n" +
                        "एक दिन यह मेहनत तुम्हारे सपनों को सच कर देगी 💡"));

        shayariList.add(new ShayariItem("👨‍💻 Programmer Motivation",
                "हर समस्या का हल लॉजिक में छुपा है 🧠\n" +
                        "जैसे कोड में bug ढूँढते हैं 🕵️‍♂️\n" +
                        "वैसे ही जीवन में समाधान ढूँढो 💪\n" +
                        "धैर्य और मेहनत से सब कुछ संभव है ✨"));

        shayariList.add(new ShayariItem("🖥️ Tech Wisdom",
                "कोडिंग से सीखो जीवन की सीख 👨‍💻\n" +
                        "धैर्य, समझ और तर्क का महत्व 🧩\n" +
                        "हर challenge को solve करना सीखो 🔧\n" +
                        "सफलता तब मिलेगी जब कोशिश कभी रुकेगी नहीं 🚀"));

// 103. Bihar Police / Law Enforcement 🚓
        shayariList.add(new ShayariItem("🚓 Bihar Police Pride",
                "देश की सुरक्षा हमारी शान है 🇮🇳\n" +
                        "कानून और न्याय का पालन हमारा धर्म ⚖️\n" +
                        "धैर्य और साहस से निभाते कर्तव्य 💪\n" +
                        "हर नागरिक का भरोसा बनाना हमारी जिम्मेदारी 🤝"));

        shayariList.add(new ShayariItem("💪 Police Motivation",
                "सुरक्षा और सेवा हमारी पहचान है 🛡️\n" +
                        "हर चुनौती में हम अडिग रहते हैं ✊\n" +
                        "सच्चाई और ईमानदारी से काम करो 🌟\n" +
                        "कभी पीछे मत हटो, हमेशा आगे बढ़ो 🚔"));

        shayariList.add(new ShayariItem("🌟 Law Enforcement Shayari",
                "कानून की रक्षा करना हमारा कर्तव्य है ⚖️\n" +
                        "साहस और निष्ठा हमारी ताकत है 💪\n" +
                        "हर मुश्किल को चुनौती मानो 🌟\n" +
                        "देश की सेवा में हमेशा तत्पर रहो 🇮🇳"));

// 104. Army / Soldier / Patriotism 🇮🇳
        shayariList.add(new ShayariItem("🇮🇳 Army Pride",
                "देश की रक्षा में हम हमेशा तैयार 💪\n" +
                        "वीरता और सम्मान हमारी पहचान 🏅\n" +
                        "हर चुनौती को साहस से स्वीकारो ⚔️\n" +
                        "देशभक्ति हमारे दिल में हमेशा रहे ❤️"));

        shayariList.add(new ShayariItem("💪 Soldier’s Spirit",
                "सैनिक का दिल देश के लिए धड़कता है 🇮🇳\n" +
                        "बलिदान और वीरता हमारी ताकत है 🏅\n" +
                        "हर मुश्किल में हम अडिग रहते हैं 💪\n" +
                        "देश की शान हमेशा ऊँची रहे 🌟"));

        shayariList.add(new ShayariItem("🌟 Patriotism Shayari",
                "वीरता और बलिदान से भरा जीवन ⚔️\n" +
                        "देशभक्ति से हर दिल रोशन होता है ❤️\n" +
                        "कभी मत झुको, कभी मत थको 💪\n" +
                        "सदैव देश की सेवा में तत्पर रहो 🇮🇳"));
// 105. Trading / Money / Business 💹
        shayariList.add(new ShayariItem("💰 Trading Success",
                "सपनों को पूरा करने के लिए रिस्क लेना जरूरी है 🚀\n" +
                        "हर गिरावट में सीख छुपी है 📉\n" +
                        "धैर्य और समझ से निवेश करो 💹\n" +
                        "सफलता खुद तुम्हारे कदम चूमेगी 🏆"));

        shayariList.add(new ShayariItem("📊 Financial Wisdom",
                "पैसा सिर्फ कमाना नहीं, समझदारी से बढ़ाना है 💵\n" +
                        "हर नुकसान से सीखो, हर फायदा celebrate करो 🎉\n" +
                        "निवेश में धैर्य और अनुशासन जरूरी है 🧩\n" +
                        "सपनों को हकीकत में बदलो 🌟"));

// 106. Programming / Coding 💻
        shayariList.add(new ShayariItem("💻 Code & Life",
                "कोडिंग की तरह जीवन भी लॉजिक मांगता है 🧠\n" +
                        "हर bug एक सीख है 🐞\n" +
                        "धैर्य से काम करो, मेहनत कभी बेकार नहीं जाती 💪\n" +
                        "एक दिन मेहनत रंग लाएगी 🌈"));

        shayariList.add(new ShayariItem("👨‍💻 Programmer Hustle",
                "रातों को जागकर कोड करना सिखाता है discipline 🌙\n" +
                        "हर challenge को opportunity समझो 🔧\n" +
                        "धैर्य और persistence सफलता की कुंजी है 🔑\n" +
                        "कोडिंग में जैसे, जीवन में भी debug करना सीखो 🖥️"));

// 107. Bihar Police / Law Enforcement 🚓
        shayariList.add(new ShayariItem("🚔 Bihar Police Duty",
                "हमारी पहचान है सेवा और सुरक्षा 🛡️\n" +
                        "कानून का पालन हमारा धर्म ⚖️\n" +
                        "हर नागरिक का भरोसा बनाना हमारा लक्ष्य 🌟\n" +
                        "साहस और निष्ठा से हर चुनौती को पार करो 💪"));

        shayariList.add(new ShayariItem("💪 Police Valor",
                "सुरक्षा का मतलब सिर्फ शक्ति नहीं 💥\n" +
                        "धैर्य, बुद्धि और साहस भी जरूरी है 🧠\n" +
                        "देश की सेवा में अडिग रहो 🇮🇳\n" +
                        "हर मुश्किल को चुनौती मानो ✊"));

// 108. Army / Soldier / Patriotism 🇮🇳
        shayariList.add(new ShayariItem("🇮🇳 Soldier Pride",
                "वीरता और बलिदान हमारा गौरव है 🏅\n" +
                        "देशभक्ति हमारे दिल में हमेशा रहे ❤️\n" +
                        "हर मुश्किल में हम अडिग रहते हैं 💪\n" +
                        "देश की शान को ऊँचा रखने का वादा ⚔️"));

        shayariList.add(new ShayariItem("💪 Army Spirit",
                "सैनिक का दिल देश के लिए धड़कता है 🇮🇳\n" +
                        "सपनों को हकीकत बनाने की ताकत है 💥\n" +
                        "कभी मत झुको, कभी मत थको 💪\n" +
                        "देश की सेवा में हमेशा तत्पर रहो 🌟"));

        shayariList.add(new ShayariItem("🌟 Patriot Pride",
                "वीरता और बलिदान से भरा जीवन ⚔️\n" +
                        "देशभक्ति से हर दिल रोशन होता है ❤️\n" +
                        "सपनों को हकीकत में बदलो 🌈\n" +
                        "देश की सेवा हमारा सर्वोच्च कर्तव्य 🇮🇳"));
// 109. Trading / Money / Business 💹
        shayariList.add(new ShayariItem("💰 Trading Hustle",
                "हर दिन एक नया मौका है 📈\n" +
                        "जो सोचता है वही जीतता है 🏆\n" +
                        "धैर्य से निवेश करो 💹\n" +
                        "सपनों की उड़ान हमेशा ऊँची रखो 🚀"));

        shayariList.add(new ShayariItem("📊 Market Wisdom",
                "मंदी में भी अवसर छुपा है 📉\n" +
                        "सही समय पर निर्णय लेना सीखो ⏳\n" +
                        "धैर्य और समझ से बढ़ो 💵\n" +
                        "हर छोटा कदम भविष्य को संवारता है 🌟"));

        shayariList.add(new ShayariItem("💹 Business Vision",
                "सपनों को हकीकत में बदलो 💡\n" +
                        "हर चुनौती को अवसर समझो 🌈\n" +
                        "मेहनत और लगन से सब संभव है 💪\n" +
                        "सफलता का स्वाद हमेशा मीठा होता है 🏅"));

// 110. Programming / Coding 💻
        shayariList.add(new ShayariItem("💻 Debug Life",
                "जीवन भी कोड की तरह है 🖥️\n" +
                        "हर problem का solution hidden है 🧩\n" +
                        "धैर्य और persistence से काम करो 💪\n" +
                        "सफलता अपने आप मिलेगी 🌟"));

        shayariList.add(new ShayariItem("👨‍💻 Code & Dream",
                "रातों की मेहनत और दिन का focus 🌙\n" +
                        "कोडिंग में patience जरूरी है 🧠\n" +
                        "हर bug सीखने का मौका है 🐞\n" +
                        "मेहनत का फल हमेशा मीठा होता है 🍯"));

        shayariList.add(new ShayariItem("🖥️ Tech Hustle",
                "नई technology और नया ज्ञान 🌐\n" +
                        "हर line code जीवन को बदल सकती है 💡\n" +
                        "धैर्य, मेहनत और सीखते रहो 📚\n" +
                        "सफलता तुम्हारा इंतजार कर रही है 🏆"));

// 111. Bihar Police / Law Enforcement 🚓
        shayariList.add(new ShayariItem("🚔 Police Pride",
                "देश की सुरक्षा हमारी शान 🇮🇳\n" +
                        "कानून और न्याय का पालन धर्म ⚖️\n" +
                        "हर चुनौती में अडिग रहो 💪\n" +
                        "निष्ठा और साहस हमारी ताकत 🛡️"));

        shayariList.add(new ShayariItem("💪 Police Courage",
                "सुरक्षा का मतलब सिर्फ शक्ति नहीं 💥\n" +
                        "धैर्य और बुद्धि भी जरूरी है 🧠\n" +
                        "देश की सेवा में अडिग रहो 🚓\n" +
                        "हर मुश्किल को चुनौती मानो ✊"));

        shayariList.add(new ShayariItem("🌟 Law & Honor",
                "कानून की रक्षा हमारा धर्म ⚖️\n" +
                        "साहस और निष्ठा हमारी ताकत 💪\n" +
                        "देशभक्ति से दिल रोशन हो 🇮🇳\n" +
                        "हर नागरिक का भरोसा बनाना लक्ष्य 🌟"));

// 112. Army / Soldier / Patriotism 🇮🇳
        shayariList.add(new ShayariItem("🇮🇳 Soldier Pride",
                "देश की रक्षा में हमेशा तैयार 💪\n" +
                        "वीरता और बलिदान हमारी पहचान 🏅\n" +
                        "कभी मत झुको, कभी मत थको ✊\n" +
                        "देश की शान हमेशा ऊँची रहे ⚔️"));

        shayariList.add(new ShayariItem("💪 Army Spirit",
                "सैनिक का दिल देश के लिए धड़कता है ❤️\n" +
                        "बलिदान और वीरता हमारी ताकत 🏆\n" +
                        "हर मुश्किल में अडिग रहो 💪\n" +
                        "देशभक्ति से हर दिल रोशन होता है 🌟"));

        shayariList.add(new ShayariItem("🌟 Patriot Pride",
                "वीरता और बलिदान से भरा जीवन ⚔️\n" +
                        "देशभक्ति से हर दिल रोशन होता है ❤️\n" +
                        "कभी मत झुको, हमेशा आगे बढ़ो 🚀\n" +
                        "देश की सेवा हमारा सर्वोच्च कर्तव्य 🇮🇳"));
// ================== TRADING / MONEY / BUSINESS 💹 ==================
        shayariList.add(new ShayariItem("💰 Trading Motivation",
                "जो रिस्क लेता है वही जीतता है 📈\n" +
                        "धैर्य और समझ से निवेश करो 💹\n" +
                        "हर गिरावट सीखने का मौका है 📉\n" +
                        "सफलता खुद तुम्हारे कदम चूमेगी 🏆"));

        shayariList.add(new ShayariItem("📊 Stock Market Wisdom",
                "धैर्य और अनुशासन से करो निवेश 🧩\n" +
                        "हर नुकसान से सीखो, हर फायदा celebrate करो 🎉\n" +
                        "सपनों को हकीकत में बदलो 🌟\n" +
                        "हर दिन नया मौका लाता है 🚀"));

        shayariList.add(new ShayariItem("💹 Business Hustle",
                "मेहनत और योजना से करो व्यापार 💪\n" +
                        "हर चुनौती को अवसर समझो 🌈\n" +
                        "सफलता का रास्ता मुश्किलों से होकर जाता है 🏅\n" +
                        "हार मत मानो, बढ़ते रहो 💥"));

        shayariList.add(new ShayariItem("💰 Money Mindset",
                "पैसा कमाना कला है 💵\n" +
                        "धैर्य और समझ से उसे बढ़ाना ज्ञान है 📈\n" +
                        "हर कदम सोच-समझकर बढ़ाओ 💹\n" +
                        "सफलता का मज़ा तब आएगा जब मेहनत सच्ची हो 💪"));

        shayariList.add(new ShayariItem("📊 Investment Wisdom",
                "रिस्क लेने से डरना मत ❌\n" +
                        "हर घाटा सिखाता है सबक 📉\n" +
                        "धैर्य और अनुशासन से बढ़ो 🚀\n" +
                        "बड़ा मुनाफ़ा अंत में मिलेगा 🏆"));

// ================== PROGRAMMING / CODING 💻 ==================
        shayariList.add(new ShayariItem("💻 Coding Life",
                "कोडिंग वो भाषा है जो दुनिया बदल सकती है 🌍\n" +
                        "हर bug सीखने का मौका है 🐞\n" +
                        "रातें जागो, मेहनत करो 🌙\n" +
                        "एक दिन मेहनत रंग लाएगी 🌈"));

        shayariList.add(new ShayariItem("👨‍💻 Programmer Motivation",
                "रातों को जागकर कोड लिखो 🌙\n" +
                        "हर challenge को opportunity समझो 🔧\n" +
                        "धैर्य और persistence सफलता की कुंजी है 🔑\n" +
                        "सपनों को सच करने का रास्ता यही है 💡"));

        shayariList.add(new ShayariItem("🖥️ Tech Wisdom",
                "कोडिंग में patience जरूरी है 🧠\n" +
                        "हर bug सीखने का मौका है 🐞\n" +
                        "समस्या को solve करना सीखो 🛠️\n" +
                        "सफलता मेहनत का फल है 🏆"));

        shayariList.add(new ShayariItem("💻 Debug Life",
                "जीवन भी कोड की तरह है 🖥️\n" +
                        "हर problem का solution hidden है 🧩\n" +
                        "धैर्य और मेहनत से काम करो 💪\n" +
                        "सफलता अपने आप मिलेगी 🌟"));

        shayariList.add(new ShayariItem("👨‍💻 Code & Dream",
                "रातों की मेहनत और दिन का focus 🌙\n" +
                        "कोडिंग में patience और skill 🧠\n" +
                        "हर bug सीखने का मौका है 🐞\n" +
                        "मेहनत का फल हमेशा मीठा होता है 🍯"));

// ================== BIHAR POLICE / LAW ENFORCEMENT 🚓 ==================
        shayariList.add(new ShayariItem("🚓 Bihar Police Pride",
                "देश की सुरक्षा हमारी शान 🇮🇳\n" +
                        "कानून और न्याय का पालन हमारा धर्म ⚖️\n" +
                        "हर चुनौती में अडिग रहो 💪\n" +
                        "निष्ठा और साहस हमारी ताकत 🛡️"));

        shayariList.add(new ShayariItem("💪 Police Courage",
                "सुरक्षा का मतलब सिर्फ शक्ति नहीं 💥\n" +
                        "धैर्य और बुद्धि भी जरूरी है 🧠\n" +
                        "देश की सेवा में अडिग रहो 🚓\n" +
                        "हर मुश्किल को चुनौती मानो ✊"));

        shayariList.add(new ShayariItem("🌟 Law & Honor",
                "कानून की रक्षा हमारा धर्म ⚖️\n" +
                        "साहस और निष्ठा हमारी ताकत 💪\n" +
                        "देशभक्ति से दिल रोशन हो 🇮🇳\n" +
                        "हर नागरिक का भरोसा बनाना लक्ष्य 🌟"));

        shayariList.add(new ShayariItem("🚓 Duty & Pride",
                "हर दिन नई चुनौती सामने आती है 💥\n" +
                        "हमारा कर्तव्य हमेशा स्पष्ट है ⚖️\n" +
                        "धैर्य, बुद्धि और साहस से काम करो 💪\n" +
                        "देश की सेवा में हमेशा तत्पर रहो 🇮🇳"));

        shayariList.add(new ShayariItem("💪 Brave Police",
                "सुरक्षा में कभी compromise मत करो 🛡️\n" +
                        "धैर्य और निष्ठा से काम करो 🧠\n" +
                        "हर नागरिक के लिए जिम्मेदार बनो 🌟\n" +
                        "देश की शान को ऊँचा रखो 🚓"));

// ================== ARMY / SOLDIER / PATRIOTISM 🇮🇳 ==================
        shayariList.add(new ShayariItem("🇮🇳 Soldier Pride",
                "देश की रक्षा में हमेशा तैयार 💪\n" +
                        "वीरता और बलिदान हमारी पहचान 🏅\n" +
                        "कभी मत झुको, कभी मत थको ✊\n" +
                        "देश की शान हमेशा ऊँची रहे ⚔️"));

        shayariList.add(new ShayariItem("💪 Army Spirit",
                "सैनिक का दिल देश के लिए धड़कता है ❤️\n" +
                        "बलिदान और वीरता हमारी ताकत 🏆\n" +
                        "हर मुश्किल में अडिग रहो 💪\n" +
                        "देशभक्ति से हर दिल रोशन होता है 🌟"));

        shayariList.add(new ShayariItem("🌟 Patriot Pride",
                "वीरता और बलिदान से भरा जीवन ⚔️\n" +
                        "देशभक्ति से हर दिल रोशन होता है ❤️\n" +
                        "कभी मत झुको, हमेशा आगे बढ़ो 🚀\n" +
                        "देश की सेवा हमारा सर्वोच्च कर्तव्य 🇮🇳"));

        shayariList.add(new ShayariItem("🇮🇳 Brave Soldiers",
                "सैनिक का साहस अडिग रहता है 💪\n" +
                        "देश की रक्षा सर्वोपरि है 🏅\n" +
                        "हर चुनौती को हिम्मत से स्वीकारो ✊\n" +
                        "देशभक्ति से दिल हमेशा रोशन रहे ❤️"));

        shayariList.add(new ShayariItem("💂‍♂️ Army Dedication",
                "बलिदान और कर्तव्य हमारी ताकत 🏆\n" +
                        "देशभक्ति हमारी शान 🇮🇳\n" +
                        "कभी मत झुको, कभी मत थको 💪\n" +
                        "हर चुनौती में अडिग रहो ⚔️"));



        // ✅ Random order shuffle
        Collections.shuffle(shayariList);

        // ✅ एक बार में सब अलग shayari दिखाओ
        for (int i = 0; i < shayariList.size(); i++) {
            if (!shownShayariIndexes.contains(i)) {
                ShayariItem item = shayariList.get(i);
                addShayari(item.title, item.text);
                shownShayariIndexes.add(i);
            }
        }

        // ✅ Button click handling (unchanged)
        btnRomantic.setOnClickListener(v -> startActivity(new Intent(getActivity(), romantic_activity.class)));
        btnFunny.setOnClickListener(v -> startActivity(new Intent(getActivity(), activity_funny.class)));
        btnSad.setOnClickListener(v -> startActivity(new Intent(getActivity(), activity_sad.class)));
        btnFriend.setOnClickListener(v -> startActivity(new Intent(getActivity(), activity_friend.class)));
        btnAttitude.setOnClickListener(v -> startActivity(new Intent(getActivity(), activity_attitude.class)));
        btnLove.setOnClickListener(v -> startActivity(new Intent(getActivity(), activity_love.class)));
        btnMotivation.setOnClickListener(v -> startActivity(new Intent(getActivity(), activity_motivation.class)));
        btnOther.setOnClickListener(v -> startActivity(new Intent(getActivity(), activity_other.class)));

        return view;
    }

    private void addShayari(String title, String text) {
        LayoutInflater inflater = LayoutInflater.from(getContext());
        View card = inflater.inflate(R.layout.shayari_card, shayariContainer, false);

        TextView titleView = card.findViewById(R.id.shayariTitle);
        TextView textView = card.findViewById(R.id.shayariText);
        Button copyBtn = card.findViewById(R.id.btnCopy);
        Button saveBtn = card.findViewById(R.id.btnSave);
        Button shareBtn = card.findViewById(R.id.btnShare);

        titleView.setText(title);
        textView.setText(text);

        copyBtn.setOnClickListener(v -> {
            hideIconsTemporarily(copyBtn, saveBtn, shareBtn);
            copyShayari(title, text);
        });

        saveBtn.setOnClickListener(v -> {
            hideIconsTemporarily(copyBtn, saveBtn, shareBtn);
            saveShayariToGallery(card);
        });

        shareBtn.setOnClickListener(v -> {
            hideIconsTemporarily(copyBtn, saveBtn, shareBtn);
            shareShayari(card);
        });

        shayariContainer.addView(card);
    }

    private void hideIconsTemporarily(Button copy, Button save, Button share) {
        copy.setVisibility(View.GONE);
        save.setVisibility(View.GONE);
        share.setVisibility(View.GONE);
        copy.postDelayed(() -> {
            copy.setVisibility(View.VISIBLE);
            save.setVisibility(View.VISIBLE);
            share.setVisibility(View.VISIBLE);
        }, 1);
    }

    private void copyShayari(String title, String text) {
        String full = title + "\n" + text;
        ClipboardManager clipboard = (ClipboardManager)
                requireActivity().getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(ClipData.newPlainText("Shayari", full));
        Toast.makeText(requireContext(), "Shayari copied!", Toast.LENGTH_SHORT).show();
    }

    private Bitmap getBitmapFromView(View view) {
        Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(),
                Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        view.draw(canvas);
        return bitmap;
    }

    private void saveShayariToGallery(View view) {
        Bitmap bitmap = getBitmapFromView(view);
        String filename = "Shayari_" + System.currentTimeMillis() + ".png";
        try (OutputStream fos = createOutputStream(filename)) {
            if (fos != null) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
                Toast.makeText(requireContext(), "Saved to Gallery!", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(requireContext(), "Failed to save!", Toast.LENGTH_SHORT).show();
        }
    }

    private OutputStream createOutputStream(String filename) throws IOException {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            ContentValues values = new ContentValues();
            values.put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, filename);
            values.put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "image/png");
            values.put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, "DCIM/ShayariApp");
            Uri uri = requireActivity().getContentResolver()
                    .insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
            return uri != null ? requireActivity().getContentResolver().openOutputStream(uri) : null;
        } else {
            File dir = new File(Environment.getExternalStoragePublicDirectory(
                    Environment.DIRECTORY_DCIM), "ShayariApp");
            if (!dir.exists()) dir.mkdirs();
            File image = new File(dir, filename);
            requireActivity().sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE,
                    Uri.fromFile(image)));
            return new FileOutputStream(image);
        }
    }

    private void shareShayari(View view) {
        try {
            // 1️⃣ Convert view to bitmap
            Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            view.draw(canvas);

            // 2️⃣ Save the bitmap temporarily in cache folder
            File cachePath = new File(requireContext().getCacheDir(), "shared_images");
            if (!cachePath.exists()) {
                cachePath.mkdirs();
            }
            File imageFile = new File(cachePath, "shayari_" + System.currentTimeMillis() + ".png");
            try (FileOutputStream fos = new FileOutputStream(imageFile)) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            }

            // 3️⃣ Correct authority name — must match Manifest
            Uri uri = FileProvider.getUriForFile(
                    requireContext(),
                    requireContext().getPackageName() + ".fileprovider", // ✅ Correct authority
                    imageFile
            );

            // 4️⃣ Create the share intent
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("image/*");
            shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            // 5️⃣ Start chooser
            startActivity(Intent.createChooser(shareIntent, "Share Shayari via"));

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(requireContext(), "❌ Error sharing image: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

}
