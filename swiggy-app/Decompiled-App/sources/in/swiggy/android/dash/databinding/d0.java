package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.maps.MapView;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z U;
    public static final SparseIntArray V;
    public final FrameLayout A;
    public final DlsTextView B;
    public final FrameLayout C;
    public final DlsTextView D;
    public final MapView E;
    public final View F;
    public final i0 G;
    public final IconTextView H;
    public final DlsTextView I;
    public final FrameLayout J;
    public final l0 K;
    public in.swiggy.android.dash.timeline.list.viewModel.u L;
    public final ConstraintLayout M;
    public final DlsTextView N;
    public final DlsTextView O;
    public final ConstraintLayout P;
    public final ImageView Q;
    public final DlsTextView R;
    public com.example.widget_inline_filters.databinding.b S;
    public long T;
    public final DlsTextView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(22);
        U = zVar;
        zVar.Q(0, new String[]{"layout_icon_and_text", "layout_timeline_top_view"}, new int[]{18, 19}, new int[]{in.swiggy.android.dash.i.layout_icon_and_text, in.swiggy.android.dash.i.layout_timeline_top_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.sentinal, 20);
        sparseIntArray.put(in.swiggy.android.dash.h.storeInfoLayout, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(androidx.databinding.g gVar, View view) {
        super(36, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 22, U, V);
        DlsTextView dlsTextView = (DlsTextView) objArrX[17];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[15];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[16];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[13];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[5];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[12];
        MapView mapView = (MapView) objArrX[3];
        View view2 = (View) objArrX[20];
        i0 i0Var = (i0) objArrX[18];
        IconTextView iconTextView = (IconTextView) objArrX[8];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[11];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[9];
        l0 l0Var = (l0) objArrX[19];
        this.w = dlsTextView;
        this.x = constraintLayout;
        this.y = dlsTextView2;
        this.z = constraintLayout2;
        this.A = frameLayout;
        this.B = dlsTextView3;
        this.C = frameLayout2;
        this.D = dlsTextView4;
        this.E = mapView;
        this.F = view2;
        this.G = i0Var;
        this.H = iconTextView;
        this.I = dlsTextView5;
        this.J = frameLayout3;
        this.K = l0Var;
        this.T = -1L;
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout2.setTag(null);
        frameLayout.setTag(null);
        dlsTextView3.setTag(null);
        frameLayout2.setTag(null);
        dlsTextView4.setTag(null);
        mapView.setTag(null);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[0];
        this.M = constraintLayout3;
        constraintLayout3.setTag(null);
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[10];
        this.N = dlsTextView6;
        dlsTextView6.setTag(null);
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[14];
        this.O = dlsTextView7;
        dlsTextView7.setTag(null);
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX[2];
        this.P = constraintLayout4;
        constraintLayout4.setTag(null);
        ImageView imageView = (ImageView) objArrX[4];
        this.Q = imageView;
        imageView.setTag(null);
        DlsTextView dlsTextView8 = (DlsTextView) objArrX[6];
        this.R = dlsTextView8;
        dlsTextView8.setTag(null);
        if (i0Var != null) {
            i0Var.f10148k = this;
        }
        iconTextView.setTag(null);
        dlsTextView5.setTag(null);
        frameLayout3.setTag(null);
        if (l0Var != null) {
            l0Var.f10148k = this;
        }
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
                    this.T |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= FileUtils.ONE_GB;
                    break;
                }
                return true;
            case 31:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 2147483648L;
                    break;
                }
                return true;
            case 32:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 4294967296L;
                    break;
                }
                return true;
            case 33:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 8589934592L;
                    break;
                }
                return true;
            case 34:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 17179869184L;
                    break;
                }
                return true;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 34359738368L;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.K.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.L = (in.swiggy.android.dash.timeline.list.viewModel.u) obj;
        synchronized (this) {
            this.T |= 68719476736L;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:16:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:228:0x0340 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:229:0x0342  */
    /* JADX WARN: Code duplicated, block: B:231:0x0347  */
    /* JADX WARN: Code duplicated, block: B:234:0x0350  */
    /* JADX WARN: Code duplicated, block: B:239:0x035c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x035e  */
    /* JADX WARN: Code duplicated, block: B:242:0x0363  */
    /* JADX WARN: Code duplicated, block: B:245:0x036c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0373  */
    /* JADX WARN: Code duplicated, block: B:250:0x037c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x037e  */
    /* JADX WARN: Code duplicated, block: B:253:0x0383  */
    /* JADX WARN: Code duplicated, block: B:256:0x038c  */
    /* JADX WARN: Code duplicated, block: B:257:0x0393  */
    /* JADX WARN: Code duplicated, block: B:261:0x039c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x039e  */
    /* JADX WARN: Code duplicated, block: B:264:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:267:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:268:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:272:0x03bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:273:0x03be  */
    /* JADX WARN: Code duplicated, block: B:275:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:278:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:279:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:283:0x03dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x03de  */
    /* JADX WARN: Code duplicated, block: B:286:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:289:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:290:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:294:0x03f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:297:0x0401  */
    /* JADX WARN: Code duplicated, block: B:300:0x0408  */
    /* JADX WARN: Code duplicated, block: B:301:0x040f  */
    /* JADX WARN: Code duplicated, block: B:305:0x0418 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:306:0x041a  */
    /* JADX WARN: Code duplicated, block: B:308:0x041f  */
    /* JADX WARN: Code duplicated, block: B:311:0x0428  */
    /* JADX WARN: Code duplicated, block: B:312:0x042f  */
    /* JADX WARN: Code duplicated, block: B:316:0x0438 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:317:0x043a  */
    /* JADX WARN: Code duplicated, block: B:319:0x043f  */
    /* JADX WARN: Code duplicated, block: B:322:0x0448  */
    /* JADX WARN: Code duplicated, block: B:323:0x044b  */
    /* JADX WARN: Code duplicated, block: B:327:0x0454 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x0456  */
    /* JADX WARN: Code duplicated, block: B:330:0x045b  */
    /* JADX WARN: Code duplicated, block: B:333:0x0464  */
    /* JADX WARN: Code duplicated, block: B:334:0x0467  */
    /* JADX WARN: Code duplicated, block: B:338:0x0470 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:339:0x0472  */
    /* JADX WARN: Code duplicated, block: B:341:0x0477  */
    /* JADX WARN: Code duplicated, block: B:344:0x0480  */
    /* JADX WARN: Code duplicated, block: B:345:0x0487  */
    /* JADX WARN: Code duplicated, block: B:349:0x0490 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:350:0x0492  */
    /* JADX WARN: Code duplicated, block: B:352:0x0497  */
    /* JADX WARN: Code duplicated, block: B:355:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:356:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:360:0x04b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:361:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:363:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:366:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:367:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:371:0x04cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:372:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:373:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:376:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:377:0x0524  */
    /* JADX WARN: Code duplicated, block: B:53:0x014a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0181  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b8  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:377:0x0524
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 1971
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dash.databinding.d0.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.T != 0) {
                    return true;
                }
                return this.G.p() || this.K.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.T = 137438953472L;
        }
        this.G.t();
        this.K.t();
        C();
    }
}
