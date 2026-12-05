package androidx.compose.ui.input.key;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final long A;
    public static final long B;
    public static final long C;
    public static final long D;
    public static final long E;
    public static final long F;
    public static final long G;
    public static final long H;
    public static final long I;
    public static final long J;
    public static final long K;
    public static final long L;
    public static final long M;
    public static final long N;
    public static final /* synthetic */ int O = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f7464a;
    public static final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f7465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f7466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f7467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f7468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f7469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f7470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f7471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f7472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f7473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f7474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f7475m;
    public static final long n;
    public static final long o;
    public static final long p;
    public static final long q;
    public static final long r;
    public static final long s;
    public static final long t;
    public static final long u;
    public static final long v;
    public static final long w;
    public static final long x;
    public static final long y;
    public static final long z;

    static {
        androidx.activity.a.t(0, 1, 2, 3, 3);
        f7464a = in.swiggy.android.feature.home.bookinghud.f.b(4);
        in.swiggy.android.feature.home.bookinghud.f.b(259);
        b = in.swiggy.android.feature.home.bookinghud.f.b(260);
        f7465c = in.swiggy.android.feature.home.bookinghud.f.b(261);
        androidx.activity.a.t(262, 263, 280, 281, 282);
        in.swiggy.android.feature.home.bookinghud.f.b(283);
        in.swiggy.android.feature.home.bookinghud.f.b(5);
        in.swiggy.android.feature.home.bookinghud.f.b(6);
        f7466d = in.swiggy.android.feature.home.bookinghud.f.b(19);
        f7467e = in.swiggy.android.feature.home.bookinghud.f.b(20);
        f7468f = in.swiggy.android.feature.home.bookinghud.f.b(21);
        f7469g = in.swiggy.android.feature.home.bookinghud.f.b(22);
        f7470h = in.swiggy.android.feature.home.bookinghud.f.b(23);
        androidx.activity.a.t(268, 269, 270, 271, 24);
        androidx.activity.a.t(25, 26, 27, 28, 7);
        androidx.activity.a.t(8, 9, 10, 11, 12);
        androidx.activity.a.t(13, 14, 15, 16, 81);
        in.swiggy.android.feature.home.bookinghud.f.b(69);
        in.swiggy.android.feature.home.bookinghud.f.b(17);
        in.swiggy.android.feature.home.bookinghud.f.b(70);
        in.swiggy.android.feature.home.bookinghud.f.b(18);
        f7471i = in.swiggy.android.feature.home.bookinghud.f.b(29);
        in.swiggy.android.feature.home.bookinghud.f.b(30);
        f7472j = in.swiggy.android.feature.home.bookinghud.f.b(31);
        in.swiggy.android.feature.home.bookinghud.f.b(32);
        in.swiggy.android.feature.home.bookinghud.f.b(33);
        in.swiggy.android.feature.home.bookinghud.f.b(34);
        in.swiggy.android.feature.home.bookinghud.f.b(35);
        f7473k = in.swiggy.android.feature.home.bookinghud.f.b(36);
        androidx.activity.a.t(37, 38, 39, 40, 41);
        androidx.activity.a.t(42, 43, 44, 45, 46);
        in.swiggy.android.feature.home.bookinghud.f.b(47);
        in.swiggy.android.feature.home.bookinghud.f.b(48);
        in.swiggy.android.feature.home.bookinghud.f.b(49);
        f7474l = in.swiggy.android.feature.home.bookinghud.f.b(50);
        in.swiggy.android.feature.home.bookinghud.f.b(51);
        f7475m = in.swiggy.android.feature.home.bookinghud.f.b(52);
        n = in.swiggy.android.feature.home.bookinghud.f.b(53);
        o = in.swiggy.android.feature.home.bookinghud.f.b(54);
        androidx.activity.a.t(55, 56, 57, 58, 59);
        in.swiggy.android.feature.home.bookinghud.f.b(60);
        p = in.swiggy.android.feature.home.bookinghud.f.b(61);
        q = in.swiggy.android.feature.home.bookinghud.f.b(62);
        in.swiggy.android.feature.home.bookinghud.f.b(63);
        in.swiggy.android.feature.home.bookinghud.f.b(64);
        in.swiggy.android.feature.home.bookinghud.f.b(65);
        r = in.swiggy.android.feature.home.bookinghud.f.b(66);
        s = in.swiggy.android.feature.home.bookinghud.f.b(67);
        t = in.swiggy.android.feature.home.bookinghud.f.b(112);
        u = in.swiggy.android.feature.home.bookinghud.f.b(111);
        androidx.activity.a.t(113, Ed448PrivateKeyParameters.SIGNATURE_SIZE, 115, 116, 117);
        in.swiggy.android.feature.home.bookinghud.f.b(118);
        in.swiggy.android.feature.home.bookinghud.f.b(119);
        in.swiggy.android.feature.home.bookinghud.f.b(120);
        in.swiggy.android.feature.home.bookinghud.f.b(121);
        v = in.swiggy.android.feature.home.bookinghud.f.b(ModuleDescriptor.MODULE_VERSION);
        w = in.swiggy.android.feature.home.bookinghud.f.b(BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
        x = in.swiggy.android.feature.home.bookinghud.f.b(124);
        y = in.swiggy.android.feature.home.bookinghud.f.b(277);
        z = in.swiggy.android.feature.home.bookinghud.f.b(278);
        A = in.swiggy.android.feature.home.bookinghud.f.b(279);
        in.swiggy.android.feature.home.bookinghud.f.b(68);
        in.swiggy.android.feature.home.bookinghud.f.b(71);
        in.swiggy.android.feature.home.bookinghud.f.b(72);
        in.swiggy.android.feature.home.bookinghud.f.b(76);
        B = in.swiggy.android.feature.home.bookinghud.f.b(73);
        androidx.activity.a.t(74, 75, 77, 78, 79);
        in.swiggy.android.feature.home.bookinghud.f.b(80);
        in.swiggy.android.feature.home.bookinghud.f.b(82);
        in.swiggy.android.feature.home.bookinghud.f.b(83);
        in.swiggy.android.feature.home.bookinghud.f.b(84);
        C = in.swiggy.android.feature.home.bookinghud.f.b(92);
        D = in.swiggy.android.feature.home.bookinghud.f.b(93);
        androidx.activity.a.t(94, 95, 96, 97, 98);
        androidx.activity.a.t(99, 100, 101, 102, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        androidx.activity.a.t(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        androidx.activity.a.t(109, 110, 188, 189, 190);
        androidx.activity.a.t(191, 192, 193, 194, 195);
        androidx.activity.a.t(196, 197, 198, 199, 200);
        androidx.activity.a.t(MlKitException.CODE_SCANNER_CANCELLED, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, 125, 131);
        androidx.activity.a.t(132, 133, 134, 135, 136);
        androidx.activity.a.t(137, 138, 139, 140, 141);
        androidx.activity.a.t(142, 143, 144, 145, 146);
        androidx.activity.a.t(147, 148, 149, 150, 151);
        androidx.activity.a.t(152, 153, 154, 155, 156);
        in.swiggy.android.feature.home.bookinghud.f.b(157);
        in.swiggy.android.feature.home.bookinghud.f.b(158);
        in.swiggy.android.feature.home.bookinghud.f.b(159);
        E = in.swiggy.android.feature.home.bookinghud.f.b(160);
        androidx.activity.a.t(161, 162, 163, 126, 127);
        androidx.activity.a.t(85, 86, 130, 87, 88);
        androidx.activity.a.t(89, 90, 128, 222, 129);
        androidx.activity.a.t(226, 272, 273, 274, 275);
        androidx.activity.a.t(91, 164, 165, 166, 167);
        androidx.activity.a.t(168, 169, 170, 171, 172);
        androidx.activity.a.t(173, 174, 175, 176, 177);
        androidx.activity.a.t(178, 179, 180, 181, 182);
        androidx.activity.a.t(183, 184, 185, 186, 187);
        androidx.activity.a.t(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 208);
        androidx.activity.a.t(209, 210, 211, 212, 213);
        androidx.activity.a.t(214, 215, 216, 217, 218);
        androidx.activity.a.t(219, 220, 221, 223, 224);
        androidx.activity.a.t(276, 225, 229, 230, 231);
        androidx.activity.a.t(232, 233, 234, 235, 236);
        androidx.activity.a.t(237, 238, 239, 240, 241);
        androidx.activity.a.t(242, 243, 244, 245, 246);
        androidx.activity.a.t(247, 248, 249, AnalyticsEvent.EVENT_TYPE_LIMIT, 251);
        androidx.activity.a.t(252, 253, 254, 255, 256);
        androidx.activity.a.t(257, 258, 264, 265, 266);
        androidx.activity.a.t(267, 284, 285, 286, 287);
        in.swiggy.android.feature.home.bookinghud.f.b(288);
        F = in.swiggy.android.feature.home.bookinghud.f.b(-1000000001);
        G = in.swiggy.android.feature.home.bookinghud.f.b(-1000000002);
        H = in.swiggy.android.feature.home.bookinghud.f.b(-1000000003);
        I = in.swiggy.android.feature.home.bookinghud.f.b(-1000000004);
        J = in.swiggy.android.feature.home.bookinghud.f.b(-1000000005);
        K = in.swiggy.android.feature.home.bookinghud.f.b(-1000000006);
        L = in.swiggy.android.feature.home.bookinghud.f.b(-1000000007);
        M = in.swiggy.android.feature.home.bookinghud.f.b(-1000000008);
        N = in.swiggy.android.feature.home.bookinghud.f.b(-1000000009);
        in.swiggy.android.feature.home.bookinghud.f.b(-1000000010);
    }

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }
}
