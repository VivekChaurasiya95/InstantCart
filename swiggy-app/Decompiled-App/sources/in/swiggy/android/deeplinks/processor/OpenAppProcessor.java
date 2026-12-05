package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.IOpenAppResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001aB'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/OpenAppProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IOpenAppResolver;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "linkResolver", "Ldagger/a;", "Lin/swiggy/android/deeplink/c;", "deeplinkHandler", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IOpenAppResolver;Ldagger/a;)V", "", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, "", "isPackageInstalled", "(Ljava/lang/String;)Z", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "Ldagger/a;", "Companion", "in/swiggy/android/deeplinks/processor/y", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OpenAppProcessor extends BaseLinkProcessor<IOpenAppResolver> implements in.swiggy.android.deeplink.interfaces.d {
    public static final int $stable = 8;

    @NotNull
    public static final String APP_DEEPLINK = "app_deeplink";

    @NotNull
    public static final y Companion = new y();

    @NotNull
    public static final String FALLBACK_DEEPLINK = "fallback_deeplink";

    @NotNull
    public static final String USE_DEEPLINK = "use_deeplink";

    @NotNull
    private final dagger.a deeplinkHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAppProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IOpenAppResolver iOpenAppResolver, @NotNull dagger.a aVar) {
        super(commonAppApplication, iOpenAppResolver);
        commonAppApplication.getClass();
        iOpenAppResolver.getClass();
        aVar.getClass();
        this.deeplinkHandler = aVar;
    }

    private final boolean isPackageInstalled(String packageName) {
        PackageManager packageManager = getMApp().getPackageManager();
        if (packageManager == null) {
            return false;
        }
        try {
            packageManager.getPackageInfo(packageName, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0191  */
    /* JADX WARN: Code duplicated, block: B:115:0x0196  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:125:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:129:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:134:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:152:0x0218 A[PHI: r5
  0x0218: PHI (r5v34 java.lang.String) = 
  (r5v12 java.lang.String)
  (r5v11 java.lang.String)
  (r5v11 java.lang.String)
  (r5v11 java.lang.String)
  (r5v11 java.lang.String)
  (r5v11 java.lang.String)
 binds: [B:260:0x0218, B:154:0x0229, B:156:0x0233, B:158:0x0239, B:150:0x0212, B:151:0x0214] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x022b A[Catch: Exception -> 0x0218, TryCatch #3 {Exception -> 0x0218, blocks: (B:153:0x021b, B:155:0x022b, B:157:0x0235, B:159:0x023b, B:161:0x0240), top: B:269:0x021b }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0264  */
    /* JADX WARN: Code duplicated, block: B:176:0x0269  */
    /* JADX WARN: Code duplicated, block: B:179:0x0277  */
    /* JADX WARN: Code duplicated, block: B:181:0x0280  */
    /* JADX WARN: Code duplicated, block: B:183:0x0285  */
    /* JADX WARN: Code duplicated, block: B:184:0x028c  */
    /* JADX WARN: Code duplicated, block: B:186:0x028f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0298  */
    /* JADX WARN: Code duplicated, block: B:190:0x029d  */
    /* JADX WARN: Code duplicated, block: B:192:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:193:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:195:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:196:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:198:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:199:0x02be  */
    /* JADX WARN: Code duplicated, block: B:202:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:215:0x02fb A[Catch: Exception -> 0x0328, TryCatch #4 {Exception -> 0x0328, blocks: (B:213:0x02eb, B:215:0x02fb, B:217:0x0305, B:219:0x030b, B:221:0x0310, B:228:0x0322, B:229:0x0325), top: B:271:0x02eb }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0310 A[Catch: Exception -> 0x0328, TryCatch #4 {Exception -> 0x0328, blocks: (B:213:0x02eb, B:215:0x02fb, B:217:0x0305, B:219:0x030b, B:221:0x0310, B:228:0x0322, B:229:0x0325), top: B:271:0x02eb }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0318 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:231:0x032a  */
    /* JADX WARN: Code duplicated, block: B:233:0x032f  */
    /* JADX WARN: Code duplicated, block: B:236:0x033d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0346  */
    /* JADX WARN: Code duplicated, block: B:240:0x034b  */
    /* JADX WARN: Code duplicated, block: B:242:0x0354  */
    /* JADX WARN: Code duplicated, block: B:245:0x0360 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x0362  */
    /* JADX WARN: Code duplicated, block: B:248:0x0371  */
    /* JADX WARN: Code duplicated, block: B:250:0x037f  */
    /* JADX WARN: Code duplicated, block: B:252:0x0385  */
    /* JADX WARN: Code duplicated, block: B:254:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:269:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x02eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0325 A[ADDED_TO_REGION, EDGE_INSN: B:280:0x0325->B:229:0x0325 BREAK  A[LOOP:0: B:220:0x030e->B:228:0x0322], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:71:0x0103  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    /* JADX WARN: Code duplicated, block: B:74:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0114  */
    /* JADX WARN: Code duplicated, block: B:77:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x0145 A[PHI: r2
  0x0145: PHI (r2v26 java.lang.String) = 
  (r2v8 java.lang.String)
  (r2v7 java.lang.String)
  (r2v7 java.lang.String)
  (r2v7 java.lang.String)
  (r2v7 java.lang.String)
  (r2v7 java.lang.String)
 binds: [B:258:0x0145, B:93:0x0156, B:95:0x0160, B:97:0x0166, B:89:0x013f, B:90:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x0158 A[Catch: Exception -> 0x0145, TryCatch #5 {Exception -> 0x0145, blocks: (B:92:0x0148, B:94:0x0158, B:96:0x0162, B:98:0x0168, B:100:0x016d), top: B:273:0x0148 }] */
    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String strT;
        String str;
        String strQueryParameter;
        String strT2;
        HttpUrl httpUrlV;
        int length;
        int i2;
        String str2;
        String strQueryParameter2;
        String strT3;
        HttpUrl httpUrlV2;
        int length2;
        int i3;
        String str3;
        String strQueryParameter3;
        String strT4;
        HttpUrl httpUrlV3;
        int length3;
        int iQ;
        int i4;
        int i5;
        char cCharAt;
        String strQueryParameter4;
        boolean zO;
        Intent intentB;
        Intent launchIntentForPackage;
        List<String> listPathSegments;
        List<String> listPathSegments2;
        List<String> listPathSegments3;
        List<String> listPathSegments4;
        intent.getClass();
        String dataString = intent.getDataString();
        String str4 = "";
        if (dataString == null) {
            dataString = "";
        }
        if (kotlin.text.x.x(dataString, "swiggy://", false)) {
            strT = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(dataString, "toing://", false)) {
            strT = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = kotlin.text.x.x(dataString, "instamart://", false) ? kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false) : dataString;
        }
        HttpUrl httpUrlV4 = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(dataString, "swiggy://", false) || kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(dataString, "instamart://", false) || kotlin.text.x.x(dataString, "swiggydiners://", false) || kotlin.text.x.x(dataString, "toing://", false)) {
            try {
                int length4 = dataString.length();
                int iQ2 = StringsKt.Q(dataString, ':', 0, 6);
                int i6 = iQ2 + 2;
                if (length4 > i6 && dataString.charAt(iQ2 + 1) == '/' && dataString.charAt(i6) == '/') {
                    int i7 = iQ2 + 3;
                    int i8 = i7;
                    while (true) {
                        if (i8 >= length4) {
                            str = str4;
                            break;
                        }
                        char cCharAt2 = dataString.charAt(i8);
                        str = str4;
                        if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '\\') {
                            break;
                            break;
                            break;
                            break;
                        }
                        i8++;
                        str4 = str;
                    }
                    try {
                        dataString.substring(i7, i8);
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
            if (httpUrlV4 != null) {
                httpUrlV4.query();
            }
            String str5 = RemoteSettings.FORWARD_SLASH_STRING;
            if (httpUrlV4 != null || (listPathSegments4 = httpUrlV4.pathSegments()) == null) {
                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments4);
            }
            if (httpUrlV4 != null) {
                httpUrlV4.encodedPath();
            }
            if (httpUrlV4 != null) {
                strQueryParameter = httpUrlV4.queryParameter(FALLBACK_DEEPLINK);
            } else {
                strQueryParameter = null;
            }
            if (kotlin.text.x.x(dataString, "swiggy://", false)) {
                strT2 = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT2 = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(dataString, "toing://", false)) {
                strT2 = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(dataString, "instamart://", false)) {
                strT2 = kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false);
            } else {
                strT2 = dataString;
            }
            httpUrlV = com.airbnb.lottie.compose.a.v(strT2, HttpUrl.INSTANCE);
            if (!kotlin.text.x.x(dataString, "swiggy://", false) || kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(dataString, "instamart://", false) || kotlin.text.x.x(dataString, "swiggydiners://", false) || kotlin.text.x.x(dataString, "toing://", false)) {
                try {
                    length = dataString.length();
                    int iQ3 = StringsKt.Q(dataString, ':', 0, 6);
                    i2 = iQ3 + 2;
                    if (length <= i2 && dataString.charAt(iQ3 + 1) == '/' && dataString.charAt(i2) == '/') {
                        int i9 = iQ3 + 3;
                        int i10 = i9;
                        while (true) {
                            if (i10 >= length) {
                                str2 = str5;
                                break;
                            }
                            char cCharAt3 = dataString.charAt(i10);
                            str2 = str5;
                            if (cCharAt3 == '#' || cCharAt3 == '/' || cCharAt3 == '?' || cCharAt3 == '\\') {
                                break;
                                break;
                                break;
                                break;
                            }
                            i10++;
                            str5 = str2;
                        }
                        try {
                            dataString.substring(i9, i10);
                        } catch (Exception unused3) {
                        }
                    }
                } catch (Exception unused4) {
                }
                if (httpUrlV != null) {
                    httpUrlV.query();
                }
                if (httpUrlV != null || (listPathSegments3 = httpUrlV.pathSegments()) == null) {
                    kotlin.collections.a0.l(str2);
                } else {
                    new ArrayList(listPathSegments3);
                }
                if (httpUrlV != null) {
                    httpUrlV.encodedPath();
                }
                if (httpUrlV != null) {
                    strQueryParameter2 = httpUrlV.queryParameter("pkg");
                } else {
                    strQueryParameter2 = null;
                }
                if (strQueryParameter2 == null) {
                    strQueryParameter2 = str;
                }
                if (kotlin.text.x.x(dataString, "swiggy://", false)) {
                    strT3 = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
                } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT3 = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (kotlin.text.x.x(dataString, "toing://", false)) {
                    strT3 = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
                } else if (kotlin.text.x.x(dataString, "instamart://", false)) {
                    strT3 = kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false);
                } else {
                    strT3 = dataString;
                }
                httpUrlV2 = com.airbnb.lottie.compose.a.v(strT3, HttpUrl.INSTANCE);
                if (!kotlin.text.x.x(dataString, "swiggy://", false) || kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(dataString, "instamart://", false) || kotlin.text.x.x(dataString, "swiggydiners://", false) || kotlin.text.x.x(dataString, "toing://", false)) {
                    try {
                        length2 = dataString.length();
                        int iQ4 = StringsKt.Q(dataString, ':', 0, 6);
                        i3 = iQ4 + 2;
                        if (length2 <= i3 && dataString.charAt(iQ4 + 1) == '/' && dataString.charAt(i3) == '/') {
                            int i11 = iQ4 + 3;
                            int i12 = i11;
                            while (true) {
                                if (i12 >= length2) {
                                    str3 = strQueryParameter;
                                    break;
                                }
                                char cCharAt4 = dataString.charAt(i12);
                                str3 = strQueryParameter;
                                if (cCharAt4 == '#' || cCharAt4 == '/' || cCharAt4 == '?' || cCharAt4 == '\\') {
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                i12++;
                                strQueryParameter = str3;
                            }
                            try {
                                dataString.substring(i11, i12);
                            } catch (Exception unused5) {
                            }
                        }
                    } catch (Exception unused6) {
                    }
                    if (httpUrlV2 != null) {
                        httpUrlV2.query();
                    }
                    if (httpUrlV2 != null || (listPathSegments2 = httpUrlV2.pathSegments()) == null) {
                        kotlin.collections.a0.l(str2);
                    } else {
                        new ArrayList(listPathSegments2);
                    }
                    if (httpUrlV2 != null) {
                        httpUrlV2.encodedPath();
                    }
                    if (httpUrlV2 != null) {
                        strQueryParameter3 = httpUrlV2.queryParameter(APP_DEEPLINK);
                    } else {
                        strQueryParameter3 = null;
                    }
                    if (strQueryParameter3 == null) {
                        strQueryParameter3 = str;
                    }
                    if (kotlin.text.x.x(dataString, "swiggy://", false)) {
                        strT4 = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT4 = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (kotlin.text.x.x(dataString, "toing://", false)) {
                        strT4 = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
                    } else if (kotlin.text.x.x(dataString, "instamart://", false)) {
                        strT4 = kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false);
                    } else {
                        strT4 = dataString;
                    }
                    httpUrlV3 = com.airbnb.lottie.compose.a.v(strT4, HttpUrl.INSTANCE);
                    if (!kotlin.text.x.x(dataString, "swiggy://", false) || kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(dataString, "instamart://", false) || kotlin.text.x.x(dataString, "swiggydiners://", false) || kotlin.text.x.x(dataString, "toing://", false)) {
                        try {
                            length3 = dataString.length();
                            iQ = StringsKt.Q(dataString, ':', 0, 6);
                            i4 = iQ + 2;
                            if (length3 > i4 && dataString.charAt(iQ + 1) == '/' && dataString.charAt(i4) == '/') {
                                int i13 = iQ + 3;
                                i5 = i13;
                                while (i5 < length3) {
                                    cCharAt = dataString.charAt(i5);
                                    if (cCharAt != '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        break;
                                    }
                                    i5++;
                                }
                                dataString.substring(i13, i5);
                            }
                        } catch (Exception unused7) {
                        }
                    } else if (httpUrlV3 != null) {
                        httpUrlV3.getHost();
                    }
                    if (httpUrlV3 != null) {
                        httpUrlV3.query();
                    }
                    if (httpUrlV3 != null || (listPathSegments = httpUrlV3.pathSegments()) == null) {
                        kotlin.collections.a0.l(str2);
                    } else {
                        new ArrayList(listPathSegments);
                    }
                    if (httpUrlV3 != null) {
                        httpUrlV3.encodedPath();
                    }
                    if (httpUrlV3 != null) {
                        strQueryParameter4 = httpUrlV3.queryParameter(USE_DEEPLINK);
                    } else {
                        strQueryParameter4 = null;
                    }
                    zO = com.facebook.appevents.j.O(strQueryParameter4, false);
                    if (isPackageInstalled(strQueryParameter2)) {
                        if (zO) {
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            intent2.setData(Uri.parse(strQueryParameter3));
                            return intent2;
                        }
                        launchIntentForPackage = getMApp().getPackageManager().getLaunchIntentForPackage(strQueryParameter2);
                        if (launchIntentForPackage == null) {
                            return new Intent();
                        }
                        return launchIntentForPackage;
                    }
                    in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) this.deeplinkHandler.get();
                    Intent intent3 = new Intent();
                    intent3.setData(Uri.parse(str3));
                    intent3.putExtra("openExternalApp", true);
                    intentB = cVar.b(intent3);
                    if (intentB == null) {
                        return new Intent();
                    }
                    return intentB;
                }
                if (httpUrlV2 != null) {
                    httpUrlV2.getHost();
                }
                str3 = strQueryParameter;
                if (httpUrlV2 != null) {
                    httpUrlV2.query();
                }
                if (httpUrlV2 != null) {
                    kotlin.collections.a0.l(str2);
                } else {
                    kotlin.collections.a0.l(str2);
                }
                if (httpUrlV2 != null) {
                    httpUrlV2.encodedPath();
                }
                if (httpUrlV2 != null) {
                    strQueryParameter3 = httpUrlV2.queryParameter(APP_DEEPLINK);
                } else {
                    strQueryParameter3 = null;
                }
                if (strQueryParameter3 == null) {
                    strQueryParameter3 = str;
                }
                if (kotlin.text.x.x(dataString, "swiggy://", false)) {
                    strT4 = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
                } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT4 = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (kotlin.text.x.x(dataString, "toing://", false)) {
                    strT4 = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
                } else if (kotlin.text.x.x(dataString, "instamart://", false)) {
                    strT4 = kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false);
                } else {
                    strT4 = dataString;
                }
                httpUrlV3 = com.airbnb.lottie.compose.a.v(strT4, HttpUrl.INSTANCE);
                if (kotlin.text.x.x(dataString, "swiggy://", false)) {
                    length3 = dataString.length();
                    iQ = StringsKt.Q(dataString, ':', 0, 6);
                    i4 = iQ + 2;
                    if (length3 > i4) {
                        int i14 = iQ + 3;
                        i5 = i14;
                        while (i5 < length3) {
                            cCharAt = dataString.charAt(i5);
                            if (cCharAt != '#') {
                                break;
                            }
                            break;
                        }
                        dataString.substring(i14, i5);
                    }
                } else {
                    length3 = dataString.length();
                    iQ = StringsKt.Q(dataString, ':', 0, 6);
                    i4 = iQ + 2;
                    if (length3 > i4) {
                        int i15 = iQ + 3;
                        i5 = i15;
                        while (i5 < length3) {
                            cCharAt = dataString.charAt(i5);
                            if (cCharAt != '#') {
                                break;
                                break;
                            }
                            break;
                            break;
                        }
                        dataString.substring(i15, i5);
                    }
                }
                if (httpUrlV3 != null) {
                    httpUrlV3.query();
                }
                if (httpUrlV3 != null) {
                    kotlin.collections.a0.l(str2);
                } else {
                    kotlin.collections.a0.l(str2);
                }
                if (httpUrlV3 != null) {
                    httpUrlV3.encodedPath();
                }
                if (httpUrlV3 != null) {
                    strQueryParameter4 = httpUrlV3.queryParameter(USE_DEEPLINK);
                } else {
                    strQueryParameter4 = null;
                }
                zO = com.facebook.appevents.j.O(strQueryParameter4, false);
                if (isPackageInstalled(strQueryParameter2)) {
                    if (zO) {
                        Intent intent4 = new Intent("android.intent.action.VIEW");
                        intent4.setData(Uri.parse(strQueryParameter3));
                        return intent4;
                    }
                    launchIntentForPackage = getMApp().getPackageManager().getLaunchIntentForPackage(strQueryParameter2);
                    if (launchIntentForPackage == null) {
                        return new Intent();
                    }
                    return launchIntentForPackage;
                }
                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) this.deeplinkHandler.get();
                Intent intent5 = new Intent();
                intent5.setData(Uri.parse(str3));
                intent5.putExtra("openExternalApp", true);
                intentB = cVar2.b(intent5);
                if (intentB == null) {
                    return new Intent();
                }
                return intentB;
            }
            if (httpUrlV != null) {
                httpUrlV.getHost();
            }
            str2 = str5;
            if (httpUrlV != null) {
                httpUrlV.query();
            }
            if (httpUrlV != null) {
                kotlin.collections.a0.l(str2);
            } else {
                kotlin.collections.a0.l(str2);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            if (httpUrlV != null) {
                strQueryParameter2 = httpUrlV.queryParameter("pkg");
            } else {
                strQueryParameter2 = null;
            }
            if (strQueryParameter2 == null) {
                strQueryParameter2 = str;
            }
            if (kotlin.text.x.x(dataString, "swiggy://", false)) {
                strT3 = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT3 = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(dataString, "toing://", false)) {
                strT3 = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(dataString, "instamart://", false)) {
                strT3 = kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false);
            } else {
                strT3 = dataString;
            }
            httpUrlV2 = com.airbnb.lottie.compose.a.v(strT3, HttpUrl.INSTANCE);
            if (kotlin.text.x.x(dataString, "swiggy://", false)) {
                length2 = dataString.length();
                int iQ5 = StringsKt.Q(dataString, ':', 0, 6);
                i3 = iQ5 + 2;
                if (length2 <= i3) {
                    str3 = strQueryParameter;
                } else {
                    str3 = strQueryParameter;
                }
            } else {
                length2 = dataString.length();
                int iQ6 = StringsKt.Q(dataString, ':', 0, 6);
                i3 = iQ6 + 2;
                if (length2 <= i3) {
                    str3 = strQueryParameter;
                } else {
                    str3 = strQueryParameter;
                }
            }
            if (httpUrlV2 != null) {
                httpUrlV2.query();
            }
            if (httpUrlV2 != null) {
                kotlin.collections.a0.l(str2);
            } else {
                kotlin.collections.a0.l(str2);
            }
            if (httpUrlV2 != null) {
                httpUrlV2.encodedPath();
            }
            if (httpUrlV2 != null) {
                strQueryParameter3 = httpUrlV2.queryParameter(APP_DEEPLINK);
            } else {
                strQueryParameter3 = null;
            }
            if (strQueryParameter3 == null) {
                strQueryParameter3 = str;
            }
            if (kotlin.text.x.x(dataString, "swiggy://", false)) {
                strT4 = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT4 = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(dataString, "toing://", false)) {
                strT4 = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(dataString, "instamart://", false)) {
                strT4 = kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false);
            } else {
                strT4 = dataString;
            }
            httpUrlV3 = com.airbnb.lottie.compose.a.v(strT4, HttpUrl.INSTANCE);
            if (kotlin.text.x.x(dataString, "swiggy://", false)) {
                length3 = dataString.length();
                iQ = StringsKt.Q(dataString, ':', 0, 6);
                i4 = iQ + 2;
                if (length3 > i4) {
                    int i16 = iQ + 3;
                    i5 = i16;
                    while (i5 < length3) {
                        cCharAt = dataString.charAt(i5);
                        if (cCharAt != '#') {
                            break;
                            break;
                        }
                        break;
                        break;
                    }
                    dataString.substring(i16, i5);
                }
            } else {
                length3 = dataString.length();
                iQ = StringsKt.Q(dataString, ':', 0, 6);
                i4 = iQ + 2;
                if (length3 > i4) {
                    int i17 = iQ + 3;
                    i5 = i17;
                    while (i5 < length3) {
                        cCharAt = dataString.charAt(i5);
                        if (cCharAt != '#') {
                            break;
                            break;
                        }
                        break;
                        break;
                    }
                    dataString.substring(i17, i5);
                }
            }
            if (httpUrlV3 != null) {
                httpUrlV3.query();
            }
            if (httpUrlV3 != null) {
                kotlin.collections.a0.l(str2);
            } else {
                kotlin.collections.a0.l(str2);
            }
            if (httpUrlV3 != null) {
                httpUrlV3.encodedPath();
            }
            if (httpUrlV3 != null) {
                strQueryParameter4 = httpUrlV3.queryParameter(USE_DEEPLINK);
            } else {
                strQueryParameter4 = null;
            }
            zO = com.facebook.appevents.j.O(strQueryParameter4, false);
            if (isPackageInstalled(strQueryParameter2)) {
                if (zO) {
                    Intent intent6 = new Intent("android.intent.action.VIEW");
                    intent6.setData(Uri.parse(strQueryParameter3));
                    return intent6;
                }
                launchIntentForPackage = getMApp().getPackageManager().getLaunchIntentForPackage(strQueryParameter2);
                if (launchIntentForPackage == null) {
                    return new Intent();
                }
                return launchIntentForPackage;
            }
            in.swiggy.android.deeplink.c cVar3 = (in.swiggy.android.deeplink.c) this.deeplinkHandler.get();
            Intent intent7 = new Intent();
            intent7.setData(Uri.parse(str3));
            intent7.putExtra("openExternalApp", true);
            intentB = cVar3.b(intent7);
            if (intentB == null) {
                return new Intent();
            }
            return intentB;
        }
        if (httpUrlV4 != null) {
            httpUrlV4.getHost();
        }
        str = str4;
        if (httpUrlV4 != null) {
            httpUrlV4.query();
        }
        String str6 = RemoteSettings.FORWARD_SLASH_STRING;
        if (httpUrlV4 != null) {
            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        }
        if (httpUrlV4 != null) {
            httpUrlV4.encodedPath();
        }
        if (httpUrlV4 != null) {
            strQueryParameter = httpUrlV4.queryParameter(FALLBACK_DEEPLINK);
        } else {
            strQueryParameter = null;
        }
        if (kotlin.text.x.x(dataString, "swiggy://", false)) {
            strT2 = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT2 = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(dataString, "toing://", false)) {
            strT2 = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(dataString, "instamart://", false)) {
            strT2 = kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false);
        } else {
            strT2 = dataString;
        }
        httpUrlV = com.airbnb.lottie.compose.a.v(strT2, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(dataString, "swiggy://", false)) {
            length = dataString.length();
            int iQ7 = StringsKt.Q(dataString, ':', 0, 6);
            i2 = iQ7 + 2;
            if (length <= i2) {
                str2 = str6;
            } else {
                str2 = str6;
            }
        } else {
            length = dataString.length();
            int iQ8 = StringsKt.Q(dataString, ':', 0, 6);
            i2 = iQ8 + 2;
            if (length <= i2) {
                str2 = str6;
            } else {
                str2 = str6;
            }
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV != null) {
            kotlin.collections.a0.l(str2);
        } else {
            kotlin.collections.a0.l(str2);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        if (httpUrlV != null) {
            strQueryParameter2 = httpUrlV.queryParameter("pkg");
        } else {
            strQueryParameter2 = null;
        }
        if (strQueryParameter2 == null) {
            strQueryParameter2 = str;
        }
        if (kotlin.text.x.x(dataString, "swiggy://", false)) {
            strT3 = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT3 = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(dataString, "toing://", false)) {
            strT3 = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(dataString, "instamart://", false)) {
            strT3 = kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false);
        } else {
            strT3 = dataString;
        }
        httpUrlV2 = com.airbnb.lottie.compose.a.v(strT3, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(dataString, "swiggy://", false)) {
            length2 = dataString.length();
            int iQ9 = StringsKt.Q(dataString, ':', 0, 6);
            i3 = iQ9 + 2;
            if (length2 <= i3) {
                str3 = strQueryParameter;
            } else {
                str3 = strQueryParameter;
            }
        } else {
            length2 = dataString.length();
            int iQ10 = StringsKt.Q(dataString, ':', 0, 6);
            i3 = iQ10 + 2;
            if (length2 <= i3) {
                str3 = strQueryParameter;
            } else {
                str3 = strQueryParameter;
            }
        }
        if (httpUrlV2 != null) {
            httpUrlV2.query();
        }
        if (httpUrlV2 != null) {
            kotlin.collections.a0.l(str2);
        } else {
            kotlin.collections.a0.l(str2);
        }
        if (httpUrlV2 != null) {
            httpUrlV2.encodedPath();
        }
        if (httpUrlV2 != null) {
            strQueryParameter3 = httpUrlV2.queryParameter(APP_DEEPLINK);
        } else {
            strQueryParameter3 = null;
        }
        if (strQueryParameter3 == null) {
            strQueryParameter3 = str;
        }
        if (kotlin.text.x.x(dataString, "swiggy://", false)) {
            strT4 = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT4 = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(dataString, "toing://", false)) {
            strT4 = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(dataString, "instamart://", false)) {
            strT4 = kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false);
        } else {
            strT4 = dataString;
        }
        httpUrlV3 = com.airbnb.lottie.compose.a.v(strT4, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(dataString, "swiggy://", false)) {
            length3 = dataString.length();
            iQ = StringsKt.Q(dataString, ':', 0, 6);
            i4 = iQ + 2;
            if (length3 > i4) {
                int i18 = iQ + 3;
                i5 = i18;
                while (i5 < length3) {
                    cCharAt = dataString.charAt(i5);
                    if (cCharAt != '#') {
                        break;
                        break;
                    }
                    break;
                    break;
                }
                dataString.substring(i18, i5);
            }
        } else {
            length3 = dataString.length();
            iQ = StringsKt.Q(dataString, ':', 0, 6);
            i4 = iQ + 2;
            if (length3 > i4) {
                int i19 = iQ + 3;
                i5 = i19;
                while (i5 < length3) {
                    cCharAt = dataString.charAt(i5);
                    if (cCharAt != '#') {
                        break;
                        break;
                    }
                    break;
                    break;
                }
                dataString.substring(i19, i5);
            }
        }
        if (httpUrlV3 != null) {
            httpUrlV3.query();
        }
        if (httpUrlV3 != null) {
            kotlin.collections.a0.l(str2);
        } else {
            kotlin.collections.a0.l(str2);
        }
        if (httpUrlV3 != null) {
            httpUrlV3.encodedPath();
        }
        if (httpUrlV3 != null) {
            strQueryParameter4 = httpUrlV3.queryParameter(USE_DEEPLINK);
        } else {
            strQueryParameter4 = null;
        }
        zO = com.facebook.appevents.j.O(strQueryParameter4, false);
        if (isPackageInstalled(strQueryParameter2)) {
            if (zO) {
                Intent intent8 = new Intent("android.intent.action.VIEW");
                intent8.setData(Uri.parse(strQueryParameter3));
                return intent8;
            }
            launchIntentForPackage = getMApp().getPackageManager().getLaunchIntentForPackage(strQueryParameter2);
            if (launchIntentForPackage == null) {
                return new Intent();
            }
            return launchIntentForPackage;
        }
        in.swiggy.android.deeplink.c cVar4 = (in.swiggy.android.deeplink.c) this.deeplinkHandler.get();
        Intent intent9 = new Intent();
        intent9.setData(Uri.parse(str3));
        intent9.putExtra("openExternalApp", true);
        intentB = cVar4.b(intent9);
        if (intentB == null) {
            return new Intent();
        }
        return intentB;
    }

    @Override // in.swiggy.android.deeplink.interfaces.d
    @NotNull
    public Intent processWithSource(@NotNull String source, @NotNull Intent intent) {
        source.getClass();
        intent.getClass();
        Intent intentProcess = process(intent);
        intentProcess.putExtra("source_screen", source);
        return intentProcess;
    }
}
