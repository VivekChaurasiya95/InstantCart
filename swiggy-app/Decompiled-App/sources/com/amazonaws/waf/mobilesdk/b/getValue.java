package com.amazonaws.waf.mobilesdk.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazonaws.waf.mobilesdk.publicmodel.getApplicationIntegrationURL;
import com.amazonaws.waf.mobilesdk.token.WAFConfiguration;
import com.b.a.getTokenRefreshDelaySec;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public class getValue implements getMetricName {
    private static int $10 = 0;
    private static int $11 = 1;
    private static final Pattern SDKError;
    private static int WAFConfiguration = 1;
    private static int WAFToken = 0;
    private static final String findFromException;
    private static int getApplicationIntegrationURL = 0;
    private static char getMetricName = 0;
    private static int getTokenRefreshDelaySec = 1;
    private static char getValue;
    private static char isTokenNullOrEmpty;
    private static char toString;
    private static final Pattern valueOf;
    private WAFConfiguration e1;
    private Context values;

    static {
        getMaxErrorTokenRefreshDelayMSec();
        Color.green(0);
        ViewConfiguration.getDoubleTapTimeout();
        findFromException = "getValue";
        Object[] objArr = new Object[1];
        a("뤫\u187c霌쬶㻳쓙敖䠼䤖冑搥\u2cf4罝큇赮윿担ꋚ뒯扨⭲欅ޢꍤ", 21 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr);
        valueOf = Pattern.compile(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        a("㼦蜩\ud890ị虦ꨋ듩䀌\uda30\uf197햋楻钡ꮽ", ExpandableListView.getPackedPositionGroup(0L) + 12, objArr2);
        SDKError = Pattern.compile(((String) objArr2[0]).intern());
        int i2 = WAFConfiguration + 13;
        getApplicationIntegrationURL = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 73 / 0;
        }
    }

    public getValue(Context context, WAFConfiguration wAFConfiguration) {
        this.values = context;
        this.e1 = wAFConfiguration;
    }

    private static String SDKError(String str) {
        int i2 = WAFToken + 69;
        getTokenRefreshDelaySec = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (str == null) {
            return null;
        }
        String strReplaceAll = SDKError.matcher(valueOf.matcher(str.trim()).replaceAll("")).replaceAll("");
        if (strReplaceAll.length() <= 64) {
            return strReplaceAll;
        }
        WAFToken = (getTokenRefreshDelaySec + 115) % 128;
        return strReplaceAll.substring(0, 64);
    }

    private static void a(String str, int i2, Object[] objArr) throws Throwable {
        char c2 = 1;
        $11 = ($10 + 1) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        getTokenRefreshDelaySec gettokenrefreshdelaysec = new getTokenRefreshDelaySec();
        int i3 = 2;
        char[] cArr = new char[charArray.length - 2];
        gettokenrefreshdelaysec.valueOf = 2;
        char[] cArr2 = new char[2];
        while (true) {
            int i4 = gettokenrefreshdelaysec.valueOf;
            int i5 = 0;
            if (i4 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i2);
                return;
            }
            $11 = ($10 + 27) % 128;
            cArr2[0] = charArray[i4];
            cArr2[c2] = charArray[i4 + 1];
            int i6 = 58224;
            int i7 = 0;
            while (i7 < 16) {
                $10 = ($11 + 25) % 128;
                char c3 = cArr2[c2];
                char c4 = cArr2[i5];
                char c5 = c2;
                int i8 = (c4 + i6) ^ ((c4 << 4) + ((char) (((long) getValue) ^ (-5852064941011484695L))));
                int i9 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(getMetricName);
                    objArr2[i3] = Integer.valueOf(i9);
                    objArr2[c5] = Integer.valueOf(i8);
                    objArr2[i5] = Integer.valueOf(c3);
                    Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-26776158);
                    Class cls = Integer.TYPE;
                    if (objFindFromException == null) {
                        objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 379 - TextUtils.getCapsMode("", i5, i5), 45 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 439323972, false, "w", new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                    cArr2[c5] = cCharValue;
                    char c6 = cArr2[i5];
                    int i10 = i3;
                    int i11 = i5;
                    int i12 = (cCharValue + i6) ^ ((cCharValue << 4) + ((char) (((long) toString) ^ (-5852064941011484695L))));
                    int i13 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(isTokenNullOrEmpty);
                    objArr3[i10] = Integer.valueOf(i13);
                    objArr3[c5] = Integer.valueOf(i12);
                    objArr3[i11] = Integer.valueOf(c6);
                    Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-26776158);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ExpandableListView.getPackedPositionType(0L), ExpandableListView.getPackedPositionGroup(0L) + 379, 44 - TextUtils.getOffsetAfter("", i11), 439323972, false, "w", new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objFindFromException2).invoke(null, objArr3)).charValue();
                    i6 -= 40503;
                    i7++;
                    c2 = c5;
                    i3 = i10;
                    i5 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char c7 = c2;
            int i14 = i3;
            int i15 = gettokenrefreshdelaysec.valueOf;
            cArr[i15 - 2] = (char) (cArr2[0] ^ charArray[i15 - 2]);
            cArr[i15 - 1] = (char) (charArray[i15 - 1] ^ cArr2[c7]);
            Object[] objArr4 = new Object[i14];
            objArr4[c7] = gettokenrefreshdelaysec;
            objArr4[0] = gettokenrefreshdelaysec;
            Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-982691388);
            if (objFindFromException3 == null) {
                objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 379 - TextUtils.getOffsetAfter("", 0), '\\' - AndroidCharacter.getMirror('0'), 556118306, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objFindFromException3).invoke(null, objArr4);
            $11 = ($10 + 43) % 128;
            i3 = i14;
            c2 = c7;
        }
    }

    private static void e1(String str, String str2) throws Throwable {
        int i2 = getTokenRefreshDelaySec + 21;
        WAFToken = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (str == null || str.equals(str2)) {
            return;
        }
        String str3 = findFromException;
        Object[] objArr = new Object[1];
        a("冸쑊ﱣ吝耠埛輥軲쁲锥\ude60ﲽ畍䃊⚕뭒ᕊ盖冝鹅㨨\ueeaf큁㛁鶀\ua8de疺攋긜ᗡ㮖畴\udc73룉咒ᑅᵙŨ\uf0b7ꓴ\uf500㋌ぬ럠Ⳏ鸟ꈦ澈닲싉㭹駩靃䴸붎竣앉兵\uf509ꡜ蠏텖\udce8₊ۇԐ뿂\uec0b\ue464⬢箁ꠘ읜䏗⠿\ue1a9此⇾ꄯ斷뭼ꄮ鲵쮲㏯ቄ㽻വ㛚취廿锉韘꒸右嫮칔靍ꑛꅟ쿁嗸昜ט\ue2d9쿮ﯥ˝눕騉괷뿦\uefa1\ue9a1栚壞헷퐫ᰭ㍛葥귿ᦉ\ue5aeⰲ阀宝䂔⨞緒Ⲃ៸滭└\u2072⺨༁㬍➾닠႖༄綻鿘钻\uea18ꐘ峋턑⺝秿כ\uab6d鿎ջᆳ迄饀ﺸヸ遠౩\ua4ca霶㦠嵷櫍찪꧙롗¯\ue850劑\ue19cႨ\uf133氻\ue0ea䚛셄쭿ﷁ衰땶蟥䋞➐䦐댦\u0e79ਁ쩿ꊠ訍뿃㏖戶⾃趄瘨Ể瘻槼ڥ쪁䉲⟯홡㑛\ue0ac綹받믎栿猛뗺\uf8ef쭢䫑쯻ܡ衒塢歨\ue563싫꡷䓮猉\uf559␑蛍\uf8d3\ud989빘才⤧坪ꉌ䤆⌀蒕㛔︕薰歿ℐ熎懸迆㊍✽畯䡟ᐎ中ꌟ縖\uf107\uf592\u2e59\uf10e駜님恭辢\uf56f杸厢㋾᭄密ꎰ犃밆ᐽ禚褒", 276 - ((Process.getThreadPriority(0) + 20) >> 6), objArr);
        LogInstrumentation.w(str3, ((String) objArr[0]).intern());
        getTokenRefreshDelaySec = (WAFToken + 33) % 128;
    }

    public static void getMaxErrorTokenRefreshDelayMSec() {
        toString = (char) 62846;
        isTokenNullOrEmpty = (char) 51517;
        getValue = (char) 65244;
        getMetricName = (char) 1118;
    }

    private static void values(String str) throws Throwable {
        int i2 = getTokenRefreshDelaySec + 55;
        WAFToken = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (str == null || str.isEmpty()) {
            Object[] objArr = new Object[1];
            a("㷵ꊥﰁ\ua97d祪髌྇歆釣㠁", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 7, objArr);
            throw new com.amazonaws.waf.mobilesdk.d.e1(values.SDKError(((String) objArr[0]).intern()));
        }
        int i3 = getTokenRefreshDelaySec + 73;
        WAFToken = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException WAFConfiguration() throws Throwable {
        WAFToken = (getTokenRefreshDelaySec + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
        Context context = this.values;
        Object[] objArr = new Object[1];
        a("\u1aee\uecb4⺛聫⁁\ue4e2礱慜於鎆峊ꏄꓜ༥㞼헻篒䑗\udb11괈瀖ꣂ뾮濰檪屍幑๎쐦⫆\u0dbf䅜哛\u2437\u2e69햤䚰ᚌ㰓뗋ⱂ㑊\uedee㺫」ň䘄န覓ꚋ", 47 - View.getDefaultSize(0, 0), objArr);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr[0]).intern(), 0);
        Object[] objArr2 = new Object[1];
        a("ዮ偐\uecf1⤮\ue81eᆌ兼喝렝铘솰欈송꾃㓿剃", 13 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr2);
        if (!sharedPreferences.contains(((String) objArr2[0]).intern())) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Object[] objArr3 = new Object[1];
            a("ዮ偐\uecf1⤮\ue81eᆌ兼喝렝铘솰欈송꾃㓿剃", 13 - KeyEvent.keyCodeFromString(""), objArr3);
            editorEdit.putString(((String) objArr3[0]).intern(), UUID.randomUUID().toString()).apply();
        }
        Object[] objArr4 = new Object[1];
        a("ዮ偐\uecf1⤮\ue81eᆌ兼喝렝铘솰欈송꾃㓿剃", 13 - TextUtils.indexOf("", "", 0), objArr4);
        String string = sharedPreferences.getString(((String) objArr4[0]).intern(), null);
        if (string != null) {
            com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException(string);
            getTokenRefreshDelaySec = (WAFToken + 67) % 128;
            return findfromexception;
        }
        Object[] objArr5 = new Object[1];
        a("᧳\ue29c뙌镼骞\u18fd়㷥ꈣ\uf432糪誃띷ꁲﾑ譽魕\u0db2疘✲믍敵쭭矯ﮧ괂ⳃ禍펭ᑝ덲泽嫄쟤棕糇䱊뱗\ue10d\u0887ᘨ\ufbce梑\ud9c8纇똾˱\u2453탪诨ؐ瘤燍➾䑷仡", 54 - (Process.myTid() >> 22), objArr5);
        throw new com.amazonaws.waf.mobilesdk.d.e1(((String) objArr5[0]).intern());
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException WAFToken() throws Throwable {
        Context context = this.values;
        Object[] objArr = new Object[1];
        a("\u1aee\uecb4⺛聫⁁\ue4e2礱慜於鎆峊ꏄꓜ༥㞼헻篒䑗\udb11괈瀖ꣂ뾮濰檪屍幑๎쐦⫆\u0dbf䅜哛\u2437\u2e69햤䚰ᚌ㰓뗋ⱂ㑊\uedee㺫」ň䘄န覓ꚋ", 48 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr[0]).intern(), 0);
        Object[] objArr2 = new Object[1];
        a("ዮ偐\uecf1⤮\ue81eᆌ兼喝렝铘솰欈송꾃㓿剃", TextUtils.indexOf("", "", 0, 0) + 13, objArr2);
        return new com.amazonaws.waf.mobilesdk.c.findFromException(Boolean.toString(!sharedPreferences.contains(((String) objArr2[0]).intern())));
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException findFromException() {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        WAFToken = (getTokenRefreshDelaySec + 59) % 128;
        return findfromexception;
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException getApplicationIntegrationURL() throws Throwable {
        getApplicationIntegrationURL istokennullorempty;
        String strIntern;
        int i2 = WAFToken + 45;
        getTokenRefreshDelaySec = i2 % 128;
        int i3 = i2 % 2;
        WAFConfiguration wAFConfiguration = this.e1;
        if (i3 == 0) {
            wAFConfiguration.getDeviceIdProvider();
            throw null;
        }
        if (wAFConfiguration.getDeviceIdProvider() != null) {
            WAFToken = (getTokenRefreshDelaySec + 23) % 128;
            istokennullorempty = this.e1.getDeviceIdProvider();
            getTokenRefreshDelaySec = (WAFToken + 77) % 128;
        } else {
            istokennullorempty = new isTokenNullOrEmpty(this.values);
        }
        try {
            String strValues = istokennullorempty.values();
            strIntern = SDKError(strValues);
            e1(strValues, strIntern);
            values(strIntern);
        } catch (Exception e2) {
            String str = findFromException;
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            a("슏୲\udc36擠쁪篱ݢﭙ意熃ગ淬湙埄鮯䓡觞놅푑\uf587噉㋉\ued3f鞣갏락⏼⯼艪ॷ㪛㢺䀥䬞比\ue24b∻琧랄\ued05丫ᦩ涣⢸\uf27a瞮孌쳌\uec5f⍒䇋е첊锅瑞龘Ԛ騈暴곥茏옓휚ꀚ蚇쒪䉡\ue0da\u2d7b硱㑨냞颰훚氣䩲폷ୋ喓ꆟ⭡뱂Ꟈ⾳ﶟ然\udb32圛", (TypedValue.complexToFloat(0) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFloat(0) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 86, objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(e2.getMessage());
            LogInstrumentation.w(str, sb.toString());
            Object[] objArr2 = new Object[1];
            a("좺\u19adꑮ弃庚梎椱癭⽹㵅濇\ue61f級ﯢ", TextUtils.indexOf("", "") + 11, objArr2);
            strIntern = ((String) objArr2[0]).intern();
        }
        return new com.amazonaws.waf.mobilesdk.c.findFromException(strIntern);
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException getMetricName() {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = getTokenRefreshDelaySec + 97;
        WAFToken = i2 % 128;
        if (i2 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException getValue() {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = getTokenRefreshDelaySec + 69;
        WAFToken = i2 % 128;
        if (i2 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    @Override // com.amazonaws.waf.mobilesdk.b.getMetricName
    public final Map<com.amazonaws.waf.mobilesdk.c.SDKError.values, e1<com.amazonaws.waf.mobilesdk.c.findFromException>> isTokenNullOrEmpty() {
        HashMap map = new HashMap();
        final int i2 = 0;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.findFromException, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i3 = i2;
                getValue getvalue = this.b;
                switch (i3) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        final int i3 = 1;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.e1, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i4 = i3;
                getValue getvalue = this.b;
                switch (i4) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        final int i4 = 2;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.SDKError, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i5 = i4;
                getValue getvalue = this.b;
                switch (i5) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        final int i5 = 3;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.valueOf, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i6 = i5;
                getValue getvalue = this.b;
                switch (i6) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        final int i6 = 4;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.values, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i7 = i6;
                getValue getvalue = this.b;
                switch (i7) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        final int i7 = 5;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getMetricName, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i8 = i7;
                getValue getvalue = this.b;
                switch (i8) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        final int i8 = 6;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getValue, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i9 = i8;
                getValue getvalue = this.b;
                switch (i9) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        final int i9 = 7;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFToken, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i10 = i9;
                getValue getvalue = this.b;
                switch (i10) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        final int i10 = 8;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.toString, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i11 = i10;
                getValue getvalue = this.b;
                switch (i11) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        final int i11 = 9;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.isTokenNullOrEmpty, new e1(this) { // from class: com.amazonaws.waf.mobilesdk.b.c
            public final /* synthetic */ getValue b;

            {
                this.b = this;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i12 = i11;
                getValue getvalue = this.b;
                switch (i12) {
                    case 0:
                        return getvalue.SDKError();
                    case 1:
                        return getvalue.findFromException();
                    case 2:
                        return getvalue.values();
                    case 3:
                        return getvalue.valueOf();
                    case 4:
                        return getvalue.e1();
                    case 5:
                        return getvalue.getMetricName();
                    case 6:
                        return getvalue.getValue();
                    case 7:
                        return getvalue.WAFToken();
                    case 8:
                        return getvalue.WAFConfiguration();
                    default:
                        return getvalue.getApplicationIntegrationURL();
                }
            }
        });
        getTokenRefreshDelaySec = (WAFToken + 87) % 128;
        return map;
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException valueOf() {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        WAFToken = (getTokenRefreshDelaySec + 37) % 128;
        return findfromexception;
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException e1() {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        WAFToken = (getTokenRefreshDelaySec + 65) % 128;
        return findfromexception;
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException SDKError() {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        WAFToken = (getTokenRefreshDelaySec + 35) % 128;
        return findfromexception;
    }

    public com.amazonaws.waf.mobilesdk.c.findFromException values() {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException(this.values.getPackageName());
        int i2 = getTokenRefreshDelaySec + 47;
        WAFToken = i2 % 128;
        if (i2 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }
}
