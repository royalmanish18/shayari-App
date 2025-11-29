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

public class activity_attitude extends AppCompatActivity {

    LinearLayout shayariContainer;
    ImageButton backArrow;
    ScrollView scrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attitude);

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
        shayaris.add(new String[]{"😎 Boss Attitude", "हम वो नहीं जो किसी के काबू में आ जाएँ,\nहम तो वो हैं जो वक्त आने पर दुनिया हिला जाएँ।"});

        shayaris.add(new String[]{"🔥 King Style", "नाम तो सबका चलता है,\nपर जो डर पैदा करे वही असली बादशाह कहलाता है।"});

        shayaris.add(new String[]{"💪 Self Respect", "जो बात हमसे टकराने की करता है,\nवो खुद अपनी हद भूल जाता है।"});

        shayaris.add(new String[]{"👑 Royal Feel", "हमारी औकात का अंदाज़ा तू क्या लगाएगा,\nहम वहाँ खड़े होते हैं जहाँ लोग सलाम करने आते हैं।"});

        shayaris.add(new String[]{"😏 Killer Look", "चेहरे पर मुस्कान और दिल में तूफ़ान रखते हैं,\nहम वो शख्स हैं जो अपनी शर्तों पर जीते हैं।"});

        shayaris.add(new String[]{"🔥 Fire Mode", "हमसे जलने वाले जलकर राख हो जाते हैं,\nहम जहाँ कदम रखते हैं वहाँ लोग याद बन जाते हैं।"});

        shayaris.add(new String[]{"😈 Devil Swag", "हमारा Attitude ही हमारी पहचान है,\nजो समझ गया वही जान है।"});

        shayaris.add(new String[]{"💥 Dashing Style", "हम वो खेल नहीं खेलते जिसमें जीतना फिक्स हो,\nहम वो खेल खेलते हैं जहाँ हारने में भी मज़ा आए।"});

        shayaris.add(new String[]{"👊 Power Talks", "सुन बेटा, तेरी सोच तक नहीं पहुँच पाएगा,\nजहाँ से हम सोचते हैं वहाँ तेरा level ही नहीं है।"});

        shayaris.add(new String[]{"🔥 Real King", "हमारा नाम देखकर लोग सीना तान लेते हैं,\nक्योंकि हम trend नहीं, brand बन जाते हैं।"});

        shayaris.add(new String[]{"😎 Sharp Mind", "तेवर तो हमारे भी खतरनाक हैं,\nपर दिल साफ़ है, बस बातों में थोड़ा झटका है।"});

        shayaris.add(new String[]{"👑 Bold Move", "जो हमें नहीं जानता वो हमें समझ नहीं सकता,\nऔर जो समझ गया वो कभी भूल नहीं सकता।"});

        shayaris.add(new String[]{"💣 Fearless", "हम वो लोग हैं जो बारिश में भी आग लगा देते हैं,\nAttitude हमारा मौसम नहीं, आदत है।"});

        shayaris.add(new String[]{"🔥 No Limits", "तेरे जैसे सैकड़ों देखे हमने गिरते हुए,\nहम वो हैं जो वक्त को भी हरा दें चलते हुए।"});

        shayaris.add(new String[]{"😏 Stylish Mindset", "हमारे मूड पे मत जा, राजा,\nहमारा silence भी लोगों को हिला देता है।"});

        shayaris.add(new String[]{"👑 Royal Blood", "रुतबा तो हम अपने दम पर बनाते हैं,\nवरना वक़्त तो सबको आज़मा देता है।"});

        shayaris.add(new String[]{"💪 Unstoppable", "हम वो नहीं जो हालातों से डर जाएँ,\nहम वो हैं जो हालात बदल दें।"});

        shayaris.add(new String[]{"🔥 On Fire", "हमारे जैसा बनने के लिए भी किस्मत चाहिए,\nहम हर किसी से नहीं, अपनी story से लड़ते हैं।"});

        shayaris.add(new String[]{"😎 Don’t Compare", "हम वहाँ खड़े होते हैं जहाँ लोग line में लगते हैं,\nहमारी shadow से भी attitude निकलता है।"});

        shayaris.add(new String[]{"👊 Fearless Soul", "हमारा रास्ता अलग है, मंज़िल भी ख़ास है,\nक्योंकि हमारे इरादे आसमान के पास हैं।"});

        shayaris.add(new String[]{"🔥 Classy Vibes", "Attitude हमारा नहीं बदलता,\nलोगों का नज़रिया बदल जाता है।"});

        shayaris.add(new String[]{"💥 Killer Lines", "हमारा swag तेरे style से भारी है,\nक्योंकि हमारी पहचान हमारी खुद की तैयारी है।"});

        shayaris.add(new String[]{"👑 Rule Maker", "हम trend follow नहीं करते,\ntrend हमारे नाम से बनते हैं।"});

        shayaris.add(new String[]{"😈 Silent Storm", "हमारी ख़ामोशी ही हमारी ताक़त है,\nलोग समझ नहीं पाते और डर जाते हैं।"});

        shayaris.add(new String[]{"🔥 Limitless", "जो हमें रोकने चले, वही रास्ते भूल जाए,\nक्योंकि हम मंज़िल नहीं, direction बदलते हैं।"});

        shayaris.add(new String[]{"😎 Game Changer", "हम वो player नहीं जो हर बार जीते,\nहम वो हैं जो हर बार game बदल देते हैं।"});

        shayaris.add(new String[]{"💪 Hard Hitter", "जो हमें नीचे दिखाने की सोचता है,\nवो खुद नीचे चला जाता है।"});

        shayaris.add(new String[]{"👑 Style Icon", "लोग कहते हैं attitude में रहो,\nहम कहते हैं – वो तो हमारी पहचान है।"});

        shayaris.add(new String[]{"🔥 Fearless Fire", "हम वो नहीं जो पीछे मुड़कर देखें,\nहम वो हैं जो अपनी राह खुद बनाएँ।"});

        shayaris.add(new String[]{"💥 Own League", "हम भीड़ में नहीं, भीड़ हमारे नाम से है,\nहमारा हर कदम लोगों के लिए inspiration है।"});

        shayaris.add(new String[]{"😎 Smart Move", "तू समझ नहीं पाएगा मेरे level को,\nक्योंकि तू मेरे जैसी सोच नहीं रखता।"});

        shayaris.add(new String[]{"🔥 Rule Breaker", "हम वहाँ जाते हैं जहाँ rules टूटते हैं,\nक्योंकि हम खुद rule बनाते हैं।"});

        shayaris.add(new String[]{"👑 Royal Spirit", "हमसे जलने वालों को advice है,\nहमेशा sunscreen लगा के बैठो।"});

        shayaris.add(new String[]{"😏 Silent Killer", "हम आवाज़ नहीं करते, असर करते हैं,\nलोग हमें देखकर खुद समझ जाते हैं।"});

        shayaris.add(new String[]{"💪 Never Settle", "जो हमारे खिलाफ बोलते हैं,\nवो खुद अपनी जगह खोज रहे होते हैं।"});

        shayaris.add(new String[]{"🔥 Premium Style", "हमारा अंदाज़ सबको याद रहता है,\nक्योंकि हम भीड़ में नहीं, भीड़ हमसे है।"});

        shayaris.add(new String[]{"👊 Alpha Mode", "हमसे लड़ने से पहले mirror में देख लेना,\nकहीं खुद से न हार जाओ।"});

        shayaris.add(new String[]{"😈 Dangerous Mind", "हमारे जैसे बनने की सोच मत रखना,\nक्योंकि copy original नहीं बन सकती।"});

        shayaris.add(new String[]{"💥 Unbeatable", "हमारी vibes अलग हैं,\nजो समझ गया वो हमारे जैसा बन गया।"});

        shayaris.add(new String[]{"🔥 Master Move", "हम वो नहीं जो भीड़ के साथ चलें,\nहम वो हैं जिनके पीछे भीड़ चलती है।"});

        shayaris.add(new String[]{"👑 Bold Step", "कौन कहता है हम attitude दिखाते हैं,\nहम तो बस reality जीते हैं।"});

        shayaris.add(new String[]{"😎 Smart King", "हमारी हर बात में fire है,\nक्योंकि हम born higher हैं।"});

        shayaris.add(new String[]{"🔥 No Comparison", "हमसे तुलना करने की कोशिश मत करना,\nहम unique हैं, duplicate नहीं।"});

        shayaris.add(new String[]{"💪 Iron Man", "हम हारते नहीं, सिखते हैं,\nफिर उठकर और बड़ा काम करते हैं।"});

        shayaris.add(new String[]{"👑 High Value", "हमारी कीमत सबको पता नहीं,\nक्योंकि हम rare edition हैं।"});

        shayaris.add(new String[]{"🔥 On Top", "हम वहाँ नहीं जाते जहाँ respect कम हो,\nहम वहाँ जाते हैं जहाँ level high हो।"});

        shayaris.add(new String[]{"😈 No Mercy", "हमसे बात प्यार से करो,\nवरना जवाब attitude में मिलेगा।"});
        shayaris.add(new String[]{"😈 Gangster Vibes", "हमारा style अलग है, हमारे rule अलग हैं,\nलोग नाम से नहीं, डर से पहचानते हैं।"});

        shayaris.add(new String[]{"💣 Mafia Mood", "हम वो नहीं जो भीड़ में खो जाएँ,\nहम वो हैं जिनके आने से भीड़ हट जाए।"});

        shayaris.add(new String[]{"🔥 Underworld Swag", "कहते हैं भगवान सबका मालिक है,\nपर इस शहर में नाम हमारा चलता है।"});

        shayaris.add(new String[]{"👑 Don Entry", "हमारे दुश्मन सोचते रहते हैं कैसे गिराएँ,\nऔर हम हर बार level बढ़ाते जाते हैं।"});

        shayaris.add(new String[]{"😎 Bullet King", "हमारी बातों में दम है,\nइसलिए तो पूरा शहर हमसे डरता है।"});

        shayaris.add(new String[]{"💥 Fear Factor", "हमारे रास्ते में आने वालों का यही अंजाम होता है,\nनाम मिट जाता है और कहानी बन जाती है।"});

        shayaris.add(new String[]{"😈 Dangerous Don", "हम किसी से नफरत नहीं करते,\nबस जिस दिन नजर उठी, खेल खत्म।"});

        shayaris.add(new String[]{"🔥 Mafia Attitude", "हमारी खामोशी ही हमारी चेतावनी है,\nलोग डर जाते हैं इससे पहले कि हम बोले।"});

        shayaris.add(new String[]{"👊 Boss Move", "हम वो player हैं जो rule नहीं follow करते,\nrule हम बनाते हैं।"});

        shayaris.add(new String[]{"💣 Full Power", "हमारा अंदाज़ ही हमारी पहचान है,\nलोग face नहीं, नाम से कांपते हैं।"});

        shayaris.add(new String[]{"😎 Street King", "ज़िंदगी में डर सिर्फ भगवान से है,\nबाकी दुनिया तो नाम से डरती है।"});

        shayaris.add(new String[]{"🔥 Gangsta Blood", "हमारा swag कोई fashion नहीं,\nएक attitude है जो खून में चलता है।"});

        shayaris.add(new String[]{"👑 Real Don", "कहते हैं बदनाम होना बुरा है,\nपर हमारे लिए यही तो fame है।"});

        shayaris.add(new String[]{"💥 Legend Mode", "हमारी entry ही story बदल देती है,\nलोग सोचते रह जाते हैं – ये कौन था?"});

        shayaris.add(new String[]{"😈 Black Suit", "हम वहाँ जाते हैं जहाँ डर खत्म होता है,\nक्योंकि हम डर नहीं, डराने वाले हैं।"});

        shayaris.add(new String[]{"🔥 Silent Don", "हम मुस्कुराकर भी warning दे देते हैं,\nलोग हँसते-हँसते serious हो जाते हैं।"});

        shayaris.add(new String[]{"👊 Rough Rule", "हमसे भिड़ने की सोच भी मत रखना,\nक्योंकि हम mind से खेलते हैं, ताक़त से नहीं।"});

        shayaris.add(new String[]{"💣 Royal Criminal", "हमारा style इतना dangerous है,\nकि लोग हमें देखकर खुद बदल जाते हैं।"});

        shayaris.add(new String[]{"😎 Mafia Talk", "हमारे साथ रहोगे तो rule बदल देंगे,\nखिलाफ रहोगे तो game खत्म कर देंगे।"});

        shayaris.add(new String[]{"🔥 Gang King", "हम वो नाम हैं जो trend नहीं करते,\ntrend हमारे नाम से बनते हैं।"});

        shayaris.add(new String[]{"👑 Sharp Shooter", "हमारे इशारों पर दुनिया झुकती है,\nक्योंकि हम इज़्जत नहीं, असर छोड़ते हैं।"});

        shayaris.add(new String[]{"💥 Ruthless Mode", "हमारा style cool है, पर rules brutal हैं,\nहम बोलते कम, करते ज़्यादा हैं।"});

        shayaris.add(new String[]{"😈 Dark Vibes", "हमारा रास्ता सीधा है,\nजो सामने आया वो गिर गया।"});

        shayaris.add(new String[]{"🔥 Royal Mafia", "हम नाम से नहीं, fame से जाने जाते हैं,\nक्योंकि हम वो हैं जो silence से जीत जाते हैं।"});

        shayaris.add(new String[]{"👊 Hard Hit", "हमारी सोच bullet जैसी है,\nसीधी लगती है, सीधी पार करती है।"});

        shayaris.add(new String[]{"💣 Don Style", "हमारे खिलाफ planning मत करना,\nहमारा timing खुद भगवान decide करता है।"});

        shayaris.add(new String[]{"😎 Power House", "हमारे move slow हैं,\nपर impact एकदम explosive होता है।"});

        shayaris.add(new String[]{"🔥 Brutal Legend", "हम वो शख्स हैं जो किसी के साथ नहीं चलते,\nलोग हमारे साथ चलने की सोचते हैं।"});

        shayaris.add(new String[]{"👑 Gang Rule", "हम किसी से बदला नहीं लेते,\nहम तो पूरा game बदल देते हैं।"});

        shayaris.add(new String[]{"💥 Attitude Mafia", "हमारे style की copy नहीं बन सकती,\nक्योंकि हम limit से बाहर जीते हैं।"});

        shayaris.add(new String[]{"😈 Cold Killer", "हम बात कम, असर ज़्यादा करते हैं,\nहमारे silence में भी roar होता है।"});

        shayaris.add(new String[]{"🔥 King Of Kings", "हमारा level वहाँ से शुरू होता है,\nजहाँ दूसरों का खत्म होता है।"});

        shayaris.add(new String[]{"👊 Mafia Legend", "हमने इज़्जत नहीं, डर कमाया है,\nऔर वो हर किसी के बस की बात नहीं।"});

        shayaris.add(new String[]{"💣 Full Control", "हमारे पास power नहीं, control है,\nजो सबके पास नहीं होता।"});

        shayaris.add(new String[]{"😎 Thug Life", "हम वो हैं जो ख़ामोशी से आते हैं,\nऔर तूफ़ान छोड़ जाते हैं।"});

        shayaris.add(new String[]{"🔥 Don’t Mess", "हमारे खिलाफ चलने वाला खुद ही रास्ता खो देता है।"});

        shayaris.add(new String[]{"👑 Fear Maker", "हम डर नहीं पैदा करते,\nहम तो डर की परिभाषा हैं।"});

        shayaris.add(new String[]{"💥 Silent Boss", "हम चिल्लाते नहीं, काम ऐसा करते हैं कि गूंज उठता है।"});

        shayaris.add(new String[]{"😈 Alpha Don", "हम वो कहानी हैं जो सुनी नहीं जाती,\nबल्कि महसूस की जाती है।"});

        shayaris.add(new String[]{"🔥 Heavy Dialogue", "हमारा नाम इतना भारी है,\nकि लोग बोलते वक्त डरते हैं।"});

        shayaris.add(new String[]{"👊 Game Over", "हम वो हैं जो हार को भी जीत में बदल देते हैं।"});

        shayaris.add(new String[]{"💣 No Mercy Zone", "हमारे सामने आने से पहले सोच लेना,\nक्योंकि हम warning नहीं देते।"});

        shayaris.add(new String[]{"😎 Big Boss", "हमारे फैसले किसी को समझ नहीं आते,\nक्योंकि हम level पर नहीं, rule पर चलते हैं।"});

        shayaris.add(new String[]{"🔥 Gang Power", "हमारी entry ही काफी है,\nलोगों का confidence हिलाने के लिए।"});

        shayaris.add(new String[]{"👑 Fearless Legend", "हम वो नाम हैं जो वक़्त के साथ नहीं,\nवक़्त को अपने साथ बदलते हैं।"});

        shayaris.add(new String[]{"💥 Mafia Soul", "हम वो आग हैं जो कभी बुझती नहीं,\nबस shape बदलती है।"});

        shayaris.add(new String[]{"😈 Don Attitude", "हम किसी की जगह नहीं लेते,\nहम वहाँ खड़े होते हैं जहाँ कोई पहुँच नहीं सकता।"});

        shayaris.add(new String[]{"🔥 Street Don", "हमारे style को define करना मुश्किल है,\nक्योंकि हम खुद ही एक brand हैं।"});
        shayaris.add(new String[]{"👑 Mafia King", "हम वो बादशाह हैं जो ताज नहीं रखते,\nपर नाम सुनते ही सब झुक जाते हैं।"});

        shayaris.add(new String[]{"😈 Dangerous Mindset", "हमारे plan नहीं, चालें famous हैं,\nक्योंकि हम जीत के लिए नहीं, रुतबे के लिए खेलते हैं।"});

        shayaris.add(new String[]{"🔥 Royal Killer", "हम वो नहीं जो डर से पीछे हट जाएँ,\nहम वो हैं जो डर को पीछे छोड़ दें।"});

        shayaris.add(new String[]{"💣 Street Don", "हमारी हर entry breaking news बन जाती है,\nक्योंकि हम rule नहीं, trend बनाते हैं।"});

        shayaris.add(new String[]{"😎 Boss Talk", "हमारे सामने बोलने से पहले लोग सोचते हैं,\nकहीं ज़्यादा बोलकर future न बदल जाए।"});

        shayaris.add(new String[]{"👊 Raw Power", "हमारी नज़र ही काफी है,\nलोग दिल से डर जाते हैं।"});

        shayaris.add(new String[]{"🔥 Royal Don", "हमारा Attitude आग नहीं, लावा है,\nजो भी पास आएगा, पिघल जाएगा।"});

        shayaris.add(new String[]{"💥 Legend Don", "हम वो हैं जो अपनी कहानी खुद लिखते हैं,\nऔर दूसरों की मिटा देते हैं।"});

        shayaris.add(new String[]{"😈 Cold Blooded", "हमारा style cool है पर moves cold हैं,\nलोग सोचते हैं दोस्त हैं, पर हम goal हैं।"});

        shayaris.add(new String[]{"🔥 Silent Power", "हम दिखते शांत हैं पर अंदर से तूफ़ान हैं,\nलोग सामने मुस्कुराते हैं, पीछे डरते हैं।"});

        shayaris.add(new String[]{"👑 Don Life", "हमारा level अलग है,\nलोग comparison करके खुद छोटे लगते हैं।"});

        shayaris.add(new String[]{"💣 Brutal King", "हमसे मत भिड़, तेरे जैसे सौ देखे हैं,\nहम वो हैं जो गिरकर भी खड़े रहते हैं।"});

        shayaris.add(new String[]{"😎 Killer King", "हमारी ख़ामोशी भी एक chapter है,\nजो हर किसी को पढ़ने की हिम्मत नहीं होती।"});

        shayaris.add(new String[]{"🔥 Real Boss", "हमारे rule simple हैं,\nया तो साथ चलो या रास्ता छोड़ दो।"});

        shayaris.add(new String[]{"💥 Alpha Mode", "हमसे पंगा वही ले जो खुद का अंत देखना चाहता हो।"});

        shayaris.add(new String[]{"😈 Wild Don", "हमारी नजरें कमाल करती हैं,\nलोग डरते हैं इससे पहले कि बात करे।"});

        shayaris.add(new String[]{"👑 King of City", "हमारे शहर में respect पैसे से नहीं,\nनाम से मिलती है।"});

        shayaris.add(new String[]{"💣 Mafia Spirit", "हमारा rule clear है –\nजो loyalty देगा, वही royalty पाएगा।"});

        shayaris.add(new String[]{"🔥 No Rules", "हम rule तोड़ते नहीं,\nrule हमारे सामने झुकते हैं।"});

        shayaris.add(new String[]{"😎 Street Legend", "हम वहाँ खड़े होते हैं जहाँ crowd नहीं,\nclass होती है।"});

        shayaris.add(new String[]{"💥 Savage Don", "हमारे पास time नहीं insult करने का,\nहम तो ignore से game खत्म कर देते हैं।"});

        shayaris.add(new String[]{"😈 Ruthless", "हमारे खिलाफ खड़े होने से पहले,\nअपनी ताक़त नाप लेना बेहतर है।"});

        shayaris.add(new String[]{"🔥 Mafia Face", "हमारे साथ रहोगे तो shine करोगे,\nखिलाफ रहोगे तो decline करोगे।"});

        shayaris.add(new String[]{"👊 Rough King", "हम हार से नहीं डरते,\nक्योंकि हर हार हमें next win के लिए तैयार करती है।"});

        shayaris.add(new String[]{"💣 Don Rule", "हमारे बारे में सोचते रहना,\nक्योंकि हम तुम्हारे topic बन चुके हैं।"});

        shayaris.add(new String[]{"😎 Gang Legend", "हम trend follow नहीं करते,\ntrend हमारे नाम से चलता है।"});

        shayaris.add(new String[]{"🔥 Killer Attitude", "हमारी सोच अलग और dangerous है,\nक्योंकि हम भीड़ में नहीं, अकेले चलते हैं।"});

        shayaris.add(new String[]{"👑 Fearless Mind", "हम वहाँ खड़े होते हैं जहाँ डर खत्म होता है,\nक्योंकि हम risk से खेलते हैं।"});

        shayaris.add(new String[]{"💥 Royal Don", "हमारे खिलाफ बोलने वाले खुद मिट जाते हैं,\nक्योंकि हम जवाब नहीं, सबक देते हैं।"});

        shayaris.add(new String[]{"😈 Black Blood", "हमारा DNA ही different है,\ndanger हमारा middle name है।"});

        shayaris.add(new String[]{"🔥 Alpha Boss", "हम वो हैं जो हार नहीं मानते,\nबस वक्त आने का इंतजार करते हैं।"});

        shayaris.add(new String[]{"💣 Mafia Legend", "हमारा नाम सुनकर लोगों की speed कम हो जाती है।"});

        shayaris.add(new String[]{"😎 Royal Soul", "हम बातों से नहीं, नज़रों से जवाब देते हैं।"});

        shayaris.add(new String[]{"👑 Crown Holder", "हमारे पास ताज नहीं, attitude है,\nजो ताज से बड़ा है।"});

        shayaris.add(new String[]{"🔥 Savage King", "हमारी entry से पहले ही लोग nervous हो जाते हैं।"});

        shayaris.add(new String[]{"💥 Don Talk", "हमारे हर step में style है,\nक्योंकि हम born wild हैं।"});

        shayaris.add(new String[]{"😈 Game Finisher", "हमारे साथ game खेलने की गलती मत करना,\nहम last move से game खत्म कर देते हैं।"});

        shayaris.add(new String[]{"👊 Power Don", "हमारी खामोशी को कमजोरी मत समझ,\nहम तब बोलते हैं जब game पलटना हो।"});

        shayaris.add(new String[]{"💣 Mafia Bloodline", "हमारी family नहीं, legacy चलती है।"});

        shayaris.add(new String[]{"😎 Hard Attitude", "हम वहाँ बात नहीं करते जहाँ value कम हो।"});

        shayaris.add(new String[]{"🔥 Rule Maker", "हमारे लिए law वही है जो हम बोल दें।"});

        shayaris.add(new String[]{"👑 Don Forever", "हम वो हैं जो history में नहीं,\nlegend में लिखे जाते हैं।"});

        shayaris.add(new String[]{"💥 Savage Life", "हमारा time आएगा नहीं,\nहम खुद time लाएंगे।"});

        shayaris.add(new String[]{"😈 Fearless Fire", "हम डरते नहीं, डर दिखाते हैं।"});

        shayaris.add(new String[]{"🔥 City Don", "हमारे नाम से नहीं, shadow से लोग डरते हैं।"});

        shayaris.add(new String[]{"💣 Unstoppable King", "हम वो हैं जो गिरकर भी उठ जाते हैं,\nऔर उठकर दुनिया हिला देते हैं।"});

        shayaris.add(new String[]{"😎 Real Thug", "हमारी ज़िंदगी किसी movie से कम नहीं,\nहर दिन action होता है।"});

        shayaris.add(new String[]{"👑 Last Word", "हम बोलते नहीं, फैसला करते हैं।"});
        shayaris.add(new String[]{"👑 Mafia Emperor", "हमारे आगे किसी का rule नहीं चलता,\nहमारे नाम से ही लोगों का game पलटता है।"});

        shayaris.add(new String[]{"🔥 Street Empire", "हम वो हैं जो silence से empire बनाते हैं,\nऔर crowd से distance रखते हैं।"});

        shayaris.add(new String[]{"💣 Ruthless Don", "हमारी चाल समझने की कोशिश मत कर,\nहम वो हैं जो game ही बदल देते हैं।"});

        shayaris.add(new String[]{"😈 No Fear Mode", "हमसे टकराने से पहले सोच लेना,\nहम जीतते नहीं, मिटा देते हैं।"});

        shayaris.add(new String[]{"👊 Royal Gang", "हमारी entry scene नहीं,\nपूरा chapter बदल देती है।"});

        shayaris.add(new String[]{"💥 Dangerous King", "हम वो हैं जिनसे मिलने से पहले लोग खुद को strong बनाते हैं।"});

        shayaris.add(new String[]{"😎 Cold Mafia", "हमारे decision hard नहीं होते,\nबस लोगों के लिए shock होते हैं।"});

        shayaris.add(new String[]{"🔥 Unbeatable Don", "हम कभी पीछे नहीं हटते,\nहम तो वो हैं जो risk में मज़ा ढूँढते हैं।"});

        shayaris.add(new String[]{"💣 Alpha Blood", "हमारे अंदर का gangster कभी retire नहीं होता।"});

        shayaris.add(new String[]{"👑 Victory King", "हम हार मानना नहीं जानते,\nक्योंकि हमारी veins में जीत बहती है।"});

        shayaris.add(new String[]{"😈 Savage Line", "हमारा style bold है और बातों में gold है।"});

        shayaris.add(new String[]{"🔥 Hard Level", "हम वहाँ shine करते हैं जहाँ बाकी लोग fail हो जाते हैं।"});

        shayaris.add(new String[]{"💥 Power Don", "हमारी vibe इतनी heavy है,\nकि कमजोर लोग सह नहीं पाते।"});

        shayaris.add(new String[]{"👊 Real Legend", "हमारे बारे में सोचने से पहले mirror देख लेना,\nकहीं खुद पर doubt न हो जाए।"});

        shayaris.add(new String[]{"😎 Gang Crown", "हमारा नाम वो chapter है,\nजिसे हर कोई पढ़ना चाहता है पर लिख नहीं पाता।"});

        shayaris.add(new String[]{"💣 Royal Bloodline", "हमारा style inherited नहीं,\nearned है भाई earned।"});

        shayaris.add(new String[]{"🔥 Pure Don Energy", "हमारी हँसी भी warning है,\nक्योंकि हम fun नहीं, fire हैं।"});

        shayaris.add(new String[]{"👑 Rule Book", "हमारे rule simple हैं —\nloyal रहो, royal रहो।"});

        shayaris.add(new String[]{"💥 Lion Mode", "हम जंगल के king हैं,\ncrowd में नहीं, throne पर बैठते हैं।"});

        shayaris.add(new String[]{"😈 Silent King", "हम बोलते नहीं, नजरों से game खेलते हैं।"});

        shayaris.add(new String[]{"🔥 Iron Blood", "हमारे अंदर वो जुनून है जो हर fall को flight बना देता है।"});

        shayaris.add(new String[]{"👊 Mafia Crown", "हमारे पास fame नहीं, legacy है,\nऔर वो खरीदी नहीं जाती।"});

        shayaris.add(new String[]{"💣 Big Player", "हम rule नहीं follow करते,\nrule हमारे नाम पर rewrite होते हैं।"});

        shayaris.add(new String[]{"😎 Dangerous Look", "हमारी नज़रें किसी radar से कम नहीं,\nजो देख लिया, वो target हो गया।"});

        shayaris.add(new String[]{"🔥 Full Control", "हम किसी से लड़ते नहीं,\nहम तो लड़ाई का end point हैं।"});

        shayaris.add(new String[]{"💥 Alpha Bloodline", "हमारा DNA ही bold है,\nइसलिए हम भीड़ में नहीं, ऊपर खड़े हैं।"});

        shayaris.add(new String[]{"👑 Mafia Star", "हमारी कहानी छोटी नहीं,\nlegend बन चुकी है।"});

        shayaris.add(new String[]{"😈 Gang Rule", "हमारी vibe cool है पर power brutal है।"});

        shayaris.add(new String[]{"🔥 Red Smoke", "हमारी हर move एक धमाका है,\nलोग पहले सोचते हैं, फिर डरते हैं।"});

        shayaris.add(new String[]{"💣 Godfather Mode", "हम वो नहीं जो हाथ फैलाएँ,\nहम वो हैं जिनसे लोग हाथ मिलाना चाहते हैं।"});

        shayaris.add(new String[]{"😎 Street Boss", "हमारे खिलाफ बोलने वाले,\nहमारे नाम से अपनी reach बढ़ाते हैं।"});

        shayaris.add(new String[]{"🔥 Shadow Don", "हमारे पीछे भीड़ नहीं,\nlegend चलते हैं।"});

        shayaris.add(new String[]{"👑 King Attitude", "हम हर जीत के बाद मुस्कुराते नहीं,\nक्योंकि हमारे लिए जीत normal है।"});

        shayaris.add(new String[]{"💥 Unmatchable", "हमारे जैसा बनने के लिए भी हिम्मत चाहिए।"});

        shayaris.add(new String[]{"😈 Bold Blood", "हमारा swag किसी से compare नहीं होता,\nक्योंकि हम खुद scale हैं।"});

        shayaris.add(new String[]{"🔥 Royal Code", "हमारे rule timeless हैं,\nवक़्त भी हमारे सामने झुक जाता है।"});

        shayaris.add(new String[]{"💣 Gunshot Words", "हमारी हर बात गोली की तरह लगती है,\nसीधी, सटीक और दर्दनाक।"});

        shayaris.add(new String[]{"👊 Ruthless King", "हम बदला नहीं लेते,\nहम तो पूरा chapter delete कर देते हैं।"});

        shayaris.add(new String[]{"😎 Urban Don", "हम वो trend हैं जो हर season में viral रहता है।"});

        shayaris.add(new String[]{"🔥 Blood Royalty", "हमारे अंदर gangster नहीं,\nएक born king बसता है।"});

        shayaris.add(new String[]{"💥 Respect Only", "हम fame नहीं, respect earn करते हैं।"});

        shayaris.add(new String[]{"👑 Savage Mafia", "हमारा silence भी इतना loud है,\nकि लोग उसकी sound महसूस करते हैं।"});

        shayaris.add(new String[]{"😈 Full Authority", "हम permission नहीं लेते,\nहम announcement करते हैं।"});

        shayaris.add(new String[]{"🔥 Fire Zone", "हमसे भिड़ना खुद को खत्म करने के बराबर है।"});

        shayaris.add(new String[]{"💣 Don Empire", "हमारा rule खत्म नहीं होगा,\nक्योंकि हमारी legacy अमर है।"});

        shayaris.add(new String[]{"😎 Street King", "हमारे नाम से ही vibe बदल जाती है।"});

        shayaris.add(new String[]{"👊 Gang Pride", "हम वहाँ shine करते हैं जहाँ दूसरों की हिम्मत खत्म होती है।"});

        shayaris.add(new String[]{"🔥 Victory Blood", "हम वो हैं जो हारे हुए खेल को जीत में बदल देते हैं।"});

        shayaris.add(new String[]{"💥 Mafia Universe", "हमारी सोच इतनी बड़ी है,\nकि भगवान भी impressed हो जाए।"});
        shayaris.add(new String[]{"👑 Royal King", "हम वहाँ shine करते हैं जहाँ बाकी लोग fade हो जाते हैं,\nक्योंकि हमारा level भीड़ से नहीं, खुद से तय होता है।"});

        shayaris.add(new String[]{"🔥 Born Leader", "हमारी पहचान किसी crowd से नहीं,\nहमारा नाम खुद एक brand बन चुका है।"});

        shayaris.add(new String[]{"💥 Luxury Life", "हम गरीबों की तरह सपने नहीं देखते,\nहम तो अपने सपनों को हकीकत में जीते हैं।"});

        shayaris.add(new String[]{"😎 Attitude Boss", "हमारा swag time से नहीं, class से चलता है,\nक्योंकि हम rule बनाते हैं, follow नहीं करते।"});

        shayaris.add(new String[]{"💣 Dangerous Soul", "हमसे लड़ना आसान नहीं,\nक्योंकि हम जीतते नहीं, मिटा देते हैं।"});

        shayaris.add(new String[]{"👊 Fearless King", "हम वो हैं जो गिरकर भी उठते हैं,\nऔर उठकर rule करते हैं।"});

        shayaris.add(new String[]{"🔥 Alpha Game", "हमारा level ऐसा है,\nकि लोगों को हमसे मिलकर खुद पर doubt हो जाता है।"});

        shayaris.add(new String[]{"💥 Bold & Royal", "हमारे कपड़ों से नहीं,\nहमारे confidence से पहचान होती है।"});

        shayaris.add(new String[]{"😈 Don Attitude", "हमारे पास वो power है,\nजो लोगों को नजरों से ही झुका देती है।"});

        shayaris.add(new String[]{"👑 King Of Hearts", "हम प्यार भी class से करते हैं,\nऔर नफ़रत भी इज़्ज़त से।"});

        shayaris.add(new String[]{"🔥 Street Don", "हमारी vibe ऐसी है,\nकि weak hearts वाले लोग पास नहीं टिकते।"});

        shayaris.add(new String[]{"💣 Silent Killer", "हम आवाज़ नहीं उठाते,\nहमारे काम ही बोलते हैं।"});

        shayaris.add(new String[]{"😎 Mafia Style", "हम किसी के पीछे नहीं भागते,\nजो हमारे लायक होगा, खुद आ जाएगा।"});

        shayaris.add(new String[]{"💥 Unstoppable", "हमारे रास्ते में जो भी आया,\nया तो बदल गया या हट गया।"});

        shayaris.add(new String[]{"👑 Rule Maker", "हम trend follow नहीं करते,\nहम trend set करते हैं।"});

        shayaris.add(new String[]{"🔥 Power Play", "हमारी thinking इतनी rare है,\nकि लोग उसे समझने में ही हार मान लेते हैं।"});

        shayaris.add(new String[]{"💣 Killer Vibes", "हमारे enemies भी secretly admire करते हैं,\nक्योंकि हम same नहीं, unique हैं।"});

        shayaris.add(new String[]{"😎 Gangster Blood", "हम वो हैं जिनसे लोग inspire होते हैं,\nऔर डरते भी हैं।"});

        shayaris.add(new String[]{"👊 Royal Legacy", "हमारा नाम छोटी बातों में नहीं आता,\nक्योंकि हम छोटी बातें करते ही नहीं।"});

        shayaris.add(new String[]{"🔥 Boss Mode", "हमसे बेहतर कोई नहीं,\nक्योंकि हम खुद competition हैं।"});

        shayaris.add(new String[]{"💥 Savage Rule", "हमारा attitude इतना royal है,\nकि time भी हमारे लिए झुकता है।"});

        shayaris.add(new String[]{"😈 Fear Proof", "हम डरते नहीं, डर पैदा करते हैं,\nक्योंकि हम born leader हैं।"});

        shayaris.add(new String[]{"👑 Hustle King", "हमने success किसी shortcut से नहीं,\nखून-पसीने से हासिल की है।"});

        shayaris.add(new String[]{"🔥 Alpha Mindset", "हमारा focus इतना sharp है,\nकि goal खुद चलकर पास आ जाता है।"});

        shayaris.add(new String[]{"💣 No Limits", "हमारा level कोई measure नहीं कर सकता,\nक्योंकि हम rules के बाहर चलते हैं।"});

        shayaris.add(new String[]{"😎 Stylish Don", "हम charm नहीं दिखाते,\nहम vibe से impress करते हैं।"});

        shayaris.add(new String[]{"💥 Born To Rule", "हमारे लिए हार एक option नहीं,\nक्योंकि हम winner पैदा हुए हैं।"});

        shayaris.add(new String[]{"👊 Unbeatable Soul", "हम तब तक नहीं रुकते,\nजब तक goal को legend नहीं बना देते।"});

        shayaris.add(new String[]{"🔥 Game Changer", "हम trend नहीं, revolution हैं,\nलोग हमारे जैसे बनने का सपना देखते हैं।"});

        shayaris.add(new String[]{"💣 Silent Don", "हम भीड़ में नहीं मिलते,\nहमारी पहचान दूर से होती है।"});

        shayaris.add(new String[]{"😈 King Blood", "हमारे पास power नहीं,\nहम खुद power हैं।"});

        shayaris.add(new String[]{"👑 Royalty Mode", "हमारा style ऐसा है,\nकि लोग copy करते हैं और fail हो जाते हैं।"});

        shayaris.add(new String[]{"🔥 Self Made King", "हम वो हैं जिन्होंने zero से empire खड़ा किया।"});

        shayaris.add(new String[]{"💥 Dangerous Attitude", "हमारी सोच bulletproof है,\nक्योंकि हमने डरना सीखा ही नहीं।"});

        shayaris.add(new String[]{"😎 Premium Swag", "हमारा standard इतना high है,\nकि लोग पहुँच नहीं पाते।"});

        shayaris.add(new String[]{"👊 Rule Breaker", "हम वो हैं जो impossible को routine बना देते हैं।"});

        shayaris.add(new String[]{"💣 Big Boss", "हमारी success की आवाज़ दूर तक जाती है,\nऔर haters को सुनाई भी देती है।"});

        shayaris.add(new String[]{"🔥 Crown Holder", "हम राजा नहीं, खुद राज हैं।"});

        shayaris.add(new String[]{"😈 Mafia Legend", "हम वहाँ shine करते हैं,\nजहाँ दूसरे survive भी नहीं कर पाते।"});

        shayaris.add(new String[]{"👑 Iron Heart", "हमारे पास ego नहीं, self-respect है।"});

        shayaris.add(new String[]{"💥 Street King", "हम classy भी हैं और dangerous भी,\ncombination rare है boss!"});

        shayaris.add(new String[]{"🔥 High Voltage", "हम वो हैं जो darkness में भी चमकते हैं।"});

        shayaris.add(new String[]{"💣 Focused Mind", "हमारा concentration इतना deep है,\nकि distractions खुद disappear हो जाते हैं।"});

        shayaris.add(new String[]{"😎 Limitless Don", "हम किसी के नीचे नहीं,\nहम अपनी दुनिया के king हैं।"});

        shayaris.add(new String[]{"👊 Billionaire Mindset", "हम छोटी सोच वालों के बीच नहीं रहते,\nहमारा circle भी royal है।"});

        shayaris.add(new String[]{"💥 Lion Hearted", "हमारी हिम्मत ocean की तरह है,\nजितना deep जाओगे, उतना डरोगे।"});

        shayaris.add(new String[]{"🔥 Alpha Bloodline", "हमारे अंदर fire नहीं,\nपूरा volcano बसता है।"});

        shayaris.add(new String[]{"👑 Crowned Don", "हमारी नज़र में हर risk एक opportunity होती है।"});

        shayaris.add(new String[]{"💣 Rule Of One", "हम एक ही हैं, और हमसे better कोई नहीं।"});
        shayaris.add(new String[]{"😈 Savage Soul", "हम वहाँ खड़े नहीं होते जहाँ भीड़ होती है,\nहम जहाँ खड़े होते हैं, वहीं से भीड़ शुरू होती है।"});

        shayaris.add(new String[]{"👑 Mafia Mindset", "हमसे जलने वाले भी हमारी तरह बनने का सपना देखते हैं,\nपर हम जैसी हिम्मत हर किसी में नहीं होती।"});

        shayaris.add(new String[]{"🔥 Killer Vibe", "हम attitude दिखाते नहीं,\nलोग खुद महसूस कर लेते हैं।"});

        shayaris.add(new String[]{"💣 Silent Don", "हम चिल्लाकर नहीं बताते कि हम कौन हैं,\nहमारा सन्नाटा ही काफी है डराने को।"});

        shayaris.add(new String[]{"😎 Royal Game", "हमारा style अलग है भाई,\nलोग देखकर सोचते हैं — ये बंदा चलता नहीं, तैरता है! 😏"});

        shayaris.add(new String[]{"👊 Gang Code", "हमारे rules simple हैं –\nजिसने आँख दिखाई, उसे नीचे देखना सिखा देंगे।"});

        shayaris.add(new String[]{"🔥 Alpha King", "हम वो नहीं जो भीड़ में खो जाएँ,\nहम वो हैं जिनसे भीड़ बनती है।"});

        shayaris.add(new String[]{"💀 Street Legend", "नाम सुनकर लोग हँसते हैं,\nऔर मिलकर डर जाते हैं।"});

        shayaris.add(new String[]{"😈 Ruthless Don", "हमसे लड़ने की सोचो भी मत,\nक्योंकि हारना तुम्हारी किस्मत में लिखा है।"});

        shayaris.add(new String[]{"👑 Game Changer", "हमारे entry लेने से पहले ही माहौल गरम हो जाता है,\nक्योंकि लोग जानते हैं – अब fire आने वाला है।"});

        shayaris.add(new String[]{"🔥 Born Savage", "हमारी ज़िंदगी किसी movie से कम नहीं,\nहर scene में twist और हर ending royal होती है।"});

        shayaris.add(new String[]{"💣 Iron Blood", "हमसे जलने वाले खुद को cool समझते हैं,\nपर वो सिर्फ हमारे dust के बराबर हैं।"});

        shayaris.add(new String[]{"😎 No Mercy", "हम revenge नहीं लेते भाई,\nहम तो example सेट करते हैं।"});

        shayaris.add(new String[]{"👊 Heartless King", "दिल में दया है, पर limits तक,\nउसके बाद game over – cold & calm!"});

        shayaris.add(new String[]{"🔥 Fearless Life", "हम वो नहीं जो chance का wait करें,\nहम तो वो हैं जो chance बना देते हैं।"});

        shayaris.add(new String[]{"💀 Savage Rule", "हमारे words ही bullet हैं,\nजो दिल नहीं, दिमाग में लगते हैं।"});

        shayaris.add(new String[]{"😈 Dark Royalty", "हम खुद चलना पसंद करते हैं,\nक्योंकि किसी के नीचे shine नहीं करते।"});

        shayaris.add(new String[]{"💣 Boss Moves", "हमारे move समझने के लिए logic नहीं, guts चाहिए।"});

        shayaris.add(new String[]{"🔥 Crowned Alpha", "हम trend follow नहीं करते,\nहम trend को viral बना देते हैं।"});

        shayaris.add(new String[]{"👑 Deadly Mind", "हमारी आँखों में डर नहीं,\nसिर्फ plans लिखे होते हैं!"});
        shayaris.add(new String[]{"👑 Mafia Rule", "हमारा नाम सुनते ही लोगों की रफ्तार धीमी हो जाती है,\nक्योंकि vibe में आग है, और बातों में धमकी।"});

        shayaris.add(new String[]{"🔥 No Limit Zone", "हम वो नहीं जो मौका ढूंढते हैं,\nहम वो हैं जो मौका बनाते हैं।"});

        shayaris.add(new String[]{"💀 Cold Heart", "दिल को stone बनाया है भाई,\nअब प्यार नहीं, power चलती है।"});

        shayaris.add(new String[]{"😈 Savage King", "हमसे पंगा लेने से पहले सोच लेना,\nक्योंकि हम reaction नहीं, destruction देते हैं।"});

        shayaris.add(new String[]{"💣 Bullet Line", "हमारी एक line ही काफी है,\nलोगों के ego को तोड़ने के लिए।"});

        shayaris.add(new String[]{"🔥 Ruthless King", "हम वो नहीं जो हर किसी से मिलें,\nहमसे मिलना भी एक award समझो।"});

        shayaris.add(new String[]{"👊 Street Lion", "हम सन्नाटे में जीते हैं,\nपर entry हमारी तूफ़ान जैसी होती है।"});

        shayaris.add(new String[]{"😎 Silent Fire", "हम चुप हैं इसका मतलब कमजोर नहीं,\nहमारी चुप्पी में भी धमाका है।"});

        shayaris.add(new String[]{"💥 Power Play", "हमारी लाइफ में rules नहीं,\nसिर्फ results चलते हैं।"});

        shayaris.add(new String[]{"🔥 Boss Vibe", "हम trend नहीं बनाते,\nहम trend खत्म कर देते हैं।"});

        shayaris.add(new String[]{"💀 Dead Eyes", "हमारी नज़र में डर नहीं,\nबस fire लिखा है।"});

        shayaris.add(new String[]{"👑 King Mode", "हम वहाँ कदम रखते हैं जहाँ दूसरों की सोच भी नहीं पहुँचती।"});

        shayaris.add(new String[]{"💣 Respect Only", "हम respect कमाते हैं,\nattention तो dogs भी पा लेते हैं।"});

        shayaris.add(new String[]{"😈 Royal Gang", "हमारी gang में entry आसान नहीं,\nloyalty ticket है, attitude pass है।"});

        shayaris.add(new String[]{"🔥 Revenge Code", "हम बदला नहीं लेते,\nहम सज़ा ऐसी देते हैं कि याद रह जाए।"});

        shayaris.add(new String[]{"👊 Big Boss", "हम एक बार बोल दें तो वो rule बन जाता है।"});

        shayaris.add(new String[]{"💥 Limitless", "हमारी vibe इतनी rare है,\nकि लोग copy करके भी feel नहीं पा सकते।"});

        shayaris.add(new String[]{"💀 Heartless Don", "दिल से खेलना हमारी आदत नहीं,\nहम दिमाग से game जीतते हैं।"});

        shayaris.add(new String[]{"😎 Killer Mode", "हम classy भी हैं और dangerous भी,\ncombination rare है boss!"});

        shayaris.add(new String[]{"🔥 Alpha Spirit", "हमारा confidence किसी support से नहीं,\nअपने दम से चलता है।"});

        shayaris.add(new String[]{"👑 King Of Streets", "हम जब भी चलते हैं,\nलोग direction बदल लेते हैं।"});

        shayaris.add(new String[]{"💣 Power Line", "हमारी नज़र नीचे नहीं जाती,\nक्योंकि हम born ruler हैं।"});

        shayaris.add(new String[]{"😈 Cold Blooded", "हमारा style अलग है,\nलोग देखकर confuse हो जाते हैं – attitude है या magic!"});

        shayaris.add(new String[]{"💥 Don Entry", "हम entry नहीं लेते,\nहमारा नाम ही काफी है tension देने के लिए।"});

        shayaris.add(new String[]{"🔥 100% Real", "हम copy नहीं करते,\nहम खुद inspiration हैं।"});

        shayaris.add(new String[]{"👊 Savage Icon", "हमारी सोच bullets से भी तेज़ चलती है।"});

        shayaris.add(new String[]{"💀 Ruthless Legend", "हमारा patience हमारी सबसे dangerous weapon है।"});

        shayaris.add(new String[]{"😎 Unstoppable", "हम गिरते नहीं,\nहम गिरकर bounce back करते हैं – double power से।"});

        shayaris.add(new String[]{"🔥 Victory Blood", "हमसे जीतना आसान नहीं,\nक्योंकि हम हार को भी respect करते हैं।"});

        shayaris.add(new String[]{"💣 King Legacy", "हमारा नाम ही brand है,\nऔर हमारा attitude उसका signature।"});
        shayaris.add(new String[]{"👑 King Legacy", "हमारे status से नहीं, silence से लोग डरते हैं,\nक्योंकि जब हम बोलते हैं तो chapter ख़त्म हो जाता है।"});

        shayaris.add(new String[]{"🔥 Money Mindset", "हम पैसों के पीछे नहीं भागते,\nपैसा खुद हमारी thinking से attract होता है।"});

        shayaris.add(new String[]{"💀 Street Code", "हमारा रास्ता सीधा नहीं,\nपर मंज़िल royal है।"});

        shayaris.add(new String[]{"😈 Dark Aura", "हम hero नहीं बनते,\nहम वो villain हैं जिसकी entry पर लोग खड़े हो जाते हैं।"});

        shayaris.add(new String[]{"💣 Power Level", "हमसे लड़ना मतलब अपने luck को challenge देना।"});

        shayaris.add(new String[]{"🔥 Respect Game", "हम respect देते हैं तो लोग legend बन जाते हैं,\nऔर ignore करते हैं तो history।"});

        shayaris.add(new String[]{"👊 Mafia Spirit", "हम वो हैं जो अपने rule खुद लिखते हैं,\nक्योंकि किताबें भी हमसे सीखती हैं।"});

        shayaris.add(new String[]{"💥 Golden Rule", "हमारा swag limited edition है,\nहर किसी के बस की बात नहीं इसे carry करना।"});

        shayaris.add(new String[]{"😎 Boss Blood", "हम timepass नहीं करते,\nहम timeless हैं।"});

        shayaris.add(new String[]{"💀 Fear Factory", "हमारी मौजूदगी ही लोगों की insecurity है।"});

        shayaris.add(new String[]{"🔥 Alpha Hustler", "हम मेहनत कम और असर ज़्यादा छोड़ते हैं।"});

        shayaris.add(new String[]{"👑 Silent Empire", "हम बोलते कम हैं,\nपर हर शब्द में impact होता है।"});

        shayaris.add(new String[]{"💣 No Emotion", "दिल ठंडा है पर दिमाग गर्म,\ndangerous combination भाई!"});

        shayaris.add(new String[]{"😈 Real Gang", "हम loyalty को religion मानते हैं,\nऔर betrayal को gunshot।"});

        shayaris.add(new String[]{"💥 Hustle Mode", "हम late आए हैं,\nपर game हमारा ही होगा।"});

        shayaris.add(new String[]{"🔥 Legacy Line", "नाम छोटा है पर असर बड़ा,\nहम trend नहीं history हैं।"});

        shayaris.add(new String[]{"👊 Dangerous King", "हमारे लिए impossible सिर्फ dictionary में होता है।"});

        shayaris.add(new String[]{"💀 Cold Eyes", "हम लोगों से नहीं, अपने standards से compare करते हैं।"});

        shayaris.add(new String[]{"😎 Mafia Talk", "हमारी thinking इतनी rich है,\nकि अमीर भी गरीब लगते हैं।"});

        shayaris.add(new String[]{"💣 Bullet Vibe", "हम move नहीं करते,\nहम vibe बदल देते हैं।"});

        shayaris.add(new String[]{"🔥 Royal Rage", "हमारा look ही काफी है डर पैदा करने को,\nनाम सुनना तो luxury है।"});

        shayaris.add(new String[]{"👑 Don Legacy", "हम जिनसे मिलते हैं, वो यादों में नहीं,\nhistory में दर्ज हो जाते हैं।"});

        shayaris.add(new String[]{"💥 Killer Mind", "हम strategy ऐसे बनाते हैं,\nकि लोग समझते रह जाते हैं क्या हुआ।"});

        shayaris.add(new String[]{"😈 Fearless Don", "हमारी calmness भी लोगों के लिए warning है।"});

        shayaris.add(new String[]{"💣 No Mercy Mood", "हमसे गलती नहीं होती,\nहम तो result निकालते हैं।"});

        shayaris.add(new String[]{"🔥 Rich Heart", "हम gold नहीं पहनते,\nहमारे words ही चमकते हैं।"});

        shayaris.add(new String[]{"👑 Rule Creator", "हम rule follow नहीं करते,\nrule बनाते हैं और तोड़ते भी खुद हैं।"});

        shayaris.add(new String[]{"💀 Mafia King", "हम charm नहीं दिखाते,\nहम presence से vibe सेट करते हैं।"});

        shayaris.add(new String[]{"😎 Ultimate Boss", "हमारा ego नहीं, self-worth है,\nऔर दोनों में फर्क बहुत बड़ा होता है।"});

        shayaris.add(new String[]{"💣 Unbeatable Legend", "हमारी story में twist नहीं,\nहर line में fire है।"});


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
            startActivity(new Intent(activity_attitude.this, Home_Activity.class));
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
        startActivity(new Intent(activity_attitude.this, Home_Activity.class));
        finish();
    }
}
