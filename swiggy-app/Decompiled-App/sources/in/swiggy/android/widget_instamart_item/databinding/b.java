package in.swiggy.android.widget_instamart_item.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m2;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends androidx.databinding.z {
    public static final SparseIntArray J;
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsStrikethroughTextView C;
    public final MaterialCardView D;
    public final DlsTextView E;
    public final ExoPlayerCustomVideoView F;
    public m2 G;
    public in.swiggy.android.splash_revamped.databinding.c H;
    public long I;
    public final AddItemButtonV2 w;
    public final ImageView x;
    public final DLSLottieAnimationView y;
    public final CardContainer z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget_instamart_item.e.price_cta_container, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(24, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, J);
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) objArrX[9];
        ImageView imageView = (ImageView) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        CardContainer cardContainer = (CardContainer) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[8];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) objArrX[3];
        this.w = addItemButtonV2;
        this.x = imageView;
        this.y = dLSLottieAnimationView;
        this.z = cardContainer;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.C = dlsStrikethroughTextView;
        this.D = materialCardView;
        this.E = dlsTextView3;
        this.F = exoPlayerCustomVideoView;
        this.I = -1L;
        addItemButtonV2.setTag(null);
        imageView.setTag(null);
        dLSLottieAnimationView.setTag(null);
        cardContainer.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        materialCardView.setTag(null);
        dlsTextView3.setTag(null);
        exoPlayerCustomVideoView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8388608;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (m2) obj;
        synchronized (this) {
            this.I |= 16777216;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0192  */
    /* JADX WARN: Code duplicated, block: B:104:0x0195  */
    /* JADX WARN: Code duplicated, block: B:107:0x019c  */
    /* JADX WARN: Code duplicated, block: B:108:0x019f  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:116:0x01af  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:134:0x0209  */
    /* JADX WARN: Code duplicated, block: B:135:0x020c  */
    /* JADX WARN: Code duplicated, block: B:137:0x020f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0211  */
    /* JADX WARN: Code duplicated, block: B:139:0x0219  */
    /* JADX WARN: Code duplicated, block: B:142:0x0221 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0223  */
    /* JADX WARN: Code duplicated, block: B:145:0x022b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x0239  */
    /* JADX WARN: Code duplicated, block: B:150:0x023b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0246  */
    /* JADX WARN: Code duplicated, block: B:154:0x024f  */
    /* JADX WARN: Code duplicated, block: B:157:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0260  */
    /* JADX WARN: Code duplicated, block: B:159:0x0263  */
    /* JADX WARN: Code duplicated, block: B:162:0x026c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0273  */
    /* JADX WARN: Code duplicated, block: B:166:0x027b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x027d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0282  */
    /* JADX WARN: Code duplicated, block: B:172:0x028c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0293  */
    /* JADX WARN: Code duplicated, block: B:177:0x029d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x029f  */
    /* JADX WARN: Code duplicated, block: B:180:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:186:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:189:0x02c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:192:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:196:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:203:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:206:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:211:0x0309 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x030b  */
    /* JADX WARN: Code duplicated, block: B:214:0x0310  */
    /* JADX WARN: Code duplicated, block: B:217:0x031a  */
    /* JADX WARN: Code duplicated, block: B:218:0x031d  */
    /* JADX WARN: Code duplicated, block: B:222:0x0326 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:223:0x0328  */
    /* JADX WARN: Code duplicated, block: B:225:0x032d  */
    /* JADX WARN: Code duplicated, block: B:228:0x0337  */
    /* JADX WARN: Code duplicated, block: B:229:0x033e  */
    /* JADX WARN: Code duplicated, block: B:233:0x0348 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x034a  */
    /* JADX WARN: Code duplicated, block: B:236:0x034f  */
    /* JADX WARN: Code duplicated, block: B:239:0x0359  */
    /* JADX WARN: Code duplicated, block: B:240:0x035c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0365 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x0367  */
    /* JADX WARN: Code duplicated, block: B:247:0x036c  */
    /* JADX WARN: Code duplicated, block: B:250:0x0376  */
    /* JADX WARN: Code duplicated, block: B:251:0x037d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0387 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x0389  */
    /* JADX WARN: Code duplicated, block: B:258:0x038e  */
    /* JADX WARN: Code duplicated, block: B:261:0x0398  */
    /* JADX WARN: Code duplicated, block: B:262:0x039f  */
    /* JADX WARN: Code duplicated, block: B:266:0x03a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:269:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:272:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:273:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:277:0x03cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:280:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:283:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:285:0x0417  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:73:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0138  */
    /* JADX WARN: Code duplicated, block: B:75:0x013b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x014a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0154  */
    /* JADX WARN: Code duplicated, block: B:85:0x015a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0163  */
    /* JADX WARN: Code duplicated, block: B:89:0x016a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0177  */
    /* JADX WARN: Code duplicated, block: B:95:0x017a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0181  */
    /* JADX WARN: Code duplicated, block: B:99:0x0188  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r106v0, types: [androidx.databinding.z, in.swiggy.android.widget_instamart_item.databinding.b] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:280:0x03d2
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 1599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget_instamart_item.databinding.b.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 33554432L;
        }
        C();
    }
}
