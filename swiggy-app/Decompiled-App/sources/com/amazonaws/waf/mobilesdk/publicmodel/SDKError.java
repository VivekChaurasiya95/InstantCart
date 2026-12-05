package com.amazonaws.waf.mobilesdk.publicmodel;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.b.a.getTokenRefreshDelaySec;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class SDKError {
    private static int $10 = 0;
    private static int $11 = 1;
    public static final SDKError ERROR_INVOKING_GET_CHALLENGE_ENDPOINT;
    public static final SDKError ERROR_INVOKING_VERIFY_ENDPOINT;
    public static final SDKError INVALID_CHALLENGE;
    public static final SDKError INVALID_VERIFY_CHALLENGE_RESPONSE;
    public static final SDKError NETWORK_UNAVAILABLE;
    private static char SDKError = 0;
    public static final SDKError TOKEN_EXPIRED;
    public static final SDKError TOKEN_NOT_ACQUIRED;
    private static int WAFToken = 0;
    private static char e1 = 0;
    private static char findFromException = 0;
    private static int getMetricName = 1;
    private static int getValue = 1;
    private static int isTokenNullOrEmpty;
    private static char valueOf;
    private String values;

    /* JADX INFO: loaded from: classes3.dex */
    public static class valueOf extends SDKError {
        private static int $10 = 0;
        private static int $11 = 1;
        private static int SDKError = 0;
        private static int e1 = 1;
        private static long findFromException = 6903535831947339747L;
        private Exception valueOf;

        /* JADX WARN: Illegal instructions before constructor call */
        public valueOf(Exception exc) throws Throwable {
            Object[] objArr = new Object[1];
            b("逛䠗⁅ᢓ\uf0e2ꤸ腧离冓\u09c5", 55350 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr);
            super(((String) objArr[0]).intern(), (byte) 0);
            this.valueOf = exc;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x017a  */
        /* JADX WARN: Code duplicated, block: B:41:0x017b  */
        private static void b(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            int i3;
            int i4;
            int i5;
            int i6;
            Throwable cause;
            if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 81) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.b.a.getMaxErrorTokenRefreshDelayMSec getmaxerrortokenrefreshdelaymsec = new com.b.a.getMaxErrorTokenRefreshDelayMSec();
            getmaxerrortokenrefreshdelaymsec.findFromException = i2;
            int length = cArr.length;
            long[] jArr = new long[length];
            getmaxerrortokenrefreshdelaymsec.values = 0;
            while (true) {
                int i7 = getmaxerrortokenrefreshdelaymsec.values;
                i3 = 59176;
                i4 = 301999091;
                if (i7 >= cArr.length) {
                    break;
                }
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i7]), getmaxerrortokenrefreshdelaymsec, getmaxerrortokenrefreshdelaymsec};
                    Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(363609800);
                    if (objFindFromException == null) {
                        objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) (Color.argb(0, 0, 0, 0) + 49089), (KeyEvent.getMaxKeyCode() >> 16) + 423, 68 - (TypedValue.complexToFloat(0) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFloat(0) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), -236659154, false, "i", new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i7] = ((Long) ((Method) objFindFromException).invoke(null, objArr2)).longValue() ^ (findFromException ^ 532170259440957357L);
                    Object[] objArr3 = {getmaxerrortokenrefreshdelaymsec, getmaxerrortokenrefreshdelaymsec};
                    Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(301999091);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (View.MeasureSpec.getSize(0) + 59176), TextUtils.indexOf((CharSequence) "", '0', 0) + 241, 44 - Color.green(0), -163003627, false, "k", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException2).invoke(null, objArr3);
                } catch (Throwable th) {
                    cause = th.getCause();
                    if (cause != null) {
                        throw th;
                    }
                    throw cause;
                }
                cause = th.getCause();
                if (cause != null) {
                    throw th;
                }
                throw cause;
            }
            char[] cArr2 = new char[length];
            getmaxerrortokenrefreshdelaymsec.values = 0;
            while (true) {
                int i8 = getmaxerrortokenrefreshdelaymsec.values;
                if (i8 >= cArr.length) {
                    objArr[0] = new String(cArr2);
                    return;
                }
                int i9 = $11 + 13;
                $10 = i9 % 128;
                if (i9 % 2 != 0) {
                    i5 = i3;
                    i6 = i4;
                    cArr2[i8] = (char) jArr[i8];
                    Object[] objArr4 = {getmaxerrortokenrefreshdelaymsec, getmaxerrortokenrefreshdelaymsec};
                    Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(i6);
                    if (objFindFromException3 == null) {
                        objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (i5 - (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1))), 241 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 43, -163003627, false, "k", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException3).invoke(null, objArr4);
                    int i10 = 17 / 0;
                } else {
                    i5 = i3;
                    i6 = i4;
                    cArr2[i8] = (char) jArr[i8];
                    Object[] objArr5 = {getmaxerrortokenrefreshdelaymsec, getmaxerrortokenrefreshdelaymsec};
                    Object objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(i6);
                    if (objFindFromException4 == null) {
                        objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (i5 - View.MeasureSpec.getMode(0)), (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 240, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 43, -163003627, false, "k", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException4).invoke(null, objArr5);
                }
                i4 = i6;
                i3 = i5;
            }
        }

        @Override // com.amazonaws.waf.mobilesdk.publicmodel.SDKError
        public final isTokenNullOrEmpty.findFromException getMetricName() throws Throwable {
            String name = this.valueOf.getClass().getName();
            Object[] objArr = new Object[1];
            b("递밗", (AudioTrack.getMinVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMinVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 11383, objArr);
            String[] strArrSplit = name.split(((String) objArr[0]).intern());
            Object[] objArr2 = new Object[1];
            b("透纃䵬寕⪭㤈߸ᙾ\ue524\uf387쉿턽뾵踬鳗", (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 61090, objArr2);
            isTokenNullOrEmpty.findFromException findfromexception = new isTokenNullOrEmpty.findFromException(String.format(((String) objArr2[0]).intern(), strArrSplit[strArrSplit.length - 1]));
            int i2 = SDKError + 7;
            e1 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 26 / 0;
            }
            return findfromexception;
        }
    }

    static {
        SDKError();
        Object[] objArr = new Object[1];
        a("ڀ\udfde㍚ﶕ⨪쵋榶\uf033믹ᬮㆸ㿳隋㮉퍩Ჲ\uf53eᛔ\uf745䌭", 18 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr);
        NETWORK_UNAVAILABLE = new SDKError(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        a("뙊䒪扅\u0ae5虤\ud957㏁꼚䌊䳧涂\uf4f1ᆒ頷帝契\uf799\u244f", (ViewConfiguration.getLongPressTimeout() >> 16) + 16, objArr2);
        INVALID_CHALLENGE = new SDKError(((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        a("苔쿧妑\ue5ea\ud9e8땧嚌☁㊡\ueca0턥꤀\uf37b\uf423⺾鍘롐뚣靫纚츦䆾ᖋ䳫赹逴틶ᡵ\ue300挋\uf1d2Ḛ㹑ꥸ碧\uf1fe", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 33, objArr3);
        ERROR_INVOKING_GET_CHALLENGE_ENDPOINT = new SDKError(((String) objArr3[0]).intern());
        Object[] objArr4 = new Object[1];
        a("⥅\uda1c驘齈띐冗錚\uebff廋雠菳ㄫ㣂螼嫂娹漫픫ꢂ깊\uf823텬媍ﲣ꜈喂閭ሾ쐺崠칀圃", 30 - (Process.myPid() >> 22), objArr4);
        INVALID_VERIFY_CHALLENGE_RESPONSE = new SDKError(((String) objArr4[0]).intern());
        Object[] objArr5 = new Object[1];
        a("ܝ皤④邲낇칿\ud85d顭櫯懥昏⦦ᐶ↹䖼⒔\uea83㑈쬶́\u0dbe铋꾤㥻쫋찬椙\u2431䐔\ua9dd", 27 - (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), objArr5);
        ERROR_INVOKING_VERIFY_ENDPOINT = new SDKError(((String) objArr5[0]).intern());
        Object[] objArr6 = new Object[1];
        a("৲⁝頛圠컷꺴ꓫ診쎔⋔챠ṏꄖ쒨筢뾂\ued03┍", 16 - (AudioTrack.getMinVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMinVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), objArr6);
        TOKEN_NOT_ACQUIRED = new SDKError(((String) objArr6[0]).intern());
        Object[] objArr7 = new Object[1];
        a("\ue2cdᯔ䐜腍ว\u0e73㊲晣娃\ue9d6ᱍ熻橐\ue190", (ViewConfiguration.getJumpTapTimeout() >> 16) + 12, objArr7);
        TOKEN_EXPIRED = new SDKError(((String) objArr7[0]).intern());
        WAFToken = (getValue + 43) % 128;
    }

    private SDKError(String str) {
        this.values = str;
    }

    public static void SDKError() {
        findFromException = (char) 9765;
        valueOf = (char) 11842;
        e1 = (char) 47463;
        SDKError = (char) 16101;
    }

    private static void a(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 39) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        getTokenRefreshDelaySec gettokenrefreshdelaysec = new getTokenRefreshDelaySec();
        char[] cArr2 = new char[cArr.length - 2];
        gettokenrefreshdelaysec.valueOf = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i3 = gettokenrefreshdelaysec.valueOf;
            int i4 = 0;
            if (i3 >= cArr.length) {
                break;
            }
            cArr3[0] = cArr[i3];
            char c2 = 1;
            cArr3[1] = cArr[i3 + 1];
            int i5 = 58224;
            int i6 = 0;
            while (i6 < 16) {
                char c3 = cArr3[c2];
                char c4 = cArr3[i4];
                char c5 = c2;
                int i7 = (c4 + i5) ^ ((c4 << 4) + ((char) (((long) e1) ^ (-5852064941011484695L))));
                int i8 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(SDKError);
                    objArr2[2] = Integer.valueOf(i8);
                    objArr2[c5] = Integer.valueOf(i7);
                    objArr2[i4] = Integer.valueOf(c3);
                    Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-26776158);
                    Class cls = Integer.TYPE;
                    if (objFindFromException == null) {
                        objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) TextUtils.getTrimmedLength(""), (AudioTrack.getMinVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMinVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 379, (ViewConfiguration.getWindowTouchSlop() >> 8) + 44, 439323972, false, "w", new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c6 = cArr3[i4];
                    int i9 = i4;
                    int i10 = i6;
                    int i11 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) findFromException) ^ (-5852064941011484695L))));
                    int i12 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(valueOf);
                    objArr3[2] = Integer.valueOf(i12);
                    objArr3[c5] = Integer.valueOf(i11);
                    objArr3[i9] = Integer.valueOf(c6);
                    Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-26776158);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (AudioTrack.getMinVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMinVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), 379 - ExpandableListView.getPackedPositionGroup(0L), 44 - View.MeasureSpec.getMode(i9), 439323972, false, "w", new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[i9] = ((Character) ((Method) objFindFromException2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i6 = i10 + 1;
                    c2 = c5;
                    i4 = i9;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char c7 = c2;
            int i13 = i4;
            int i14 = gettokenrefreshdelaysec.valueOf;
            cArr2[i14 - 2] = (char) (cArr3[i13] ^ cArr[i14 - 2]);
            cArr2[i14 - 1] = (char) (cArr[i14 - 1] ^ cArr3[c7]);
            Object[] objArr4 = new Object[2];
            objArr4[c7] = gettokenrefreshdelaysec;
            objArr4[i13] = gettokenrefreshdelaysec;
            Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-982691388);
            if (objFindFromException3 == null) {
                objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 379, 44 - KeyEvent.getDeadChar(i13, i13), 556118306, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objFindFromException3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr2, 0, i2);
        int i15 = $11 + 79;
        $10 = i15 % 128;
        if (i15 % 2 != 0) {
            throw null;
        }
    }

    public static SDKError findFromException(Exception exc) {
        Throwable cause;
        int i2 = getMetricName;
        isTokenNullOrEmpty = (i2 + 121) % 128;
        if (exc instanceof ExecutionException) {
            isTokenNullOrEmpty = (i2 + 117) % 128;
            cause = exc.getCause();
        } else {
            cause = exc;
        }
        if (!(cause instanceof com.amazonaws.waf.mobilesdk.d.SDKError)) {
            return new valueOf(exc);
        }
        int i3 = getMetricName + 23;
        isTokenNullOrEmpty = i3 % 128;
        if (i3 % 2 == 0) {
            return ((com.amazonaws.waf.mobilesdk.d.SDKError) cause).values();
        }
        ((com.amazonaws.waf.mobilesdk.d.SDKError) cause).values();
        throw null;
    }

    public isTokenNullOrEmpty.findFromException getMetricName() throws Throwable {
        Object[] objArr = new Object[1];
        a("\ud99c\uf20c朧ꕇƩ硙䰍惸뙲ꄺ䀲镜珱܂\udf3d硋헵૫", 15 - ExpandableListView.getPackedPositionGroup(0L), objArr);
        isTokenNullOrEmpty.findFromException findfromexception = new isTokenNullOrEmpty.findFromException(String.format(((String) objArr[0]).intern(), this.values));
        int i2 = isTokenNullOrEmpty + 15;
        getMetricName = i2 % 128;
        if (i2 % 2 != 0) {
            return findfromexception;
        }
        throw null;
    }

    public String getValue() {
        int i2 = isTokenNullOrEmpty + 109;
        int i3 = i2 % 128;
        getMetricName = i3;
        int i4 = i2 % 2;
        String str = this.values;
        if (i4 == 0) {
            throw null;
        }
        isTokenNullOrEmpty = (i3 + 67) % 128;
        return str;
    }

    public String toString() {
        int i2 = isTokenNullOrEmpty + 59;
        getMetricName = i2 % 128;
        if (i2 % 2 != 0) {
            return getValue();
        }
        getValue();
        throw null;
    }

    public /* synthetic */ SDKError(String str, byte b) {
        this(str);
    }
}
