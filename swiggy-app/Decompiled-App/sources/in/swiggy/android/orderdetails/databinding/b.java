package in.swiggy.android.orderdetails.databinding;

import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.camera.camera2.internal.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressCategory;
import defpackage.w;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dash.view.DottedVerticalDividerView;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.orderdetails.data.TrackingStatus;
import in.swiggy.android.orderdetails.i;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.track.n;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.android.view.SwiggyViewPager;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z c0;
    public static final SparseIntArray p0;
    public final FrameLayout A;
    public final SwiggyTextView B;
    public final SwiggyViewPager C;
    public final SwiggyTextView D;
    public final IconTextView E;
    public final DottedVerticalDividerView F;
    public final DlsIcon G;
    public in.swiggy.android.orderdetails.viewmodel.account.g H;
    public final ShimmerFrameLayout I;
    public final SwiggyTextView J;
    public final SwiggyTextView K;
    public final View L;
    public final ConstraintLayout M;
    public final SwiggyTextView N;
    public final LinearLayout O;
    public final LinearLayout P;
    public final FrameLayout Q;
    public final g R;
    public final FrameLayout S;
    public final f T;
    public final SwiggyTextView U;
    public final LinearLayout V;
    public final DottedVerticalDividerView W;
    public final RelativeLayout X;
    public final LinearLayout Y;
    public long Z;
    public final SwiggyTextView w;
    public final View x;
    public final IconTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(32);
        c0 = zVar;
        zVar.Q(23, new String[]{"v2_item_illustration_details"}, new int[]{25}, new int[]{in.swiggy.android.orderdetails.g.v2_item_illustration_details});
        zVar.Q(24, new String[]{"toing_error_layout"}, new int[]{26}, new int[]{in.swiggy.android.orderdetails.g.toing_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        p0 = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.orderdetails.f.tool_bar, 27);
        sparseIntArray.put(in.swiggy.android.orderdetails.f.divider_view, 28);
        sparseIntArray.put(in.swiggy.android.orderdetails.f.summaryLayout, 29);
        sparseIntArray.put(in.swiggy.android.orderdetails.f.restaurantLocationITv, 30);
        sparseIntArray.put(in.swiggy.android.orderdetails.f.onTimeContainer, 31);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(16, view, gVar);
        Object[] objArrX = z.x(gVar, view, 32, c0, p0);
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[22];
        View view2 = (View) objArrX[28];
        IconTextView iconTextView = (IconTextView) objArrX[18];
        DlsTextView dlsTextView = (DlsTextView) objArrX[19];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[16];
        SwiggyViewPager swiggyViewPager = (SwiggyViewPager) objArrX[20];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[3];
        IconTextView iconTextView2 = (IconTextView) objArrX[15];
        DottedVerticalDividerView dottedVerticalDividerView = (DottedVerticalDividerView) objArrX[8];
        DlsIcon dlsIcon = (DlsIcon) objArrX[10];
        this.w = swiggyTextView;
        this.x = view2;
        this.y = iconTextView;
        this.z = dlsTextView;
        this.A = frameLayout;
        this.B = swiggyTextView2;
        this.C = swiggyViewPager;
        this.D = swiggyTextView3;
        this.E = iconTextView2;
        this.F = dottedVerticalDividerView;
        this.G = dlsIcon;
        this.Z = -1L;
        swiggyTextView.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        this.I = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        SwiggyTextView swiggyTextView4 = (SwiggyTextView) objArrX[11];
        this.J = swiggyTextView4;
        swiggyTextView4.setTag(null);
        SwiggyTextView swiggyTextView5 = (SwiggyTextView) objArrX[12];
        this.K = swiggyTextView5;
        swiggyTextView5.setTag(null);
        View view3 = (View) objArrX[13];
        this.L = view3;
        view3.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[14];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        SwiggyTextView swiggyTextView6 = (SwiggyTextView) objArrX[17];
        this.N = swiggyTextView6;
        swiggyTextView6.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        this.O = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[21];
        this.P = linearLayout2;
        linearLayout2.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[23];
        this.Q = frameLayout2;
        frameLayout2.setTag(null);
        g gVar2 = (g) objArrX[25];
        this.R = gVar2;
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        FrameLayout frameLayout3 = (FrameLayout) objArrX[24];
        this.S = frameLayout3;
        frameLayout3.setTag(null);
        f fVar = (f) objArrX[26];
        this.T = fVar;
        if (fVar != null) {
            fVar.f10148k = this;
        }
        SwiggyTextView swiggyTextView7 = (SwiggyTextView) objArrX[4];
        this.U = swiggyTextView7;
        swiggyTextView7.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArrX[5];
        this.V = linearLayout3;
        linearLayout3.setTag(null);
        DottedVerticalDividerView dottedVerticalDividerView2 = (DottedVerticalDividerView) objArrX[6];
        this.W = dottedVerticalDividerView2;
        dottedVerticalDividerView2.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[7];
        this.X = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout4 = (LinearLayout) objArrX[9];
        this.Y = linearLayout4;
        linearLayout4.setTag(null);
        iconTextView.setTag(null);
        dlsTextView.setTag(null);
        frameLayout.setTag(null);
        swiggyTextView2.setTag(null);
        swiggyViewPager.setTag(null);
        swiggyTextView3.setTag(null);
        iconTextView2.setTag(null);
        dottedVerticalDividerView.setTag(null);
        dlsIcon.setTag(null);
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
                    this.Z |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 == 0) {
                    synchronized (this) {
                        this.Z |= 16;
                        break;
                    }
                    return true;
                }
                if (i3 == 44) {
                    synchronized (this) {
                        this.Z |= 65536;
                        break;
                    }
                    return true;
                }
                if (i3 == 218) {
                    synchronized (this) {
                        this.Z |= 131072;
                        break;
                    }
                    return true;
                }
                if (i3 == 135) {
                    synchronized (this) {
                        this.Z |= 262144;
                        break;
                    }
                    return true;
                }
                if (i3 == 87) {
                    synchronized (this) {
                        this.Z |= 524288;
                        break;
                    }
                    return true;
                }
                if (i3 != 210) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 32768;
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
        this.R.J(lifecycleOwner);
        this.T.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.orderdetails.viewmodel.account.g gVar = (in.swiggy.android.orderdetails.viewmodel.account.g) obj;
        R(4, gVar);
        this.H = gVar;
        synchronized (this) {
            this.Z |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x016c  */
    /* JADX WARN: Code duplicated, block: B:103:0x016f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0176  */
    /* JADX WARN: Code duplicated, block: B:108:0x017b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x018b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0194 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x0215  */
    /* JADX WARN: Code duplicated, block: B:153:0x0266  */
    /* JADX WARN: Code duplicated, block: B:167:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:170:0x02cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:172:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:175:0x02db  */
    /* JADX WARN: Code duplicated, block: B:176:0x02de  */
    /* JADX WARN: Code duplicated, block: B:178:0x02e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:181:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:182:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:184:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:185:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:187:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:188:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:192:0x030a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:28:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:321:0x07af  */
    /* JADX WARN: Code duplicated, block: B:324:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:338:0x081e  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:340:0x082b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:341:0x082d  */
    /* JADX WARN: Code duplicated, block: B:342:0x082f  */
    /* JADX WARN: Code duplicated, block: B:345:0x083c  */
    /* JADX WARN: Code duplicated, block: B:346:0x083e  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:353:0x084d  */
    /* JADX WARN: Code duplicated, block: B:357:0x0876  */
    /* JADX WARN: Code duplicated, block: B:360:0x0897 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:361:0x0899  */
    /* JADX WARN: Code duplicated, block: B:362:0x089c  */
    /* JADX WARN: Code duplicated, block: B:365:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:366:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:369:0x08b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:370:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:372:0x08be  */
    /* JADX WARN: Code duplicated, block: B:375:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:376:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:379:0x08d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:380:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:382:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:387:0x0904  */
    /* JADX WARN: Code duplicated, block: B:391:0x0914  */
    /* JADX WARN: Code duplicated, block: B:393:0x0929  */
    /* JADX WARN: Code duplicated, block: B:396:0x0933 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:397:0x0935  */
    /* JADX WARN: Code duplicated, block: B:398:0x0938  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:400:0x093c  */
    /* JADX WARN: Code duplicated, block: B:401:0x0941  */
    /* JADX WARN: Code duplicated, block: B:403:0x0956  */
    /* JADX WARN: Code duplicated, block: B:406:0x0961 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:407:0x0963  */
    /* JADX WARN: Code duplicated, block: B:408:0x0966  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:410:0x0969 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:411:0x096b  */
    /* JADX WARN: Code duplicated, block: B:413:0x0977  */
    /* JADX WARN: Code duplicated, block: B:414:0x097f  */
    /* JADX WARN: Code duplicated, block: B:417:0x0987  */
    /* JADX WARN: Code duplicated, block: B:418:0x098b  */
    /* JADX WARN: Code duplicated, block: B:421:0x099b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:422:0x099d  */
    /* JADX WARN: Code duplicated, block: B:423:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:426:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:427:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:430:0x09b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:431:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:433:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:436:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:438:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:440:0x09e6  */
    /* JADX WARN: Code duplicated, block: B:441:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:444:0x09f2  */
    /* JADX WARN: Code duplicated, block: B:446:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:447:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:450:0x0a09 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:451:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:453:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:456:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:457:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:461:0x0a26 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:462:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:464:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:467:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:469:0x0a76  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:600:0x0848 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0845 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x0843 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x0841 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x084a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x010e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x0119  */
    /* JADX WARN: Code duplicated, block: B:74:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0122  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:80:0x0130  */
    /* JADX WARN: Code duplicated, block: B:81:0x0133  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0138  */
    /* JADX WARN: Code duplicated, block: B:86:0x0140  */
    /* JADX WARN: Code duplicated, block: B:88:0x0146  */
    /* JADX WARN: Code duplicated, block: B:89:0x0148  */
    /* JADX WARN: Code duplicated, block: B:91:0x014c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0159  */
    /* JADX WARN: Code duplicated, block: B:96:0x015c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0162  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r105v0, types: [androidx.databinding.z, in.swiggy.android.orderdetails.databinding.b] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r4v121 */
    /* JADX WARN: Type inference failed for: r4v122 */
    /* JADX WARN: Type inference failed for: r4v123 */
    /* JADX WARN: Type inference failed for: r4v124 */
    /* JADX WARN: Type inference failed for: r4v125 */
    /* JADX WARN: Type inference failed for: r4v126 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float dimension;
        String str;
        String str2;
        String str3;
        String str4;
        String strJ;
        String str5;
        String str6;
        Icon icon;
        Spanned spannedFromHtml;
        in.swiggy.android.viewmodelfactoryutils.f fVar;
        in.swiggy.android.commonsui.viewpager.indicatordots.b bVar;
        in.swiggy.android.orderdetails.viewmodel.account.a aVar;
        ObservableBoolean observableBoolean;
        String string;
        ObservableArrayList observableArrayList;
        in.swiggy.android.orderdetails.viewmodel.account.a aVar2;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        ?? r16;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i8;
        boolean z8;
        boolean z9;
        long j8;
        int i9;
        in.swiggy.android.viewmodelfactoryutils.f fVar2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String strD0;
        int i10;
        long j9;
        boolean z14;
        int i11;
        ObservableArrayList observableArrayList2;
        ObservableBoolean observableBoolean2;
        boolean z15;
        in.swiggy.android.orderdetails.viewmodel.account.a aVar3;
        in.swiggy.android.commonsui.viewpager.indicatordots.b bVar2;
        in.swiggy.android.orderdetails.viewmodel.account.a aVar4;
        int i12;
        boolean z16;
        Icon iconA;
        long j10;
        long j11;
        int i13;
        int i14;
        long j12;
        boolean z17;
        int i15;
        String str7;
        String str8;
        ?? r4;
        String str9;
        long j13;
        ?? r5;
        long j14;
        String str10;
        int i16;
        boolean z18;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean3;
        ObservableField observableField;
        boolean zIsEmpty;
        ConstraintLayout constraintLayout;
        float dimension2;
        int i17;
        long j15;
        ObservableField observableField2;
        Order order;
        String str11;
        String string2;
        String string3;
        long j16;
        ?? r6;
        ?? r7;
        long j17;
        Address address;
        String str12;
        StringBuilder sb;
        String str13;
        String str14;
        ObservableField observableField3;
        String strO;
        String str15;
        int length;
        int i18;
        int i19;
        int i20;
        int i21;
        ObservableBoolean observableBoolean4;
        boolean z19;
        long j18;
        String str16;
        String str17;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean5;
        boolean z20;
        long j19;
        ObservableInt observableInt3;
        Address address2;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        boolean z21;
        synchronized (this) {
            j2 = this.Z;
            this.Z = 0L;
        }
        in.swiggy.android.orderdetails.viewmodel.account.g gVar = this.H;
        long j20 = 4194303 & j2;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j20 != 0) {
            if ((j2 & 2097169) != 0) {
                fVar2 = gVar != null ? gVar.g1 : null;
                R(0, fVar2);
            } else {
                fVar2 = null;
            }
            if ((j2 & 2097170) != 0) {
                j3 = 2113552;
                ObservableBoolean observableBoolean8 = gVar != null ? gVar.V1 : null;
                R(1, observableBoolean8);
                z10 = observableBoolean8 != null ? observableBoolean8.b : false;
                j4 = 2105360;
                if ((j2 & 2097172) != 0) {
                    if (gVar != null) {
                        observableBoolean7 = gVar.T1;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(2, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z21 = observableBoolean7.b;
                    } else {
                        z21 = false;
                    }
                    z11 = !z21;
                } else {
                    z11 = false;
                }
                if ((j2 & 2097176) != 0) {
                    if (gVar != null) {
                        observableBoolean6 = gVar.w;
                    } else {
                        observableBoolean6 = null;
                    }
                    j5 = 8589934592L;
                    R(3, observableBoolean6);
                    z12 = observableBoolean6 != null ? observableBoolean6.b : false;
                    if ((j2 & 2621456) != 0 || gVar == null) {
                        z13 = false;
                    } else {
                        z13 = gVar.c1;
                    }
                    if ((j2 & 2166800) != 0 || gVar == null) {
                        j6 = 2101264;
                        strD0 = null;
                    } else {
                        Order order2 = (Order) gVar.U.b;
                        if (order2 == null || (address2 = order2.mDeliveryAddress) == null) {
                            j6 = 2101264;
                            strD0 = "";
                        } else {
                            j6 = 2101264;
                            ((in.swiggy.address.utils.c) gVar.I).getClass();
                            strD0 = com.bumptech.glide.d.D0(address2.x());
                        }
                    }
                    if ((j2 & 2097200) == 0) {
                        i10 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt3 = gVar.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(5, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    j9 = j2 & 2097232;
                    if (j9 != 0) {
                        if (gVar != null) {
                            observableBoolean5 = gVar.U1;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(6, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z20 = observableBoolean5.b;
                        } else {
                            z20 = false;
                        }
                        if (j9 != 0) {
                            if (z20) {
                                j19 = 2147483648L;
                            } else {
                                j19 = FileUtils.ONE_GB;
                            }
                            j2 |= j19;
                        }
                        if (z20) {
                            i11 = 4;
                        } else {
                            i11 = 0;
                        }
                        z14 = !z20;
                    } else {
                        z14 = false;
                        i11 = 0;
                    }
                    if ((j2 & 2097296) != 0) {
                        if (gVar != null) {
                            observableArrayList2 = gVar.Q;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(7, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j2 & 2097424) != 0) {
                        if (gVar != null) {
                            observableBoolean2 = gVar.W1;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(8, observableBoolean2);
                        z15 = observableBoolean2 != null ? observableBoolean2.b : false;
                        if ((j2 & 3145744) != 0 || gVar == null) {
                            z4 = false;
                        } else {
                            z4 = gVar.e1;
                        }
                        if ((j2 & 2097168) != 0 || gVar == null) {
                            aVar3 = null;
                            bVar2 = null;
                            aVar2 = null;
                        } else {
                            in.swiggy.android.commonsui.viewpager.indicatordots.b bVar3 = gVar.c2;
                            in.swiggy.android.orderdetails.viewmodel.account.a aVar5 = new in.swiggy.android.orderdetails.viewmodel.account.a(gVar, 0);
                            aVar2 = new in.swiggy.android.orderdetails.viewmodel.account.a(gVar, 1);
                            bVar2 = bVar3;
                            aVar3 = aVar5;
                        }
                        if ((j2 & 2097680) != 0) {
                            aVar4 = aVar3;
                            if (gVar != null) {
                                observableInt2 = gVar.W;
                            } else {
                                observableInt2 = null;
                            }
                            bVar = bVar2;
                            R(9, observableInt2);
                            i12 = observableInt2 != null ? observableInt2.b : 0;
                            if ((j2 & 2228240) != 0 || gVar == null) {
                                i4 = i12;
                                z16 = z14;
                                z6 = z15;
                                fVar = fVar2;
                                iconA = null;
                            } else {
                                in.swiggy.android.swiggylocation.base.a aVar6 = gVar.I;
                                i4 = i12;
                                Object obj = gVar.U.b;
                                if (obj != null) {
                                    Order order3 = (Order) obj;
                                    z16 = z14;
                                    z6 = z15;
                                    fVar = fVar2;
                                    Address address3 = (Address) m.t().a(order3.mDeliveryAddress.t1(), Address.class);
                                    String addressCategory = order3.mDeliveryAddress.getAddressCategory();
                                    if (addressCategory == null) {
                                        str16 = null;
                                    } else if (addressCategory.equals(String.valueOf(AddressCategory.ADDRESS_CATEGORY_HOME.INSTANCE.f26916a))) {
                                        str16 = "Home";
                                    } else if (addressCategory.equals(String.valueOf(AddressCategory.ADDRESS_CATEGORY_WORK.INSTANCE.f26916a))) {
                                        str16 = "Work";
                                    } else if (addressCategory.equals(String.valueOf(AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE.f26916a))) {
                                        str16 = "Other";
                                    } else if (addressCategory.equals(String.valueOf(AddressCategory.ADDRESS_CATEGORY_FRIENDS_AND_FAMILY.INSTANCE.f26916a))) {
                                        str16 = "Friends and Family";
                                    } else {
                                        str16 = null;
                                    }
                                    address3.q0(str16);
                                    String userIntentAddressCategory = order3.mDeliveryAddress.getUserIntentAddressCategory();
                                    if (userIntentAddressCategory == null) {
                                        str17 = null;
                                    } else if (userIntentAddressCategory.equals(String.valueOf(AddressCategory.ADDRESS_CATEGORY_HOME.INSTANCE.f26916a))) {
                                        str17 = "Home";
                                    } else if (userIntentAddressCategory.equals(String.valueOf(AddressCategory.ADDRESS_CATEGORY_WORK.INSTANCE.f26916a))) {
                                        str17 = "Work";
                                    } else if (userIntentAddressCategory.equals(String.valueOf(AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE.f26916a))) {
                                        str17 = "Other";
                                    } else {
                                        str17 = null;
                                    }
                                    address3.o1(str17);
                                    in.swiggy.android.swiggylocation.base.a aVar7 = gVar.I;
                                    AddressIconSize addressIconSize = AddressIconSize.size20;
                                    iconA = in.swiggy.android.swiggylocation.base.a.b(aVar7, address3, addressIconSize, 4);
                                    if (iconA == null) {
                                        iconA = in.swiggy.android.swiggylocation.base.a.a(aVar6, addressIconSize, 2);
                                    }
                                } else {
                                    z16 = z14;
                                    z6 = z15;
                                    fVar = fVar2;
                                    iconA = in.swiggy.android.swiggylocation.base.a.a(aVar6, AddressIconSize.size20, 2);
                                }
                            }
                            j10 = j2 & 2098192;
                            if (j10 != 0) {
                                if (gVar != null) {
                                    observableBoolean4 = gVar.Y;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z19 = observableBoolean4.b;
                                } else {
                                    z19 = false;
                                }
                                if (j10 != 0) {
                                    if (z19) {
                                        j18 = 34896609280L;
                                    } else {
                                        j18 = 17448304640L;
                                    }
                                    j11 = j2 | j18;
                                } else {
                                    j11 = j2;
                                }
                                if (z19) {
                                    i13 = 0;
                                } else {
                                    i13 = 8;
                                }
                                i14 = z19 ? 8 : 0;
                                int i22 = i13;
                                if ((j11 & 2359312) != 0 || gVar == null) {
                                    icon = iconA;
                                    i7 = i14;
                                    j12 = j11;
                                    i3 = i11;
                                    observableBoolean = observableBoolean2;
                                    z17 = z10;
                                    z7 = z11;
                                    i8 = i10;
                                    z3 = z12;
                                    z8 = z13;
                                    observableArrayList = observableArrayList2;
                                    i15 = 0;
                                    spannedFromHtml = null;
                                } else {
                                    icon = iconA;
                                    i7 = i14;
                                    ObservableBoolean observableBoolean9 = gVar.Y;
                                    j12 = j11;
                                    ObservableField observableField4 = gVar.U;
                                    i3 = i11;
                                    observableBoolean = observableBoolean2;
                                    ObservableInt observableInt4 = gVar.X;
                                    z17 = z10;
                                    ObservableInt observableInt5 = gVar.W;
                                    String strM = "";
                                    z7 = z11;
                                    i8 = i10;
                                    z3 = z12;
                                    z8 = z13;
                                    observableArrayList = observableArrayList2;
                                    if (v.t(gVar.a4(), "enable_order_detail_ui_changes", "true")) {
                                        Order order4 = (Order) observableField4.b;
                                        gVar.W1.f(order4 != null && order4.mOnTime && order4.isSwiggyBlackApplicable);
                                        if (order4 != null) {
                                            observableInt4.f(gVar.Y3().a(in.swiggy.android.commonsui.ui.f.blackGrape90));
                                            String string4 = gVar.Y3().getString(i.order_in_progress);
                                            if (x.q(order4.mPostStatus, "cancelled", true)) {
                                                String strD = gVar.Y3().d(i.cancelled_on, in.swiggy.android.apputils.x.e(Long.valueOf(order4.mCancellationTime)));
                                                if (order4.mIsRefundInitiated) {
                                                    strM = order4.cancellationRefundAmount == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? l.p(gVar.Y3().getString(i.refund_generated), " <b> ", s.q(order4.mTotalAmount), "</b>") : l.p(gVar.Y3().getString(i.refund_generated), " <b> ", s.q(order4.cancellationRefundAmount), "</b>");
                                                }
                                                gVar.C0 = TrackingStatus.NON_TRACKABLE;
                                                observableInt5.f(50);
                                                observableInt4.f(gVar.Y3().a(in.swiggy.android.commonsui.ui.f.melonRed100));
                                                observableBoolean9.f(true);
                                                string4 = strD;
                                            } else {
                                                String str18 = order4.mOrderDeliveryStatus;
                                                str18.getClass();
                                                Locale locale = Locale.getDefault();
                                                locale.getClass();
                                                String lowerCase = str18.toLowerCase(locale);
                                                lowerCase.getClass();
                                                if (lowerCase.equals(Order.ORDER_STATUS_DELIVERED)) {
                                                    String strM2 = w.m(gVar.Y3().getString(i.order_delivered_on), " ", in.swiggy.android.apputils.x.e(Long.valueOf(order4.mDeliveredTime)));
                                                    strM = order4.f() ? w.n(" ", gVar.Y3().getString(i.by), " ", order4.mDeliveryBoy.mName) : "";
                                                    if (order4.e()) {
                                                        strM2 = w.m(gVar.Y3().getString(i.self_pickup_order_picked_up_on), " ", in.swiggy.android.apputils.x.e(Long.valueOf(order4.mDeliveredTime)));
                                                    }
                                                    string4 = strM2;
                                                    observableInt5.f(7);
                                                    observableInt4.f(gVar.Y3().a(in.swiggy.android.orderdetails.c.check_green));
                                                    gVar.C0 = TrackingStatus.NON_TRACKABLE;
                                                } else {
                                                    strM = order4.f() ? com.airbnb.lottie.compose.a.n(gVar.Y3().getString(i.delivery_executive), order4.mDeliveryBoy.mName, " ", gVar.Y3().getString(i.assiged), " ") : "";
                                                    gVar.C0 = TrackingStatus.TRACKABLE;
                                                    observableInt5.f(34);
                                                }
                                            }
                                            String str19 = strM;
                                            if (!com.bumptech.glide.d.a0(str19)) {
                                                int length2 = str19.length() - 1;
                                                int i23 = 0;
                                                boolean z22 = false;
                                                while (i23 <= length2) {
                                                    boolean z23 = Intrinsics.f(str19.charAt(!z22 ? i23 : length2), 32) <= 0;
                                                    if (z22) {
                                                        if (!z23) {
                                                            break;
                                                        } else {
                                                            length2--;
                                                        }
                                                    } else if (z23) {
                                                        i23++;
                                                    } else {
                                                        z22 = true;
                                                    }
                                                }
                                                string4 = w.m(string4, "<br>", str19.subSequence(i23, length2 + 1).toString());
                                            }
                                            gVar.u4();
                                            spannedFromHtml = Html.fromHtml(string4);
                                            spannedFromHtml.getClass();
                                        } else {
                                            spannedFromHtml = Html.fromHtml("");
                                            spannedFromHtml.getClass();
                                        }
                                        i15 = 0;
                                    } else {
                                        Order order5 = (Order) observableField4.b;
                                        if (order5 != null) {
                                            observableInt4.f(gVar.Y3().a(in.swiggy.android.commonsui.ui.f.blackGrape90));
                                            if (x.q(order5.mPostStatus, "cancelled", true)) {
                                                strO = gVar.Y3().d(i.cancelled_on, in.swiggy.android.apputils.x.e(Long.valueOf(order5.mCancellationTime)));
                                                strM = order5.mIsRefundInitiated ? order5.cancellationRefundAmount == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? l.p(gVar.Y3().getString(i.refund_generated), " <b> ", s.q(order5.mTotalAmount), "</b>") : l.p(gVar.Y3().getString(i.refund_generated), " <b> ", s.q(order5.cancellationRefundAmount), "</b>") : "";
                                                gVar.C0 = TrackingStatus.NON_TRACKABLE;
                                                observableInt5.f(50);
                                                observableInt4.f(gVar.Y3().a(in.swiggy.android.commonsui.ui.f.melonRed100));
                                                observableBoolean9.f(true);
                                            } else {
                                                int i24 = order5.mOrderPlacementStatus;
                                                if (i24 == 0) {
                                                    strO = gVar.Y3().getString(i.order_confirmation_awiting);
                                                    List listJ = a0.j("pickedup", Order.ORDER_STATUS_DELIVERED, "confirmed", "arrived");
                                                    String str20 = order5.mOrderDeliveryStatus;
                                                    str20.getClass();
                                                    Locale locale2 = Locale.getDefault();
                                                    locale2.getClass();
                                                    String lowerCase2 = str20.toLowerCase(locale2);
                                                    lowerCase2.getClass();
                                                    if (lowerCase2.equals(Order.ORDER_STATUS_DELIVERED)) {
                                                        strO = w.m(gVar.Y3().getString(i.order_delivered_on), " ", in.swiggy.android.apputils.x.e(Long.valueOf(order5.mDeliveredTime)));
                                                        strM = order5.f() ? w.n(" ", gVar.Y3().getString(i.by), " ", order5.mDeliveryBoy.mName) : "";
                                                        if (order5.e()) {
                                                            strO = w.m(gVar.Y3().getString(i.self_pickup_order_picked_up_on), " ", in.swiggy.android.apputils.x.e(Long.valueOf(order5.mDeliveredTime)));
                                                        }
                                                        observableInt5.f(7);
                                                        observableInt4.f(gVar.Y3().a(in.swiggy.android.orderdetails.c.check_green));
                                                        gVar.C0 = TrackingStatus.NON_TRACKABLE;
                                                    } else {
                                                        String str21 = order5.mOrderDeliveryStatus;
                                                        str21.getClass();
                                                        Locale locale3 = Locale.getDefault();
                                                        locale3.getClass();
                                                        String lowerCase3 = str21.toLowerCase(locale3);
                                                        lowerCase3.getClass();
                                                        if (lowerCase3.equals("pickedup")) {
                                                            strO = gVar.Y3().getString(i.order_pickedup);
                                                            if (order5.f()) {
                                                                strO = w.m(order5.mDeliveryBoy.mName, " ", gVar.Y3().getString(i.has_pickedup));
                                                            }
                                                            observableInt5.f(12);
                                                            gVar.C0 = TrackingStatus.TRACKABLE;
                                                        } else {
                                                            int size = listJ.size();
                                                            int i25 = 0;
                                                            while (true) {
                                                                if (i25 >= size) {
                                                                    i15 = 0;
                                                                    if (!order5.f()) {
                                                                        break;
                                                                    }
                                                                    strM = com.airbnb.lottie.compose.a.n(gVar.Y3().getString(i.delivery_executive), order5.mDeliveryBoy.mName, " ", gVar.Y3().getString(i.assiged), " ");
                                                                    break;
                                                                }
                                                                String str22 = order5.mOrderDeliveryStatus;
                                                                str22.getClass();
                                                                Locale locale4 = Locale.getDefault();
                                                                locale4.getClass();
                                                                String lowerCase4 = str22.toLowerCase(locale4);
                                                                lowerCase4.getClass();
                                                                i15 = 0;
                                                                if (StringsKt.K(lowerCase4, (CharSequence) listJ.get(i25), false)) {
                                                                    strM = in.swiggy.android.apputils.x.e(Long.valueOf(order5.mOrderTime));
                                                                    break;
                                                                }
                                                                i25++;
                                                            }
                                                            gVar.C0 = TrackingStatus.TRACKABLE;
                                                            observableInt5.f(34);
                                                        }
                                                    }
                                                } else {
                                                    i15 = 0;
                                                    if (i24 == 1) {
                                                        strO = l.o(gVar.Y3().getString(i.order_processing), " ");
                                                        String str23 = order5.mOrderDeliveryStatus;
                                                        str23.getClass();
                                                        Locale locale5 = Locale.getDefault();
                                                        locale5.getClass();
                                                        String lowerCase5 = str23.toLowerCase(locale5);
                                                        lowerCase5.getClass();
                                                        switch (lowerCase5.hashCode()) {
                                                            case -804109473:
                                                                if (!lowerCase5.equals("confirmed")) {
                                                                    strO = gVar.Y3().getString(i.order_confirmed);
                                                                    String str24 = order5.defaultDeliveryText;
                                                                    str24.getClass();
                                                                    strM = order5.e() ? "" : str24;
                                                                    observableInt5.f(34);
                                                                    gVar.C0 = TrackingStatus.TRACKABLE;
                                                                } else {
                                                                    strO = gVar.Y3().getString(i.order_confirmed_restaurant);
                                                                    strM = order5.e() ? "" : order5.f() ? w.m(order5.mDeliveryBoy.mName, " ", gVar.Y3().getString(i.on_his_way)) : gVar.Y3().getString(i.delivery_execute_will_assign);
                                                                    observableInt5.f(34);
                                                                    gVar.C0 = TrackingStatus.TRACKABLE;
                                                                }
                                                                break;
                                                            case -738920677:
                                                                if (!lowerCase5.equals("pickedup")) {
                                                                    strO = gVar.Y3().getString(i.order_confirmed);
                                                                    String str25 = order5.defaultDeliveryText;
                                                                    str25.getClass();
                                                                    if (order5.e()) {
                                                                    }
                                                                    observableInt5.f(34);
                                                                    gVar.C0 = TrackingStatus.TRACKABLE;
                                                                } else {
                                                                    strO = gVar.Y3().getString(i.order_pickedup);
                                                                    if (order5.f() && !order5.e()) {
                                                                        strO = w.m(order5.mDeliveryBoy.mName, " ", gVar.Y3().getString(i.has_pickedup));
                                                                    }
                                                                    observableInt5.f(12);
                                                                    gVar.C0 = TrackingStatus.TRACKABLE;
                                                                }
                                                                break;
                                                            case -734206867:
                                                                if (!lowerCase5.equals("arrived")) {
                                                                    strO = gVar.Y3().getString(i.order_confirmed);
                                                                    String str26 = order5.defaultDeliveryText;
                                                                    str26.getClass();
                                                                    if (order5.e()) {
                                                                    }
                                                                    observableInt5.f(34);
                                                                    gVar.C0 = TrackingStatus.TRACKABLE;
                                                                }
                                                                break;
                                                            case -242327420:
                                                                if (!lowerCase5.equals(Order.ORDER_STATUS_DELIVERED)) {
                                                                    strO = gVar.Y3().getString(i.order_confirmed);
                                                                    String str27 = order5.defaultDeliveryText;
                                                                    str27.getClass();
                                                                    if (order5.e()) {
                                                                    }
                                                                    observableInt5.f(34);
                                                                    gVar.C0 = TrackingStatus.TRACKABLE;
                                                                } else {
                                                                    strO = w.m(gVar.Y3().getString(i.order_delivered_on), " ", in.swiggy.android.apputils.x.e(Long.valueOf(order5.mDeliveredTime)));
                                                                    strM = order5.f() ? w.n(" ", gVar.Y3().getString(i.by), " ", order5.mDeliveryBoy.mName) : "";
                                                                    if (order5.e()) {
                                                                        strO = w.m(gVar.Y3().getString(i.self_pickup_order_picked_up_on), " ", in.swiggy.android.apputils.x.e(Long.valueOf(order5.mDeliveredTime)));
                                                                    }
                                                                    observableInt5.f(7);
                                                                    observableInt4.f(gVar.Y3().a(in.swiggy.android.orderdetails.c.check_green));
                                                                    gVar.C0 = TrackingStatus.NON_TRACKABLE;
                                                                }
                                                                break;
                                                            default:
                                                                strO = gVar.Y3().getString(i.order_confirmed);
                                                                String str28 = order5.defaultDeliveryText;
                                                                str28.getClass();
                                                                if (order5.e()) {
                                                                }
                                                                observableInt5.f(34);
                                                                gVar.C0 = TrackingStatus.TRACKABLE;
                                                                break;
                                                        }
                                                    } else {
                                                        strO = "";
                                                        str15 = strO;
                                                    }
                                                    if (!com.bumptech.glide.d.a0(str15)) {
                                                        length = str15.length() - 1;
                                                        i18 = i15;
                                                        i19 = i18;
                                                        while (i18 <= length) {
                                                            if (i19 == 0) {
                                                                i20 = i18;
                                                            } else {
                                                                i20 = length;
                                                            }
                                                            if (Intrinsics.f(str15.charAt(i20), 32) <= 0) {
                                                                i21 = 1;
                                                            } else {
                                                                i21 = i15;
                                                            }
                                                            if (i19 == 0) {
                                                                if (i21 == 0) {
                                                                    i19 = 1;
                                                                } else {
                                                                    i18++;
                                                                }
                                                            } else if (i21 == 0) {
                                                                strO = w.m(strO, "<br>", str15.subSequence(i18, length + 1).toString());
                                                            } else {
                                                                length--;
                                                            }
                                                        }
                                                        strO = w.m(strO, "<br>", str15.subSequence(i18, length + 1).toString());
                                                    }
                                                    gVar.u4();
                                                    spannedFromHtml = Html.fromHtml(strO);
                                                    spannedFromHtml.getClass();
                                                }
                                                str15 = strM;
                                                if (!com.bumptech.glide.d.a0(str15)) {
                                                    length = str15.length() - 1;
                                                    i18 = i15;
                                                    i19 = i18;
                                                    while (i18 <= length) {
                                                        if (i19 == 0) {
                                                            i20 = i18;
                                                        } else {
                                                            i20 = length;
                                                        }
                                                        if (Intrinsics.f(str15.charAt(i20), 32) <= 0) {
                                                            i21 = 1;
                                                        } else {
                                                            i21 = i15;
                                                        }
                                                        if (i19 == 0) {
                                                            if (i21 == 0) {
                                                                i19 = 1;
                                                            } else {
                                                                i18++;
                                                            }
                                                        } else if (i21 == 0) {
                                                            strO = w.m(strO, "<br>", str15.subSequence(i18, length + 1).toString());
                                                        } else {
                                                            length--;
                                                        }
                                                    }
                                                    strO = w.m(strO, "<br>", str15.subSequence(i18, length + 1).toString());
                                                }
                                                gVar.u4();
                                                spannedFromHtml = Html.fromHtml(strO);
                                                spannedFromHtml.getClass();
                                            }
                                            str15 = strM;
                                            i15 = 0;
                                            if (!com.bumptech.glide.d.a0(str15)) {
                                                length = str15.length() - 1;
                                                i18 = i15;
                                                i19 = i18;
                                                while (i18 <= length) {
                                                    if (i19 == 0) {
                                                        i20 = i18;
                                                    } else {
                                                        i20 = length;
                                                    }
                                                    if (Intrinsics.f(str15.charAt(i20), 32) <= 0) {
                                                        i21 = 1;
                                                    } else {
                                                        i21 = i15;
                                                    }
                                                    if (i19 == 0) {
                                                        if (i21 == 0) {
                                                            i19 = 1;
                                                        } else {
                                                            i18++;
                                                        }
                                                    } else if (i21 == 0) {
                                                        strO = w.m(strO, "<br>", str15.subSequence(i18, length + 1).toString());
                                                    } else {
                                                        length--;
                                                    }
                                                }
                                                strO = w.m(strO, "<br>", str15.subSequence(i18, length + 1).toString());
                                            }
                                            gVar.u4();
                                            spannedFromHtml = Html.fromHtml(strO);
                                            spannedFromHtml.getClass();
                                        } else {
                                            i15 = 0;
                                            spannedFromHtml = Html.fromHtml("");
                                            spannedFromHtml.getClass();
                                        }
                                    }
                                }
                                if ((j12 & 2099216) == 0) {
                                    str7 = null;
                                } else {
                                    if (gVar != null) {
                                        observableField3 = gVar.A1;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(11, observableField3);
                                    if (observableField3 != null) {
                                        str7 = (String) observableField3.e();
                                    } else {
                                        str7 = null;
                                    }
                                }
                                if ((j12 & 2167056) != 0) {
                                    if (gVar != null) {
                                        observableField2 = gVar.U;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(12, observableField2);
                                    if (observableField2 != null) {
                                        order = (Order) observableField2.e();
                                    } else {
                                        order = null;
                                    }
                                    if ((j12 & j6) != 0) {
                                        if (order != null) {
                                            str11 = order.mRestaurantName;
                                            str12 = order.mRestaurantAddress;
                                            sb = new StringBuilder();
                                            str13 = order.restaurantLocality;
                                            if (str13 != null && !str13.isEmpty()) {
                                                sb.append(order.restaurantLocality + "-");
                                            }
                                            str14 = order.mRestaurantAddress;
                                            if (str14 != null && !str14.isEmpty()) {
                                                sb.append(order.mRestaurantAddress);
                                            }
                                            string3 = sb.toString();
                                        } else {
                                            str11 = null;
                                            str12 = null;
                                            string3 = null;
                                        }
                                        string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                                    } else {
                                        str11 = null;
                                        string2 = null;
                                        string3 = null;
                                    }
                                    if ((j12 & 2166800) != 0) {
                                        if (order != null) {
                                            address = order.mDeliveryAddress;
                                        } else {
                                            address = null;
                                        }
                                        if (address != null) {
                                            strJ = address.J();
                                        } else {
                                            strJ = null;
                                        }
                                        str8 = strD0;
                                        string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                                    } else {
                                        str8 = strD0;
                                        strJ = null;
                                        string = null;
                                    }
                                    j16 = j12 & 2101520;
                                    if (j16 != 0) {
                                        if (order != null) {
                                            r7 = order.mOnTime;
                                        } else {
                                            r7 = i15;
                                        }
                                        if (j16 != 0) {
                                            if (r7 != 0) {
                                                j17 = j12 | j5;
                                            } else {
                                                j17 = j12 | 4294967296L;
                                            }
                                            strJ = strJ;
                                            str9 = string2;
                                            String str29 = string3;
                                            str = str11;
                                            j13 = j17;
                                            string = string;
                                            str5 = str29;
                                            r5 = r7;
                                        } else {
                                            r6 = r7;
                                        }
                                        j14 = j13 & 2105360;
                                        if (j14 != 0) {
                                            if (gVar != null) {
                                                observableField = gVar.X1;
                                            } else {
                                                observableField = null;
                                            }
                                            R(13, observableField);
                                            if (observableField != null) {
                                                str10 = (String) observableField.e();
                                            } else {
                                                str10 = null;
                                            }
                                            zIsEmpty = TextUtils.isEmpty(str10);
                                            if (j14 != 0) {
                                                if (zIsEmpty) {
                                                    j15 = 88080384;
                                                } else {
                                                    j15 = 176160768;
                                                }
                                                j13 |= j15;
                                            }
                                            constraintLayout = this.M;
                                            if (zIsEmpty) {
                                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                            } else {
                                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                            }
                                            f2 = dimension2;
                                            if (zIsEmpty) {
                                                i16 = 8;
                                            } else {
                                                i16 = 0;
                                            }
                                            Resources resources = this.E.getResources();
                                            if (zIsEmpty) {
                                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                            } else {
                                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                            }
                                            dimension = resources.getDimension(i17);
                                        } else {
                                            spannedFromHtml = spannedFromHtml;
                                            dimension = 0.0f;
                                            str10 = null;
                                            i16 = 0;
                                        }
                                        if ((j13 & j3) != 0) {
                                            if (gVar != null) {
                                                observableBoolean3 = gVar.C1;
                                            } else {
                                                observableBoolean3 = null;
                                            }
                                            i2 = i16;
                                            R(14, observableBoolean3);
                                            z18 = observableBoolean3 != null ? observableBoolean3.b : false;
                                            if ((j13 & 2129936) != 0) {
                                                if (gVar != null) {
                                                    observableInt = gVar.O;
                                                } else {
                                                    observableInt = null;
                                                }
                                                z5 = z18;
                                                R(15, observableInt);
                                                i5 = observableInt != null ? observableInt.b : 0;
                                                String str30 = str9;
                                                str3 = str7;
                                                z = z16;
                                                aVar = aVar4;
                                                i6 = i22;
                                                j7 = j13;
                                                str2 = str10;
                                                str4 = str8;
                                                z2 = z17;
                                                str6 = str30;
                                                r16 = r5;
                                            } else {
                                                z5 = z18;
                                            }
                                            String str31 = str9;
                                            str3 = str7;
                                            z = z16;
                                            aVar = aVar4;
                                            i6 = i22;
                                            j7 = j13;
                                            str2 = str10;
                                            str4 = str8;
                                            z2 = z17;
                                            str6 = str31;
                                            r16 = r5;
                                        } else {
                                            i2 = i16;
                                        }
                                        if ((j13 & 2129936) != 0) {
                                            if (gVar != null) {
                                                observableInt = gVar.O;
                                            } else {
                                                observableInt = null;
                                            }
                                            z5 = z18;
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                            }
                                            String str32 = str9;
                                            str3 = str7;
                                            z = z16;
                                            aVar = aVar4;
                                            i6 = i22;
                                            j7 = j13;
                                            str2 = str10;
                                            str4 = str8;
                                            z2 = z17;
                                            str6 = str32;
                                            r16 = r5;
                                        } else {
                                            z5 = z18;
                                        }
                                        String str33 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i22;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str33;
                                        r16 = r5;
                                    } else {
                                        r6 = i15;
                                    }
                                    str9 = string2;
                                    str5 = string3;
                                    str = str11;
                                    r4 = r6;
                                } else {
                                    str8 = strD0;
                                    r4 = i15;
                                    str = null;
                                    str9 = null;
                                    str5 = null;
                                    strJ = null;
                                    string = null;
                                }
                                j13 = j12;
                                r5 = r4;
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources2 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources2.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str34 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i22;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str34;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str35 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i22;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str35;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str36 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i22;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str36;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str37 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i22;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str37;
                                r16 = r5;
                            } else {
                                j11 = j2;
                                i13 = 0;
                            }
                            int i26 = i13;
                            if ((j11 & 2359312) != 0) {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            } else {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            }
                            if ((j12 & 2099216) == 0) {
                                str7 = null;
                            } else {
                                if (gVar != null) {
                                    observableField3 = gVar.A1;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str7 = (String) observableField3.e();
                                } else {
                                    str7 = null;
                                }
                            }
                            if ((j12 & 2167056) != 0) {
                                if (gVar != null) {
                                    observableField2 = gVar.U;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    order = (Order) observableField2.e();
                                } else {
                                    order = null;
                                }
                                if ((j12 & j6) != 0) {
                                    if (order != null) {
                                        str11 = order.mRestaurantName;
                                        str12 = order.mRestaurantAddress;
                                        sb = new StringBuilder();
                                        str13 = order.restaurantLocality;
                                        if (str13 != null) {
                                            sb.append(order.restaurantLocality + "-");
                                        }
                                        str14 = order.mRestaurantAddress;
                                        if (str14 != null) {
                                            sb.append(order.mRestaurantAddress);
                                        }
                                        string3 = sb.toString();
                                    } else {
                                        str11 = null;
                                        str12 = null;
                                        string3 = null;
                                    }
                                    string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                                } else {
                                    str11 = null;
                                    string2 = null;
                                    string3 = null;
                                }
                                if ((j12 & 2166800) != 0) {
                                    if (order != null) {
                                        address = order.mDeliveryAddress;
                                    } else {
                                        address = null;
                                    }
                                    if (address != null) {
                                        strJ = address.J();
                                    } else {
                                        strJ = null;
                                    }
                                    str8 = strD0;
                                    string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                                } else {
                                    str8 = strD0;
                                    strJ = null;
                                    string = null;
                                }
                                j16 = j12 & 2101520;
                                if (j16 != 0) {
                                    if (order != null) {
                                        r7 = order.mOnTime;
                                    } else {
                                        r7 = i15;
                                    }
                                    if (j16 != 0) {
                                        if (r7 != 0) {
                                            j17 = j12 | j5;
                                        } else {
                                            j17 = j12 | 4294967296L;
                                        }
                                        strJ = strJ;
                                        str9 = string2;
                                        String str210 = string3;
                                        str = str11;
                                        j13 = j17;
                                        string = string;
                                        str5 = str210;
                                        r5 = r7;
                                    } else {
                                        r6 = r7;
                                    }
                                    j14 = j13 & 2105360;
                                    if (j14 != 0) {
                                        if (gVar != null) {
                                            observableField = gVar.X1;
                                        } else {
                                            observableField = null;
                                        }
                                        R(13, observableField);
                                        if (observableField != null) {
                                            str10 = (String) observableField.e();
                                        } else {
                                            str10 = null;
                                        }
                                        zIsEmpty = TextUtils.isEmpty(str10);
                                        if (j14 != 0) {
                                            if (zIsEmpty) {
                                                j15 = 176160768;
                                            } else {
                                                j15 = 88080384;
                                            }
                                            j13 |= j15;
                                        }
                                        constraintLayout = this.M;
                                        if (zIsEmpty) {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                        } else {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                        }
                                        f2 = dimension2;
                                        if (zIsEmpty) {
                                            i16 = 0;
                                        } else {
                                            i16 = 8;
                                        }
                                        Resources resources3 = this.E.getResources();
                                        if (zIsEmpty) {
                                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                        } else {
                                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                        }
                                        dimension = resources3.getDimension(i17);
                                    } else {
                                        spannedFromHtml = spannedFromHtml;
                                        dimension = 0.0f;
                                        str10 = null;
                                        i16 = 0;
                                    }
                                    if ((j13 & j3) != 0) {
                                        if (gVar != null) {
                                            observableBoolean3 = gVar.C1;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        i2 = i16;
                                        R(14, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & 2129936) != 0) {
                                            if (gVar != null) {
                                                observableInt = gVar.O;
                                            } else {
                                                observableInt = null;
                                            }
                                            z5 = z18;
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                            }
                                            String str38 = str9;
                                            str3 = str7;
                                            z = z16;
                                            aVar = aVar4;
                                            i6 = i26;
                                            j7 = j13;
                                            str2 = str10;
                                            str4 = str8;
                                            z2 = z17;
                                            str6 = str38;
                                            r16 = r5;
                                        } else {
                                            z5 = z18;
                                        }
                                        String str39 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i26;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str39;
                                        r16 = r5;
                                    } else {
                                        i2 = i16;
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str310 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i26;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str310;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str311 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i26;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311;
                                    r16 = r5;
                                } else {
                                    r6 = i15;
                                }
                                str9 = string2;
                                str5 = string3;
                                str = str11;
                                r4 = r6;
                            } else {
                                str8 = strD0;
                                r4 = i15;
                                str = null;
                                str9 = null;
                                str5 = null;
                                strJ = null;
                                string = null;
                            }
                            j13 = j12;
                            r5 = r4;
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources4 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources4.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str312 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i26;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str312;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str313 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i26;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str313;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str314 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i26;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str314;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str315 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i26;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str315;
                            r16 = r5;
                        } else {
                            aVar4 = aVar3;
                            bVar = bVar2;
                        }
                        if ((j2 & 2228240) != 0) {
                            i4 = i12;
                            z16 = z14;
                            z6 = z15;
                            fVar = fVar2;
                            iconA = null;
                        } else {
                            i4 = i12;
                            z16 = z14;
                            z6 = z15;
                            fVar = fVar2;
                            iconA = null;
                        }
                        j10 = j2 & 2098192;
                        if (j10 != 0) {
                            if (gVar != null) {
                                observableBoolean4 = gVar.Y;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z19 = observableBoolean4.b;
                            } else {
                                z19 = false;
                            }
                            if (j10 != 0) {
                                if (z19) {
                                    j18 = 34896609280L;
                                } else {
                                    j18 = 17448304640L;
                                }
                                j11 = j2 | j18;
                            } else {
                                j11 = j2;
                            }
                            if (z19) {
                                i13 = 0;
                            } else {
                                i13 = 8;
                            }
                            if (z19) {
                            }
                            int i27 = i13;
                            if ((j11 & 2359312) != 0) {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            } else {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            }
                            if ((j12 & 2099216) == 0) {
                                str7 = null;
                            } else {
                                if (gVar != null) {
                                    observableField3 = gVar.A1;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str7 = (String) observableField3.e();
                                } else {
                                    str7 = null;
                                }
                            }
                            if ((j12 & 2167056) != 0) {
                                if (gVar != null) {
                                    observableField2 = gVar.U;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    order = (Order) observableField2.e();
                                } else {
                                    order = null;
                                }
                                if ((j12 & j6) != 0) {
                                    if (order != null) {
                                        str11 = order.mRestaurantName;
                                        str12 = order.mRestaurantAddress;
                                        sb = new StringBuilder();
                                        str13 = order.restaurantLocality;
                                        if (str13 != null) {
                                            sb.append(order.restaurantLocality + "-");
                                        }
                                        str14 = order.mRestaurantAddress;
                                        if (str14 != null) {
                                            sb.append(order.mRestaurantAddress);
                                        }
                                        string3 = sb.toString();
                                    } else {
                                        str11 = null;
                                        str12 = null;
                                        string3 = null;
                                    }
                                    string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                                } else {
                                    str11 = null;
                                    string2 = null;
                                    string3 = null;
                                }
                                if ((j12 & 2166800) != 0) {
                                    if (order != null) {
                                        address = order.mDeliveryAddress;
                                    } else {
                                        address = null;
                                    }
                                    if (address != null) {
                                        strJ = address.J();
                                    } else {
                                        strJ = null;
                                    }
                                    str8 = strD0;
                                    string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                                } else {
                                    str8 = strD0;
                                    strJ = null;
                                    string = null;
                                }
                                j16 = j12 & 2101520;
                                if (j16 != 0) {
                                    if (order != null) {
                                        r7 = order.mOnTime;
                                    } else {
                                        r7 = i15;
                                    }
                                    if (j16 != 0) {
                                        if (r7 != 0) {
                                            j17 = j12 | j5;
                                        } else {
                                            j17 = j12 | 4294967296L;
                                        }
                                        strJ = strJ;
                                        str9 = string2;
                                        String str211 = string3;
                                        str = str11;
                                        j13 = j17;
                                        string = string;
                                        str5 = str211;
                                        r5 = r7;
                                    } else {
                                        r6 = r7;
                                    }
                                    j14 = j13 & 2105360;
                                    if (j14 != 0) {
                                        if (gVar != null) {
                                            observableField = gVar.X1;
                                        } else {
                                            observableField = null;
                                        }
                                        R(13, observableField);
                                        if (observableField != null) {
                                            str10 = (String) observableField.e();
                                        } else {
                                            str10 = null;
                                        }
                                        zIsEmpty = TextUtils.isEmpty(str10);
                                        if (j14 != 0) {
                                            if (zIsEmpty) {
                                                j15 = 176160768;
                                            } else {
                                                j15 = 88080384;
                                            }
                                            j13 |= j15;
                                        }
                                        constraintLayout = this.M;
                                        if (zIsEmpty) {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                        } else {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                        }
                                        f2 = dimension2;
                                        if (zIsEmpty) {
                                            i16 = 0;
                                        } else {
                                            i16 = 8;
                                        }
                                        Resources resources5 = this.E.getResources();
                                        if (zIsEmpty) {
                                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                        } else {
                                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                        }
                                        dimension = resources5.getDimension(i17);
                                    } else {
                                        spannedFromHtml = spannedFromHtml;
                                        dimension = 0.0f;
                                        str10 = null;
                                        i16 = 0;
                                    }
                                    if ((j13 & j3) != 0) {
                                        if (gVar != null) {
                                            observableBoolean3 = gVar.C1;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        i2 = i16;
                                        R(14, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & 2129936) != 0) {
                                            if (gVar != null) {
                                                observableInt = gVar.O;
                                            } else {
                                                observableInt = null;
                                            }
                                            z5 = z18;
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                            }
                                            String str316 = str9;
                                            str3 = str7;
                                            z = z16;
                                            aVar = aVar4;
                                            i6 = i27;
                                            j7 = j13;
                                            str2 = str10;
                                            str4 = str8;
                                            z2 = z17;
                                            str6 = str316;
                                            r16 = r5;
                                        } else {
                                            z5 = z18;
                                        }
                                        String str317 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i27;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str317;
                                        r16 = r5;
                                    } else {
                                        i2 = i16;
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str318 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i27;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str318;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str319 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i27;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str319;
                                    r16 = r5;
                                } else {
                                    r6 = i15;
                                }
                                str9 = string2;
                                str5 = string3;
                                str = str11;
                                r4 = r6;
                            } else {
                                str8 = strD0;
                                r4 = i15;
                                str = null;
                                str9 = null;
                                str5 = null;
                                strJ = null;
                                string = null;
                            }
                            j13 = j12;
                            r5 = r4;
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources6 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources6.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3110 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i27;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3110;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i27;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3112 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i27;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3112;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3113 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i27;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3113;
                            r16 = r5;
                        } else {
                            j11 = j2;
                            i13 = 0;
                        }
                        int i28 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str212 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str212;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources7 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources7.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str3114 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i28;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str3114;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str3115 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i28;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3115;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3116 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i28;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3116;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3117 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i28;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3117;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources8 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources8.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3118 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i28;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3118;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3119 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i28;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3119;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31110 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i28;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31110;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i28;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111;
                        r16 = r5;
                    } else {
                        observableBoolean2 = null;
                    }
                    if ((j2 & 3145744) != 0) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if ((j2 & 2097168) != 0) {
                        aVar3 = null;
                        bVar2 = null;
                        aVar2 = null;
                    } else {
                        aVar3 = null;
                        bVar2 = null;
                        aVar2 = null;
                    }
                    if ((j2 & 2097680) != 0) {
                        aVar4 = aVar3;
                        if (gVar != null) {
                            observableInt2 = gVar.W;
                        } else {
                            observableInt2 = null;
                        }
                        bVar = bVar2;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j2 & 2228240) != 0) {
                            i4 = i12;
                            z16 = z14;
                            z6 = z15;
                            fVar = fVar2;
                            iconA = null;
                        } else {
                            i4 = i12;
                            z16 = z14;
                            z6 = z15;
                            fVar = fVar2;
                            iconA = null;
                        }
                        j10 = j2 & 2098192;
                        if (j10 != 0) {
                            if (gVar != null) {
                                observableBoolean4 = gVar.Y;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z19 = observableBoolean4.b;
                            } else {
                                z19 = false;
                            }
                            if (j10 != 0) {
                                if (z19) {
                                    j18 = 34896609280L;
                                } else {
                                    j18 = 17448304640L;
                                }
                                j11 = j2 | j18;
                            } else {
                                j11 = j2;
                            }
                            if (z19) {
                                i13 = 0;
                            } else {
                                i13 = 8;
                            }
                            if (z19) {
                            }
                            int i29 = i13;
                            if ((j11 & 2359312) != 0) {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            } else {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            }
                            if ((j12 & 2099216) == 0) {
                                str7 = null;
                            } else {
                                if (gVar != null) {
                                    observableField3 = gVar.A1;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str7 = (String) observableField3.e();
                                } else {
                                    str7 = null;
                                }
                            }
                            if ((j12 & 2167056) != 0) {
                                if (gVar != null) {
                                    observableField2 = gVar.U;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    order = (Order) observableField2.e();
                                } else {
                                    order = null;
                                }
                                if ((j12 & j6) != 0) {
                                    if (order != null) {
                                        str11 = order.mRestaurantName;
                                        str12 = order.mRestaurantAddress;
                                        sb = new StringBuilder();
                                        str13 = order.restaurantLocality;
                                        if (str13 != null) {
                                            sb.append(order.restaurantLocality + "-");
                                        }
                                        str14 = order.mRestaurantAddress;
                                        if (str14 != null) {
                                            sb.append(order.mRestaurantAddress);
                                        }
                                        string3 = sb.toString();
                                    } else {
                                        str11 = null;
                                        str12 = null;
                                        string3 = null;
                                    }
                                    string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                                } else {
                                    str11 = null;
                                    string2 = null;
                                    string3 = null;
                                }
                                if ((j12 & 2166800) != 0) {
                                    if (order != null) {
                                        address = order.mDeliveryAddress;
                                    } else {
                                        address = null;
                                    }
                                    if (address != null) {
                                        strJ = address.J();
                                    } else {
                                        strJ = null;
                                    }
                                    str8 = strD0;
                                    string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                                } else {
                                    str8 = strD0;
                                    strJ = null;
                                    string = null;
                                }
                                j16 = j12 & 2101520;
                                if (j16 != 0) {
                                    if (order != null) {
                                        r7 = order.mOnTime;
                                    } else {
                                        r7 = i15;
                                    }
                                    if (j16 != 0) {
                                        if (r7 != 0) {
                                            j17 = j12 | j5;
                                        } else {
                                            j17 = j12 | 4294967296L;
                                        }
                                        strJ = strJ;
                                        str9 = string2;
                                        String str213 = string3;
                                        str = str11;
                                        j13 = j17;
                                        string = string;
                                        str5 = str213;
                                        r5 = r7;
                                    } else {
                                        r6 = r7;
                                    }
                                    j14 = j13 & 2105360;
                                    if (j14 != 0) {
                                        if (gVar != null) {
                                            observableField = gVar.X1;
                                        } else {
                                            observableField = null;
                                        }
                                        R(13, observableField);
                                        if (observableField != null) {
                                            str10 = (String) observableField.e();
                                        } else {
                                            str10 = null;
                                        }
                                        zIsEmpty = TextUtils.isEmpty(str10);
                                        if (j14 != 0) {
                                            if (zIsEmpty) {
                                                j15 = 176160768;
                                            } else {
                                                j15 = 88080384;
                                            }
                                            j13 |= j15;
                                        }
                                        constraintLayout = this.M;
                                        if (zIsEmpty) {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                        } else {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                        }
                                        f2 = dimension2;
                                        if (zIsEmpty) {
                                            i16 = 0;
                                        } else {
                                            i16 = 8;
                                        }
                                        Resources resources9 = this.E.getResources();
                                        if (zIsEmpty) {
                                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                        } else {
                                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                        }
                                        dimension = resources9.getDimension(i17);
                                    } else {
                                        spannedFromHtml = spannedFromHtml;
                                        dimension = 0.0f;
                                        str10 = null;
                                        i16 = 0;
                                    }
                                    if ((j13 & j3) != 0) {
                                        if (gVar != null) {
                                            observableBoolean3 = gVar.C1;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        i2 = i16;
                                        R(14, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & 2129936) != 0) {
                                            if (gVar != null) {
                                                observableInt = gVar.O;
                                            } else {
                                                observableInt = null;
                                            }
                                            z5 = z18;
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                            }
                                            String str31112 = str9;
                                            str3 = str7;
                                            z = z16;
                                            aVar = aVar4;
                                            i6 = i29;
                                            j7 = j13;
                                            str2 = str10;
                                            str4 = str8;
                                            z2 = z17;
                                            str6 = str31112;
                                            r16 = r5;
                                        } else {
                                            z5 = z18;
                                        }
                                        String str31113 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i29;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str31113;
                                        r16 = r5;
                                    } else {
                                        i2 = i16;
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str31114 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i29;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str31114;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str31115 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i29;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str31115;
                                    r16 = r5;
                                } else {
                                    r6 = i15;
                                }
                                str9 = string2;
                                str5 = string3;
                                str = str11;
                                r4 = r6;
                            } else {
                                str8 = strD0;
                                r4 = i15;
                                str = null;
                                str9 = null;
                                str5 = null;
                                strJ = null;
                                string = null;
                            }
                            j13 = j12;
                            r5 = r4;
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources10 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources10.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str31116 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i29;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str31116;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str31117 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i29;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31117;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str31118 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i29;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31118;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str31119 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i29;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31119;
                            r16 = r5;
                        } else {
                            j11 = j2;
                            i13 = 0;
                        }
                        int i210 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str214 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str214;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources11 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources11.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str311110 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i210;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str311110;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str311111 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i210;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str311112 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i210;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311112;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str311113 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i210;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311113;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources12 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources12.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str311114 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i210;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311114;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str311115 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i210;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311115;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str311116 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i210;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311116;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str311117 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i210;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str311117;
                        r16 = r5;
                    } else {
                        aVar4 = aVar3;
                        bVar = bVar2;
                    }
                    if ((j2 & 2228240) != 0) {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    } else {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    }
                    j10 = j2 & 2098192;
                    if (j10 != 0) {
                        if (gVar != null) {
                            observableBoolean4 = gVar.Y;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(10, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z19 = observableBoolean4.b;
                        } else {
                            z19 = false;
                        }
                        if (j10 != 0) {
                            if (z19) {
                                j18 = 34896609280L;
                            } else {
                                j18 = 17448304640L;
                            }
                            j11 = j2 | j18;
                        } else {
                            j11 = j2;
                        }
                        if (z19) {
                            i13 = 0;
                        } else {
                            i13 = 8;
                        }
                        if (z19) {
                        }
                        int i211 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str215 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str215;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources13 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources13.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str311118 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i211;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str311118;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str311119 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i211;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311119;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3111110 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i211;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111110;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111111 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i211;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources14 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources14.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111112 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i211;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111112;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111113 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i211;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111113;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str3111114 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i211;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111114;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str3111115 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i211;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111115;
                        r16 = r5;
                    } else {
                        j11 = j2;
                        i13 = 0;
                    }
                    int i212 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str216 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str216;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources15 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources15.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3111116 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i212;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111116;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111117 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i212;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111117;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111118 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i212;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111118;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111119 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i212;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111119;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources16 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources16.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111110 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i212;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111110;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i212;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str31111112 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i212;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111112;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str31111113 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i212;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111113;
                    r16 = r5;
                } else {
                    j5 = 8589934592L;
                }
                if ((j2 & 2621456) != 0) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if ((j2 & 2166800) != 0) {
                    j6 = 2101264;
                    strD0 = null;
                } else {
                    j6 = 2101264;
                    strD0 = null;
                }
                if ((j2 & 2097200) == 0) {
                    i10 = 0;
                } else {
                    if (gVar != null) {
                        observableInt3 = gVar.X;
                    } else {
                        observableInt3 = null;
                    }
                    R(5, observableInt3);
                    if (observableInt3 != null) {
                        i10 = observableInt3.b;
                    } else {
                        i10 = 0;
                    }
                }
                j9 = j2 & 2097232;
                if (j9 != 0) {
                    if (gVar != null) {
                        observableBoolean5 = gVar.U1;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(6, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z20 = observableBoolean5.b;
                    } else {
                        z20 = false;
                    }
                    if (j9 != 0) {
                        if (z20) {
                            j19 = 2147483648L;
                        } else {
                            j19 = FileUtils.ONE_GB;
                        }
                        j2 |= j19;
                    }
                    if (z20) {
                        i11 = 4;
                    } else {
                        i11 = 0;
                    }
                    z14 = !z20;
                } else {
                    z14 = false;
                    i11 = 0;
                }
                if ((j2 & 2097296) != 0) {
                    if (gVar != null) {
                        observableArrayList2 = gVar.Q;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(7, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j2 & 2097424) != 0) {
                    if (gVar != null) {
                        observableBoolean2 = gVar.W1;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(8, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & 3145744) != 0) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if ((j2 & 2097168) != 0) {
                        aVar3 = null;
                        bVar2 = null;
                        aVar2 = null;
                    } else {
                        aVar3 = null;
                        bVar2 = null;
                        aVar2 = null;
                    }
                    if ((j2 & 2097680) != 0) {
                        aVar4 = aVar3;
                        if (gVar != null) {
                            observableInt2 = gVar.W;
                        } else {
                            observableInt2 = null;
                        }
                        bVar = bVar2;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j2 & 2228240) != 0) {
                            i4 = i12;
                            z16 = z14;
                            z6 = z15;
                            fVar = fVar2;
                            iconA = null;
                        } else {
                            i4 = i12;
                            z16 = z14;
                            z6 = z15;
                            fVar = fVar2;
                            iconA = null;
                        }
                        j10 = j2 & 2098192;
                        if (j10 != 0) {
                            if (gVar != null) {
                                observableBoolean4 = gVar.Y;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z19 = observableBoolean4.b;
                            } else {
                                z19 = false;
                            }
                            if (j10 != 0) {
                                if (z19) {
                                    j18 = 34896609280L;
                                } else {
                                    j18 = 17448304640L;
                                }
                                j11 = j2 | j18;
                            } else {
                                j11 = j2;
                            }
                            if (z19) {
                                i13 = 0;
                            } else {
                                i13 = 8;
                            }
                            if (z19) {
                            }
                            int i213 = i13;
                            if ((j11 & 2359312) != 0) {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            } else {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            }
                            if ((j12 & 2099216) == 0) {
                                str7 = null;
                            } else {
                                if (gVar != null) {
                                    observableField3 = gVar.A1;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str7 = (String) observableField3.e();
                                } else {
                                    str7 = null;
                                }
                            }
                            if ((j12 & 2167056) != 0) {
                                if (gVar != null) {
                                    observableField2 = gVar.U;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    order = (Order) observableField2.e();
                                } else {
                                    order = null;
                                }
                                if ((j12 & j6) != 0) {
                                    if (order != null) {
                                        str11 = order.mRestaurantName;
                                        str12 = order.mRestaurantAddress;
                                        sb = new StringBuilder();
                                        str13 = order.restaurantLocality;
                                        if (str13 != null) {
                                            sb.append(order.restaurantLocality + "-");
                                        }
                                        str14 = order.mRestaurantAddress;
                                        if (str14 != null) {
                                            sb.append(order.mRestaurantAddress);
                                        }
                                        string3 = sb.toString();
                                    } else {
                                        str11 = null;
                                        str12 = null;
                                        string3 = null;
                                    }
                                    string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                                } else {
                                    str11 = null;
                                    string2 = null;
                                    string3 = null;
                                }
                                if ((j12 & 2166800) != 0) {
                                    if (order != null) {
                                        address = order.mDeliveryAddress;
                                    } else {
                                        address = null;
                                    }
                                    if (address != null) {
                                        strJ = address.J();
                                    } else {
                                        strJ = null;
                                    }
                                    str8 = strD0;
                                    string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                                } else {
                                    str8 = strD0;
                                    strJ = null;
                                    string = null;
                                }
                                j16 = j12 & 2101520;
                                if (j16 != 0) {
                                    if (order != null) {
                                        r7 = order.mOnTime;
                                    } else {
                                        r7 = i15;
                                    }
                                    if (j16 != 0) {
                                        if (r7 != 0) {
                                            j17 = j12 | j5;
                                        } else {
                                            j17 = j12 | 4294967296L;
                                        }
                                        strJ = strJ;
                                        str9 = string2;
                                        String str217 = string3;
                                        str = str11;
                                        j13 = j17;
                                        string = string;
                                        str5 = str217;
                                        r5 = r7;
                                    } else {
                                        r6 = r7;
                                    }
                                    j14 = j13 & 2105360;
                                    if (j14 != 0) {
                                        if (gVar != null) {
                                            observableField = gVar.X1;
                                        } else {
                                            observableField = null;
                                        }
                                        R(13, observableField);
                                        if (observableField != null) {
                                            str10 = (String) observableField.e();
                                        } else {
                                            str10 = null;
                                        }
                                        zIsEmpty = TextUtils.isEmpty(str10);
                                        if (j14 != 0) {
                                            if (zIsEmpty) {
                                                j15 = 176160768;
                                            } else {
                                                j15 = 88080384;
                                            }
                                            j13 |= j15;
                                        }
                                        constraintLayout = this.M;
                                        if (zIsEmpty) {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                        } else {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                        }
                                        f2 = dimension2;
                                        if (zIsEmpty) {
                                            i16 = 0;
                                        } else {
                                            i16 = 8;
                                        }
                                        Resources resources17 = this.E.getResources();
                                        if (zIsEmpty) {
                                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                        } else {
                                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                        }
                                        dimension = resources17.getDimension(i17);
                                    } else {
                                        spannedFromHtml = spannedFromHtml;
                                        dimension = 0.0f;
                                        str10 = null;
                                        i16 = 0;
                                    }
                                    if ((j13 & j3) != 0) {
                                        if (gVar != null) {
                                            observableBoolean3 = gVar.C1;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        i2 = i16;
                                        R(14, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & 2129936) != 0) {
                                            if (gVar != null) {
                                                observableInt = gVar.O;
                                            } else {
                                                observableInt = null;
                                            }
                                            z5 = z18;
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                            }
                                            String str31111114 = str9;
                                            str3 = str7;
                                            z = z16;
                                            aVar = aVar4;
                                            i6 = i213;
                                            j7 = j13;
                                            str2 = str10;
                                            str4 = str8;
                                            z2 = z17;
                                            str6 = str31111114;
                                            r16 = r5;
                                        } else {
                                            z5 = z18;
                                        }
                                        String str31111115 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i213;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str31111115;
                                        r16 = r5;
                                    } else {
                                        i2 = i16;
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str31111116 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i213;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str31111116;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str31111117 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i213;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str31111117;
                                    r16 = r5;
                                } else {
                                    r6 = i15;
                                }
                                str9 = string2;
                                str5 = string3;
                                str = str11;
                                r4 = r6;
                            } else {
                                str8 = strD0;
                                r4 = i15;
                                str = null;
                                str9 = null;
                                str5 = null;
                                strJ = null;
                                string = null;
                            }
                            j13 = j12;
                            r5 = r4;
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources18 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources18.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str31111118 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i213;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str31111118;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str31111119 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i213;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111119;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str311111110 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i213;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111110;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str311111111 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i213;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111;
                            r16 = r5;
                        } else {
                            j11 = j2;
                            i13 = 0;
                        }
                        int i214 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str218 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str218;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources19 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources19.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str311111112 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i214;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str311111112;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str311111113 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i214;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111113;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str311111114 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i214;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111114;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str311111115 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i214;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111115;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources110 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources110.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str311111116 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i214;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111116;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str311111117 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i214;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111117;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str311111118 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i214;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111118;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str311111119 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i214;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str311111119;
                        r16 = r5;
                    } else {
                        aVar4 = aVar3;
                        bVar = bVar2;
                    }
                    if ((j2 & 2228240) != 0) {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    } else {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    }
                    j10 = j2 & 2098192;
                    if (j10 != 0) {
                        if (gVar != null) {
                            observableBoolean4 = gVar.Y;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(10, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z19 = observableBoolean4.b;
                        } else {
                            z19 = false;
                        }
                        if (j10 != 0) {
                            if (z19) {
                                j18 = 34896609280L;
                            } else {
                                j18 = 17448304640L;
                            }
                            j11 = j2 | j18;
                        } else {
                            j11 = j2;
                        }
                        if (z19) {
                            i13 = 0;
                        } else {
                            i13 = 8;
                        }
                        if (z19) {
                        }
                        int i215 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str219 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str219;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources111 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources111.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str3111111110 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i215;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str3111111110;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str3111111111 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i215;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111111111;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3111111112 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i215;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111111112;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111111113 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i215;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111113;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources112 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources112.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111111114 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i215;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111114;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111111115 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i215;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111115;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str3111111116 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i215;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111116;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str3111111117 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i215;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111117;
                        r16 = r5;
                    } else {
                        j11 = j2;
                        i13 = 0;
                    }
                    int i216 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str2110 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str2110;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources113 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources113.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3111111118 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i216;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111111118;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111111119 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i216;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111119;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str31111111110 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i216;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111111110;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str31111111111 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i216;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources114 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources114.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111112 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i216;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111112;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111113 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i216;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111113;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str31111111114 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i216;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111114;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str31111111115 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i216;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111111115;
                    r16 = r5;
                } else {
                    observableBoolean2 = null;
                }
                if ((j2 & 3145744) != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if ((j2 & 2097168) != 0) {
                    aVar3 = null;
                    bVar2 = null;
                    aVar2 = null;
                } else {
                    aVar3 = null;
                    bVar2 = null;
                    aVar2 = null;
                }
                if ((j2 & 2097680) != 0) {
                    aVar4 = aVar3;
                    if (gVar != null) {
                        observableInt2 = gVar.W;
                    } else {
                        observableInt2 = null;
                    }
                    bVar = bVar2;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & 2228240) != 0) {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    } else {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    }
                    j10 = j2 & 2098192;
                    if (j10 != 0) {
                        if (gVar != null) {
                            observableBoolean4 = gVar.Y;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(10, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z19 = observableBoolean4.b;
                        } else {
                            z19 = false;
                        }
                        if (j10 != 0) {
                            if (z19) {
                                j18 = 34896609280L;
                            } else {
                                j18 = 17448304640L;
                            }
                            j11 = j2 | j18;
                        } else {
                            j11 = j2;
                        }
                        if (z19) {
                            i13 = 0;
                        } else {
                            i13 = 8;
                        }
                        if (z19) {
                        }
                        int i217 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str2111 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str2111;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources115 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources115.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str31111111116 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i217;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str31111111116;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str31111111117 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i217;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str31111111117;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str31111111118 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i217;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str31111111118;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str31111111119 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i217;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111111119;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources116 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources116.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str311111111110 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i217;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111110;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str311111111111 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i217;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111111;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str311111111112 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i217;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111112;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str311111111113 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i217;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str311111111113;
                        r16 = r5;
                    } else {
                        j11 = j2;
                        i13 = 0;
                    }
                    int i218 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str2112 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str2112;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources117 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources117.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str311111111114 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i218;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111114;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str311111111115 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i218;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111115;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str311111111116 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i218;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111116;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str311111111117 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i218;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111117;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources118 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources118.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str311111111118 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i218;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111118;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str311111111119 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i218;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str311111111119;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str3111111111110 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i218;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111110;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str3111111111111 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i218;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str3111111111111;
                    r16 = r5;
                } else {
                    aVar4 = aVar3;
                    bVar = bVar2;
                }
                if ((j2 & 2228240) != 0) {
                    i4 = i12;
                    z16 = z14;
                    z6 = z15;
                    fVar = fVar2;
                    iconA = null;
                } else {
                    i4 = i12;
                    z16 = z14;
                    z6 = z15;
                    fVar = fVar2;
                    iconA = null;
                }
                j10 = j2 & 2098192;
                if (j10 != 0) {
                    if (gVar != null) {
                        observableBoolean4 = gVar.Y;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(10, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z19 = observableBoolean4.b;
                    } else {
                        z19 = false;
                    }
                    if (j10 != 0) {
                        if (z19) {
                            j18 = 34896609280L;
                        } else {
                            j18 = 17448304640L;
                        }
                        j11 = j2 | j18;
                    } else {
                        j11 = j2;
                    }
                    if (z19) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    if (z19) {
                    }
                    int i219 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str2113 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str2113;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources119 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources119.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3111111111112 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i219;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111111111112;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111111111113 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i219;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111113;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111111111114 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i219;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111114;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111111111115 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i219;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111115;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources1110 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources1110.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str3111111111116 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i219;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111116;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str3111111111117 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i219;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111117;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str3111111111118 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i219;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111118;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str3111111111119 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i219;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str3111111111119;
                    r16 = r5;
                } else {
                    j11 = j2;
                    i13 = 0;
                }
                int i2110 = i13;
                if ((j11 & 2359312) != 0) {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                } else {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                }
                if ((j12 & 2099216) == 0) {
                    str7 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.A1;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j12 & 2167056) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.U;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        order = (Order) observableField2.e();
                    } else {
                        order = null;
                    }
                    if ((j12 & j6) != 0) {
                        if (order != null) {
                            str11 = order.mRestaurantName;
                            str12 = order.mRestaurantAddress;
                            sb = new StringBuilder();
                            str13 = order.restaurantLocality;
                            if (str13 != null) {
                                sb.append(order.restaurantLocality + "-");
                            }
                            str14 = order.mRestaurantAddress;
                            if (str14 != null) {
                                sb.append(order.mRestaurantAddress);
                            }
                            string3 = sb.toString();
                        } else {
                            str11 = null;
                            str12 = null;
                            string3 = null;
                        }
                        string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                    } else {
                        str11 = null;
                        string2 = null;
                        string3 = null;
                    }
                    if ((j12 & 2166800) != 0) {
                        if (order != null) {
                            address = order.mDeliveryAddress;
                        } else {
                            address = null;
                        }
                        if (address != null) {
                            strJ = address.J();
                        } else {
                            strJ = null;
                        }
                        str8 = strD0;
                        string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                    } else {
                        str8 = strD0;
                        strJ = null;
                        string = null;
                    }
                    j16 = j12 & 2101520;
                    if (j16 != 0) {
                        if (order != null) {
                            r7 = order.mOnTime;
                        } else {
                            r7 = i15;
                        }
                        if (j16 != 0) {
                            if (r7 != 0) {
                                j17 = j12 | j5;
                            } else {
                                j17 = j12 | 4294967296L;
                            }
                            strJ = strJ;
                            str9 = string2;
                            String str2114 = string3;
                            str = str11;
                            j13 = j17;
                            string = string;
                            str5 = str2114;
                            r5 = r7;
                        } else {
                            r6 = r7;
                        }
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources1111 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources1111.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str31111111111110 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2110;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111111111110;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str31111111111111 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2110;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111111112 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2110;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111112;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111111113 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2110;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111113;
                        r16 = r5;
                    } else {
                        r6 = i15;
                    }
                    str9 = string2;
                    str5 = string3;
                    str = str11;
                    r4 = r6;
                } else {
                    str8 = strD0;
                    r4 = i15;
                    str = null;
                    str9 = null;
                    str5 = null;
                    strJ = null;
                    string = null;
                }
                j13 = j12;
                r5 = r4;
                j14 = j13 & 2105360;
                if (j14 != 0) {
                    if (gVar != null) {
                        observableField = gVar.X1;
                    } else {
                        observableField = null;
                    }
                    R(13, observableField);
                    if (observableField != null) {
                        str10 = (String) observableField.e();
                    } else {
                        str10 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str10);
                    if (j14 != 0) {
                        if (zIsEmpty) {
                            j15 = 176160768;
                        } else {
                            j15 = 88080384;
                        }
                        j13 |= j15;
                    }
                    constraintLayout = this.M;
                    if (zIsEmpty) {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                    } else {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                    }
                    f2 = dimension2;
                    if (zIsEmpty) {
                        i16 = 0;
                    } else {
                        i16 = 8;
                    }
                    Resources resources1112 = this.E.getResources();
                    if (zIsEmpty) {
                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                    } else {
                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    }
                    dimension = resources1112.getDimension(i17);
                } else {
                    spannedFromHtml = spannedFromHtml;
                    dimension = 0.0f;
                    str10 = null;
                    i16 = 0;
                }
                if ((j13 & j3) != 0) {
                    if (gVar != null) {
                        observableBoolean3 = gVar.C1;
                    } else {
                        observableBoolean3 = null;
                    }
                    i2 = i16;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str31111111111114 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2110;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111114;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str31111111111115 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i2110;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111111111115;
                    r16 = r5;
                } else {
                    i2 = i16;
                }
                if ((j13 & 2129936) != 0) {
                    if (gVar != null) {
                        observableInt = gVar.O;
                    } else {
                        observableInt = null;
                    }
                    z5 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    String str31111111111116 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i2110;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111111111116;
                    r16 = r5;
                } else {
                    z5 = z18;
                }
                String str31111111111117 = str9;
                str3 = str7;
                z = z16;
                aVar = aVar4;
                i6 = i2110;
                j7 = j13;
                str2 = str10;
                str4 = str8;
                z2 = z17;
                str6 = str31111111111117;
                r16 = r5;
            } else {
                j3 = 2113552;
            }
            j4 = 2105360;
            if ((j2 & 2097172) != 0) {
                if (gVar != null) {
                    observableBoolean7 = gVar.T1;
                } else {
                    observableBoolean7 = null;
                }
                R(2, observableBoolean7);
                if (observableBoolean7 != null) {
                    z21 = observableBoolean7.b;
                } else {
                    z21 = false;
                }
                z11 = !z21;
            } else {
                z11 = false;
            }
            if ((j2 & 2097176) != 0) {
                if (gVar != null) {
                    observableBoolean6 = gVar.w;
                } else {
                    observableBoolean6 = null;
                }
                j5 = 8589934592L;
                R(3, observableBoolean6);
                if (observableBoolean6 != null) {
                }
                if ((j2 & 2621456) != 0) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if ((j2 & 2166800) != 0) {
                    j6 = 2101264;
                    strD0 = null;
                } else {
                    j6 = 2101264;
                    strD0 = null;
                }
                if ((j2 & 2097200) == 0) {
                    i10 = 0;
                } else {
                    if (gVar != null) {
                        observableInt3 = gVar.X;
                    } else {
                        observableInt3 = null;
                    }
                    R(5, observableInt3);
                    if (observableInt3 != null) {
                        i10 = observableInt3.b;
                    } else {
                        i10 = 0;
                    }
                }
                j9 = j2 & 2097232;
                if (j9 != 0) {
                    if (gVar != null) {
                        observableBoolean5 = gVar.U1;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(6, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z20 = observableBoolean5.b;
                    } else {
                        z20 = false;
                    }
                    if (j9 != 0) {
                        if (z20) {
                            j19 = 2147483648L;
                        } else {
                            j19 = FileUtils.ONE_GB;
                        }
                        j2 |= j19;
                    }
                    if (z20) {
                        i11 = 4;
                    } else {
                        i11 = 0;
                    }
                    z14 = !z20;
                } else {
                    z14 = false;
                    i11 = 0;
                }
                if ((j2 & 2097296) != 0) {
                    if (gVar != null) {
                        observableArrayList2 = gVar.Q;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(7, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j2 & 2097424) != 0) {
                    if (gVar != null) {
                        observableBoolean2 = gVar.W1;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(8, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & 3145744) != 0) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if ((j2 & 2097168) != 0) {
                        aVar3 = null;
                        bVar2 = null;
                        aVar2 = null;
                    } else {
                        aVar3 = null;
                        bVar2 = null;
                        aVar2 = null;
                    }
                    if ((j2 & 2097680) != 0) {
                        aVar4 = aVar3;
                        if (gVar != null) {
                            observableInt2 = gVar.W;
                        } else {
                            observableInt2 = null;
                        }
                        bVar = bVar2;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j2 & 2228240) != 0) {
                            i4 = i12;
                            z16 = z14;
                            z6 = z15;
                            fVar = fVar2;
                            iconA = null;
                        } else {
                            i4 = i12;
                            z16 = z14;
                            z6 = z15;
                            fVar = fVar2;
                            iconA = null;
                        }
                        j10 = j2 & 2098192;
                        if (j10 != 0) {
                            if (gVar != null) {
                                observableBoolean4 = gVar.Y;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z19 = observableBoolean4.b;
                            } else {
                                z19 = false;
                            }
                            if (j10 != 0) {
                                if (z19) {
                                    j18 = 34896609280L;
                                } else {
                                    j18 = 17448304640L;
                                }
                                j11 = j2 | j18;
                            } else {
                                j11 = j2;
                            }
                            if (z19) {
                                i13 = 0;
                            } else {
                                i13 = 8;
                            }
                            if (z19) {
                            }
                            int i2111 = i13;
                            if ((j11 & 2359312) != 0) {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            } else {
                                icon = iconA;
                                i7 = i14;
                                j12 = j11;
                                i3 = i11;
                                observableBoolean = observableBoolean2;
                                z17 = z10;
                                z7 = z11;
                                i8 = i10;
                                z3 = z12;
                                z8 = z13;
                                observableArrayList = observableArrayList2;
                                i15 = 0;
                                spannedFromHtml = null;
                            }
                            if ((j12 & 2099216) == 0) {
                                str7 = null;
                            } else {
                                if (gVar != null) {
                                    observableField3 = gVar.A1;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str7 = (String) observableField3.e();
                                } else {
                                    str7 = null;
                                }
                            }
                            if ((j12 & 2167056) != 0) {
                                if (gVar != null) {
                                    observableField2 = gVar.U;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    order = (Order) observableField2.e();
                                } else {
                                    order = null;
                                }
                                if ((j12 & j6) != 0) {
                                    if (order != null) {
                                        str11 = order.mRestaurantName;
                                        str12 = order.mRestaurantAddress;
                                        sb = new StringBuilder();
                                        str13 = order.restaurantLocality;
                                        if (str13 != null) {
                                            sb.append(order.restaurantLocality + "-");
                                        }
                                        str14 = order.mRestaurantAddress;
                                        if (str14 != null) {
                                            sb.append(order.mRestaurantAddress);
                                        }
                                        string3 = sb.toString();
                                    } else {
                                        str11 = null;
                                        str12 = null;
                                        string3 = null;
                                    }
                                    string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                                } else {
                                    str11 = null;
                                    string2 = null;
                                    string3 = null;
                                }
                                if ((j12 & 2166800) != 0) {
                                    if (order != null) {
                                        address = order.mDeliveryAddress;
                                    } else {
                                        address = null;
                                    }
                                    if (address != null) {
                                        strJ = address.J();
                                    } else {
                                        strJ = null;
                                    }
                                    str8 = strD0;
                                    string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                                } else {
                                    str8 = strD0;
                                    strJ = null;
                                    string = null;
                                }
                                j16 = j12 & 2101520;
                                if (j16 != 0) {
                                    if (order != null) {
                                        r7 = order.mOnTime;
                                    } else {
                                        r7 = i15;
                                    }
                                    if (j16 != 0) {
                                        if (r7 != 0) {
                                            j17 = j12 | j5;
                                        } else {
                                            j17 = j12 | 4294967296L;
                                        }
                                        strJ = strJ;
                                        str9 = string2;
                                        String str2115 = string3;
                                        str = str11;
                                        j13 = j17;
                                        string = string;
                                        str5 = str2115;
                                        r5 = r7;
                                    } else {
                                        r6 = r7;
                                    }
                                    j14 = j13 & 2105360;
                                    if (j14 != 0) {
                                        if (gVar != null) {
                                            observableField = gVar.X1;
                                        } else {
                                            observableField = null;
                                        }
                                        R(13, observableField);
                                        if (observableField != null) {
                                            str10 = (String) observableField.e();
                                        } else {
                                            str10 = null;
                                        }
                                        zIsEmpty = TextUtils.isEmpty(str10);
                                        if (j14 != 0) {
                                            if (zIsEmpty) {
                                                j15 = 176160768;
                                            } else {
                                                j15 = 88080384;
                                            }
                                            j13 |= j15;
                                        }
                                        constraintLayout = this.M;
                                        if (zIsEmpty) {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                        } else {
                                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                        }
                                        f2 = dimension2;
                                        if (zIsEmpty) {
                                            i16 = 0;
                                        } else {
                                            i16 = 8;
                                        }
                                        Resources resources1113 = this.E.getResources();
                                        if (zIsEmpty) {
                                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                        } else {
                                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                        }
                                        dimension = resources1113.getDimension(i17);
                                    } else {
                                        spannedFromHtml = spannedFromHtml;
                                        dimension = 0.0f;
                                        str10 = null;
                                        i16 = 0;
                                    }
                                    if ((j13 & j3) != 0) {
                                        if (gVar != null) {
                                            observableBoolean3 = gVar.C1;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        i2 = i16;
                                        R(14, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & 2129936) != 0) {
                                            if (gVar != null) {
                                                observableInt = gVar.O;
                                            } else {
                                                observableInt = null;
                                            }
                                            z5 = z18;
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                            }
                                            String str31111111111118 = str9;
                                            str3 = str7;
                                            z = z16;
                                            aVar = aVar4;
                                            i6 = i2111;
                                            j7 = j13;
                                            str2 = str10;
                                            str4 = str8;
                                            z2 = z17;
                                            str6 = str31111111111118;
                                            r16 = r5;
                                        } else {
                                            z5 = z18;
                                        }
                                        String str31111111111119 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i2111;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str31111111111119;
                                        r16 = r5;
                                    } else {
                                        i2 = i16;
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str311111111111110 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i2111;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str311111111111110;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str311111111111111 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2111;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111111;
                                    r16 = r5;
                                } else {
                                    r6 = i15;
                                }
                                str9 = string2;
                                str5 = string3;
                                str = str11;
                                r4 = r6;
                            } else {
                                str8 = strD0;
                                r4 = i15;
                                str = null;
                                str9 = null;
                                str5 = null;
                                strJ = null;
                                string = null;
                            }
                            j13 = j12;
                            r5 = r4;
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources1114 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources1114.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str311111111111112 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2111;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111112;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str311111111111113 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2111;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111113;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str311111111111114 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2111;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111114;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str311111111111115 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2111;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111111115;
                            r16 = r5;
                        } else {
                            j11 = j2;
                            i13 = 0;
                        }
                        int i2112 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str2116 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str2116;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources1115 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources1115.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str311111111111116 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i2112;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str311111111111116;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str311111111111117 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2112;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111117;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str311111111111118 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2112;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111118;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str311111111111119 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2112;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111119;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources1116 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources1116.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111111111111110 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2112;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111110;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111111111111111 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2112;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111111;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str3111111111111112 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2112;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111112;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str3111111111111113 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2112;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111111113;
                        r16 = r5;
                    } else {
                        aVar4 = aVar3;
                        bVar = bVar2;
                    }
                    if ((j2 & 2228240) != 0) {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    } else {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    }
                    j10 = j2 & 2098192;
                    if (j10 != 0) {
                        if (gVar != null) {
                            observableBoolean4 = gVar.Y;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(10, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z19 = observableBoolean4.b;
                        } else {
                            z19 = false;
                        }
                        if (j10 != 0) {
                            if (z19) {
                                j18 = 34896609280L;
                            } else {
                                j18 = 17448304640L;
                            }
                            j11 = j2 | j18;
                        } else {
                            j11 = j2;
                        }
                        if (z19) {
                            i13 = 0;
                        } else {
                            i13 = 8;
                        }
                        if (z19) {
                        }
                        int i2113 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str2117 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str2117;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources1117 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources1117.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str3111111111111114 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i2113;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str3111111111111114;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str3111111111111115 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2113;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111111111111115;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3111111111111116 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2113;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111111111111116;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111111111111117 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2113;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111117;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources1118 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources1118.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111111111111118 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2113;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111118;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111111111111119 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2113;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111119;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111111111110 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2113;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111110;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111111111111 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2113;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111;
                        r16 = r5;
                    } else {
                        j11 = j2;
                        i13 = 0;
                    }
                    int i2114 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str2118 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str2118;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources1119 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources1119.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str31111111111111112 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2114;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str31111111111111112;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str31111111111111113 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2114;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111111111111113;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str31111111111111114 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2114;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111111111111114;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str31111111111111115 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2114;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111115;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources11110 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources11110.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111111111116 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2114;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111116;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111111111117 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2114;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111117;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str31111111111111118 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2114;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111118;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str31111111111111119 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i2114;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111111111111119;
                    r16 = r5;
                } else {
                    observableBoolean2 = null;
                }
                if ((j2 & 3145744) != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if ((j2 & 2097168) != 0) {
                    aVar3 = null;
                    bVar2 = null;
                    aVar2 = null;
                } else {
                    aVar3 = null;
                    bVar2 = null;
                    aVar2 = null;
                }
                if ((j2 & 2097680) != 0) {
                    aVar4 = aVar3;
                    if (gVar != null) {
                        observableInt2 = gVar.W;
                    } else {
                        observableInt2 = null;
                    }
                    bVar = bVar2;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & 2228240) != 0) {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    } else {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    }
                    j10 = j2 & 2098192;
                    if (j10 != 0) {
                        if (gVar != null) {
                            observableBoolean4 = gVar.Y;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(10, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z19 = observableBoolean4.b;
                        } else {
                            z19 = false;
                        }
                        if (j10 != 0) {
                            if (z19) {
                                j18 = 34896609280L;
                            } else {
                                j18 = 17448304640L;
                            }
                            j11 = j2 | j18;
                        } else {
                            j11 = j2;
                        }
                        if (z19) {
                            i13 = 0;
                        } else {
                            i13 = 8;
                        }
                        if (z19) {
                        }
                        int i2115 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str2119 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str2119;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources11111 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources11111.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str311111111111111110 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i2115;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str311111111111111110;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str311111111111111111 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2115;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111111111;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str311111111111111112 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2115;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111111112;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str311111111111111113 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2115;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111111113;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources11112 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources11112.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str311111111111111114 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2115;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111111114;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str311111111111111115 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2115;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111111111115;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str311111111111111116 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2115;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111111111116;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str311111111111111117 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2115;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str311111111111111117;
                        r16 = r5;
                    } else {
                        j11 = j2;
                        i13 = 0;
                    }
                    int i2116 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str21110 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str21110;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources11113 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources11113.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str311111111111111118 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2116;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111111118;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str311111111111111119 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2116;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111111119;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111111111111111110 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2116;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111111110;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111111111111111111 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2116;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111111111;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources11114 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources11114.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str3111111111111111112 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2116;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111111112;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str3111111111111111113 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2116;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111111111113;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str3111111111111111114 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2116;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111111111114;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str3111111111111111115 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i2116;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str3111111111111111115;
                    r16 = r5;
                } else {
                    aVar4 = aVar3;
                    bVar = bVar2;
                }
                if ((j2 & 2228240) != 0) {
                    i4 = i12;
                    z16 = z14;
                    z6 = z15;
                    fVar = fVar2;
                    iconA = null;
                } else {
                    i4 = i12;
                    z16 = z14;
                    z6 = z15;
                    fVar = fVar2;
                    iconA = null;
                }
                j10 = j2 & 2098192;
                if (j10 != 0) {
                    if (gVar != null) {
                        observableBoolean4 = gVar.Y;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(10, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z19 = observableBoolean4.b;
                    } else {
                        z19 = false;
                    }
                    if (j10 != 0) {
                        if (z19) {
                            j18 = 34896609280L;
                        } else {
                            j18 = 17448304640L;
                        }
                        j11 = j2 | j18;
                    } else {
                        j11 = j2;
                    }
                    if (z19) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    if (z19) {
                    }
                    int i2117 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str21111 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str21111;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources11115 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources11115.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3111111111111111116 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2117;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111111111111111116;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111111111111111117 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2117;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111111117;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111111111111111118 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2117;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111111118;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111111111111111119 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2117;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111111119;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources11116 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources11116.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111111111111110 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2117;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111110;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111111111111111 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2117;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111111;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str31111111111111111112 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2117;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111112;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str31111111111111111113 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i2117;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111111111111111113;
                    r16 = r5;
                } else {
                    j11 = j2;
                    i13 = 0;
                }
                int i2118 = i13;
                if ((j11 & 2359312) != 0) {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                } else {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                }
                if ((j12 & 2099216) == 0) {
                    str7 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.A1;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j12 & 2167056) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.U;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        order = (Order) observableField2.e();
                    } else {
                        order = null;
                    }
                    if ((j12 & j6) != 0) {
                        if (order != null) {
                            str11 = order.mRestaurantName;
                            str12 = order.mRestaurantAddress;
                            sb = new StringBuilder();
                            str13 = order.restaurantLocality;
                            if (str13 != null) {
                                sb.append(order.restaurantLocality + "-");
                            }
                            str14 = order.mRestaurantAddress;
                            if (str14 != null) {
                                sb.append(order.mRestaurantAddress);
                            }
                            string3 = sb.toString();
                        } else {
                            str11 = null;
                            str12 = null;
                            string3 = null;
                        }
                        string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                    } else {
                        str11 = null;
                        string2 = null;
                        string3 = null;
                    }
                    if ((j12 & 2166800) != 0) {
                        if (order != null) {
                            address = order.mDeliveryAddress;
                        } else {
                            address = null;
                        }
                        if (address != null) {
                            strJ = address.J();
                        } else {
                            strJ = null;
                        }
                        str8 = strD0;
                        string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                    } else {
                        str8 = strD0;
                        strJ = null;
                        string = null;
                    }
                    j16 = j12 & 2101520;
                    if (j16 != 0) {
                        if (order != null) {
                            r7 = order.mOnTime;
                        } else {
                            r7 = i15;
                        }
                        if (j16 != 0) {
                            if (r7 != 0) {
                                j17 = j12 | j5;
                            } else {
                                j17 = j12 | 4294967296L;
                            }
                            strJ = strJ;
                            str9 = string2;
                            String str21112 = string3;
                            str = str11;
                            j13 = j17;
                            string = string;
                            str5 = str21112;
                            r5 = r7;
                        } else {
                            r6 = r7;
                        }
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources11117 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources11117.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str31111111111111111114 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2118;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111111111111111114;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str31111111111111111115 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2118;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111115;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111111111111116 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2118;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111116;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111111111111117 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2118;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111117;
                        r16 = r5;
                    } else {
                        r6 = i15;
                    }
                    str9 = string2;
                    str5 = string3;
                    str = str11;
                    r4 = r6;
                } else {
                    str8 = strD0;
                    r4 = i15;
                    str = null;
                    str9 = null;
                    str5 = null;
                    strJ = null;
                    string = null;
                }
                j13 = j12;
                r5 = r4;
                j14 = j13 & 2105360;
                if (j14 != 0) {
                    if (gVar != null) {
                        observableField = gVar.X1;
                    } else {
                        observableField = null;
                    }
                    R(13, observableField);
                    if (observableField != null) {
                        str10 = (String) observableField.e();
                    } else {
                        str10 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str10);
                    if (j14 != 0) {
                        if (zIsEmpty) {
                            j15 = 176160768;
                        } else {
                            j15 = 88080384;
                        }
                        j13 |= j15;
                    }
                    constraintLayout = this.M;
                    if (zIsEmpty) {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                    } else {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                    }
                    f2 = dimension2;
                    if (zIsEmpty) {
                        i16 = 0;
                    } else {
                        i16 = 8;
                    }
                    Resources resources11118 = this.E.getResources();
                    if (zIsEmpty) {
                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                    } else {
                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    }
                    dimension = resources11118.getDimension(i17);
                } else {
                    spannedFromHtml = spannedFromHtml;
                    dimension = 0.0f;
                    str10 = null;
                    i16 = 0;
                }
                if ((j13 & j3) != 0) {
                    if (gVar != null) {
                        observableBoolean3 = gVar.C1;
                    } else {
                        observableBoolean3 = null;
                    }
                    i2 = i16;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str31111111111111111118 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2118;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111118;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str31111111111111111119 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i2118;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111111111111111119;
                    r16 = r5;
                } else {
                    i2 = i16;
                }
                if ((j13 & 2129936) != 0) {
                    if (gVar != null) {
                        observableInt = gVar.O;
                    } else {
                        observableInt = null;
                    }
                    z5 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    String str311111111111111111110 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i2118;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str311111111111111111110;
                    r16 = r5;
                } else {
                    z5 = z18;
                }
                String str311111111111111111111 = str9;
                str3 = str7;
                z = z16;
                aVar = aVar4;
                i6 = i2118;
                j7 = j13;
                str2 = str10;
                str4 = str8;
                z2 = z17;
                str6 = str311111111111111111111;
                r16 = r5;
            } else {
                j5 = 8589934592L;
            }
            if ((j2 & 2621456) != 0) {
                z13 = false;
            } else {
                z13 = false;
            }
            if ((j2 & 2166800) != 0) {
                j6 = 2101264;
                strD0 = null;
            } else {
                j6 = 2101264;
                strD0 = null;
            }
            if ((j2 & 2097200) == 0) {
                i10 = 0;
            } else {
                if (gVar != null) {
                    observableInt3 = gVar.X;
                } else {
                    observableInt3 = null;
                }
                R(5, observableInt3);
                if (observableInt3 != null) {
                    i10 = observableInt3.b;
                } else {
                    i10 = 0;
                }
            }
            j9 = j2 & 2097232;
            if (j9 != 0) {
                if (gVar != null) {
                    observableBoolean5 = gVar.U1;
                } else {
                    observableBoolean5 = null;
                }
                R(6, observableBoolean5);
                if (observableBoolean5 != null) {
                    z20 = observableBoolean5.b;
                } else {
                    z20 = false;
                }
                if (j9 != 0) {
                    if (z20) {
                        j19 = 2147483648L;
                    } else {
                        j19 = FileUtils.ONE_GB;
                    }
                    j2 |= j19;
                }
                if (z20) {
                    i11 = 4;
                } else {
                    i11 = 0;
                }
                z14 = !z20;
            } else {
                z14 = false;
                i11 = 0;
            }
            if ((j2 & 2097296) != 0) {
                if (gVar != null) {
                    observableArrayList2 = gVar.Q;
                } else {
                    observableArrayList2 = null;
                }
                T(7, observableArrayList2);
            } else {
                observableArrayList2 = null;
            }
            if ((j2 & 2097424) != 0) {
                if (gVar != null) {
                    observableBoolean2 = gVar.W1;
                } else {
                    observableBoolean2 = null;
                }
                R(8, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & 3145744) != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if ((j2 & 2097168) != 0) {
                    aVar3 = null;
                    bVar2 = null;
                    aVar2 = null;
                } else {
                    aVar3 = null;
                    bVar2 = null;
                    aVar2 = null;
                }
                if ((j2 & 2097680) != 0) {
                    aVar4 = aVar3;
                    if (gVar != null) {
                        observableInt2 = gVar.W;
                    } else {
                        observableInt2 = null;
                    }
                    bVar = bVar2;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & 2228240) != 0) {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    } else {
                        i4 = i12;
                        z16 = z14;
                        z6 = z15;
                        fVar = fVar2;
                        iconA = null;
                    }
                    j10 = j2 & 2098192;
                    if (j10 != 0) {
                        if (gVar != null) {
                            observableBoolean4 = gVar.Y;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(10, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z19 = observableBoolean4.b;
                        } else {
                            z19 = false;
                        }
                        if (j10 != 0) {
                            if (z19) {
                                j18 = 34896609280L;
                            } else {
                                j18 = 17448304640L;
                            }
                            j11 = j2 | j18;
                        } else {
                            j11 = j2;
                        }
                        if (z19) {
                            i13 = 0;
                        } else {
                            i13 = 8;
                        }
                        if (z19) {
                        }
                        int i2119 = i13;
                        if ((j11 & 2359312) != 0) {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        } else {
                            icon = iconA;
                            i7 = i14;
                            j12 = j11;
                            i3 = i11;
                            observableBoolean = observableBoolean2;
                            z17 = z10;
                            z7 = z11;
                            i8 = i10;
                            z3 = z12;
                            z8 = z13;
                            observableArrayList = observableArrayList2;
                            i15 = 0;
                            spannedFromHtml = null;
                        }
                        if ((j12 & 2099216) == 0) {
                            str7 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.A1;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j12 & 2167056) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.U;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                order = (Order) observableField2.e();
                            } else {
                                order = null;
                            }
                            if ((j12 & j6) != 0) {
                                if (order != null) {
                                    str11 = order.mRestaurantName;
                                    str12 = order.mRestaurantAddress;
                                    sb = new StringBuilder();
                                    str13 = order.restaurantLocality;
                                    if (str13 != null) {
                                        sb.append(order.restaurantLocality + "-");
                                    }
                                    str14 = order.mRestaurantAddress;
                                    if (str14 != null) {
                                        sb.append(order.mRestaurantAddress);
                                    }
                                    string3 = sb.toString();
                                } else {
                                    str11 = null;
                                    str12 = null;
                                    string3 = null;
                                }
                                string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                            } else {
                                str11 = null;
                                string2 = null;
                                string3 = null;
                            }
                            if ((j12 & 2166800) != 0) {
                                if (order != null) {
                                    address = order.mDeliveryAddress;
                                } else {
                                    address = null;
                                }
                                if (address != null) {
                                    strJ = address.J();
                                } else {
                                    strJ = null;
                                }
                                str8 = strD0;
                                string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                            } else {
                                str8 = strD0;
                                strJ = null;
                                string = null;
                            }
                            j16 = j12 & 2101520;
                            if (j16 != 0) {
                                if (order != null) {
                                    r7 = order.mOnTime;
                                } else {
                                    r7 = i15;
                                }
                                if (j16 != 0) {
                                    if (r7 != 0) {
                                        j17 = j12 | j5;
                                    } else {
                                        j17 = j12 | 4294967296L;
                                    }
                                    strJ = strJ;
                                    str9 = string2;
                                    String str21113 = string3;
                                    str = str11;
                                    j13 = j17;
                                    string = string;
                                    str5 = str21113;
                                    r5 = r7;
                                } else {
                                    r6 = r7;
                                }
                                j14 = j13 & 2105360;
                                if (j14 != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.X1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(13, observableField);
                                    if (observableField != null) {
                                        str10 = (String) observableField.e();
                                    } else {
                                        str10 = null;
                                    }
                                    zIsEmpty = TextUtils.isEmpty(str10);
                                    if (j14 != 0) {
                                        if (zIsEmpty) {
                                            j15 = 176160768;
                                        } else {
                                            j15 = 88080384;
                                        }
                                        j13 |= j15;
                                    }
                                    constraintLayout = this.M;
                                    if (zIsEmpty) {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                    } else {
                                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                    }
                                    f2 = dimension2;
                                    if (zIsEmpty) {
                                        i16 = 0;
                                    } else {
                                        i16 = 8;
                                    }
                                    Resources resources11119 = this.E.getResources();
                                    if (zIsEmpty) {
                                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                    } else {
                                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                    }
                                    dimension = resources11119.getDimension(i17);
                                } else {
                                    spannedFromHtml = spannedFromHtml;
                                    dimension = 0.0f;
                                    str10 = null;
                                    i16 = 0;
                                }
                                if ((j13 & j3) != 0) {
                                    if (gVar != null) {
                                        observableBoolean3 = gVar.C1;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i2 = i16;
                                    R(14, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & 2129936) != 0) {
                                        if (gVar != null) {
                                            observableInt = gVar.O;
                                        } else {
                                            observableInt = null;
                                        }
                                        z5 = z18;
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                        }
                                        String str311111111111111111112 = str9;
                                        str3 = str7;
                                        z = z16;
                                        aVar = aVar4;
                                        i6 = i2119;
                                        j7 = j13;
                                        str2 = str10;
                                        str4 = str8;
                                        z2 = z17;
                                        str6 = str311111111111111111112;
                                        r16 = r5;
                                    } else {
                                        z5 = z18;
                                    }
                                    String str311111111111111111113 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2119;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111111111113;
                                    r16 = r5;
                                } else {
                                    i2 = i16;
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str311111111111111111114 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i2119;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111111111114;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str311111111111111111115 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2119;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111111111115;
                                r16 = r5;
                            } else {
                                r6 = i15;
                            }
                            str9 = string2;
                            str5 = string3;
                            str = str11;
                            r4 = r6;
                        } else {
                            str8 = strD0;
                            r4 = i15;
                            str = null;
                            str9 = null;
                            str5 = null;
                            strJ = null;
                            string = null;
                        }
                        j13 = j12;
                        r5 = r4;
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources111110 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources111110.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str311111111111111111116 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i2119;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111111111116;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str311111111111111111117 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2119;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111111111111117;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str311111111111111111118 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i2119;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111111111111118;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str311111111111111111119 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i2119;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str311111111111111111119;
                        r16 = r5;
                    } else {
                        j11 = j2;
                        i13 = 0;
                    }
                    int i21110 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str21114 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str21114;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources111111 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources111111.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3111111111111111111110 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i21110;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111111111111111111110;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111111111111111111111 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i21110;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111111111111;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111111111111111111112 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i21110;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111111111112;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111111111111111111113 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21110;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111111111113;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources111112 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources111112.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str3111111111111111111114 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21110;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111111111114;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str3111111111111111111115 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21110;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111111111111115;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str3111111111111111111116 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21110;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111111111111116;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str3111111111111111111117 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21110;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str3111111111111111111117;
                    r16 = r5;
                } else {
                    aVar4 = aVar3;
                    bVar = bVar2;
                }
                if ((j2 & 2228240) != 0) {
                    i4 = i12;
                    z16 = z14;
                    z6 = z15;
                    fVar = fVar2;
                    iconA = null;
                } else {
                    i4 = i12;
                    z16 = z14;
                    z6 = z15;
                    fVar = fVar2;
                    iconA = null;
                }
                j10 = j2 & 2098192;
                if (j10 != 0) {
                    if (gVar != null) {
                        observableBoolean4 = gVar.Y;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(10, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z19 = observableBoolean4.b;
                    } else {
                        z19 = false;
                    }
                    if (j10 != 0) {
                        if (z19) {
                            j18 = 34896609280L;
                        } else {
                            j18 = 17448304640L;
                        }
                        j11 = j2 | j18;
                    } else {
                        j11 = j2;
                    }
                    if (z19) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    if (z19) {
                    }
                    int i21111 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str21115 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str21115;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources111113 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources111113.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str3111111111111111111118 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i21111;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str3111111111111111111118;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str3111111111111111111119 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i21111;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111111111119;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str31111111111111111111110 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i21111;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111111111111111111110;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str31111111111111111111111 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21111;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111111111;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources111114 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources111114.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111111111111111112 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21111;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111111112;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111111111111111113 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21111;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111111113;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str31111111111111111111114 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21111;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111111114;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str31111111111111111111115 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21111;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111111111111111111115;
                    r16 = r5;
                } else {
                    j11 = j2;
                    i13 = 0;
                }
                int i21112 = i13;
                if ((j11 & 2359312) != 0) {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                } else {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                }
                if ((j12 & 2099216) == 0) {
                    str7 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.A1;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j12 & 2167056) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.U;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        order = (Order) observableField2.e();
                    } else {
                        order = null;
                    }
                    if ((j12 & j6) != 0) {
                        if (order != null) {
                            str11 = order.mRestaurantName;
                            str12 = order.mRestaurantAddress;
                            sb = new StringBuilder();
                            str13 = order.restaurantLocality;
                            if (str13 != null) {
                                sb.append(order.restaurantLocality + "-");
                            }
                            str14 = order.mRestaurantAddress;
                            if (str14 != null) {
                                sb.append(order.mRestaurantAddress);
                            }
                            string3 = sb.toString();
                        } else {
                            str11 = null;
                            str12 = null;
                            string3 = null;
                        }
                        string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                    } else {
                        str11 = null;
                        string2 = null;
                        string3 = null;
                    }
                    if ((j12 & 2166800) != 0) {
                        if (order != null) {
                            address = order.mDeliveryAddress;
                        } else {
                            address = null;
                        }
                        if (address != null) {
                            strJ = address.J();
                        } else {
                            strJ = null;
                        }
                        str8 = strD0;
                        string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                    } else {
                        str8 = strD0;
                        strJ = null;
                        string = null;
                    }
                    j16 = j12 & 2101520;
                    if (j16 != 0) {
                        if (order != null) {
                            r7 = order.mOnTime;
                        } else {
                            r7 = i15;
                        }
                        if (j16 != 0) {
                            if (r7 != 0) {
                                j17 = j12 | j5;
                            } else {
                                j17 = j12 | 4294967296L;
                            }
                            strJ = strJ;
                            str9 = string2;
                            String str21116 = string3;
                            str = str11;
                            j13 = j17;
                            string = string;
                            str5 = str21116;
                            r5 = r7;
                        } else {
                            r6 = r7;
                        }
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources111115 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources111115.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str31111111111111111111116 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i21112;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111111111111111111116;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str31111111111111111111117 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21112;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111111117;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111111111111111118 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21112;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111111118;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111111111111111119 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21112;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111111119;
                        r16 = r5;
                    } else {
                        r6 = i15;
                    }
                    str9 = string2;
                    str5 = string3;
                    str = str11;
                    r4 = r6;
                } else {
                    str8 = strD0;
                    r4 = i15;
                    str = null;
                    str9 = null;
                    str5 = null;
                    strJ = null;
                    string = null;
                }
                j13 = j12;
                r5 = r4;
                j14 = j13 & 2105360;
                if (j14 != 0) {
                    if (gVar != null) {
                        observableField = gVar.X1;
                    } else {
                        observableField = null;
                    }
                    R(13, observableField);
                    if (observableField != null) {
                        str10 = (String) observableField.e();
                    } else {
                        str10 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str10);
                    if (j14 != 0) {
                        if (zIsEmpty) {
                            j15 = 176160768;
                        } else {
                            j15 = 88080384;
                        }
                        j13 |= j15;
                    }
                    constraintLayout = this.M;
                    if (zIsEmpty) {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                    } else {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                    }
                    f2 = dimension2;
                    if (zIsEmpty) {
                        i16 = 0;
                    } else {
                        i16 = 8;
                    }
                    Resources resources111116 = this.E.getResources();
                    if (zIsEmpty) {
                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                    } else {
                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    }
                    dimension = resources111116.getDimension(i17);
                } else {
                    spannedFromHtml = spannedFromHtml;
                    dimension = 0.0f;
                    str10 = null;
                    i16 = 0;
                }
                if ((j13 & j3) != 0) {
                    if (gVar != null) {
                        observableBoolean3 = gVar.C1;
                    } else {
                        observableBoolean3 = null;
                    }
                    i2 = i16;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str311111111111111111111110 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21112;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str311111111111111111111110;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str311111111111111111111111 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21112;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str311111111111111111111111;
                    r16 = r5;
                } else {
                    i2 = i16;
                }
                if ((j13 & 2129936) != 0) {
                    if (gVar != null) {
                        observableInt = gVar.O;
                    } else {
                        observableInt = null;
                    }
                    z5 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    String str311111111111111111111112 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21112;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str311111111111111111111112;
                    r16 = r5;
                } else {
                    z5 = z18;
                }
                String str311111111111111111111113 = str9;
                str3 = str7;
                z = z16;
                aVar = aVar4;
                i6 = i21112;
                j7 = j13;
                str2 = str10;
                str4 = str8;
                z2 = z17;
                str6 = str311111111111111111111113;
                r16 = r5;
            } else {
                observableBoolean2 = null;
            }
            if ((j2 & 3145744) != 0) {
                z4 = false;
            } else {
                z4 = false;
            }
            if ((j2 & 2097168) != 0) {
                aVar3 = null;
                bVar2 = null;
                aVar2 = null;
            } else {
                aVar3 = null;
                bVar2 = null;
                aVar2 = null;
            }
            if ((j2 & 2097680) != 0) {
                aVar4 = aVar3;
                if (gVar != null) {
                    observableInt2 = gVar.W;
                } else {
                    observableInt2 = null;
                }
                bVar = bVar2;
                R(9, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j2 & 2228240) != 0) {
                    i4 = i12;
                    z16 = z14;
                    z6 = z15;
                    fVar = fVar2;
                    iconA = null;
                } else {
                    i4 = i12;
                    z16 = z14;
                    z6 = z15;
                    fVar = fVar2;
                    iconA = null;
                }
                j10 = j2 & 2098192;
                if (j10 != 0) {
                    if (gVar != null) {
                        observableBoolean4 = gVar.Y;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(10, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z19 = observableBoolean4.b;
                    } else {
                        z19 = false;
                    }
                    if (j10 != 0) {
                        if (z19) {
                            j18 = 34896609280L;
                        } else {
                            j18 = 17448304640L;
                        }
                        j11 = j2 | j18;
                    } else {
                        j11 = j2;
                    }
                    if (z19) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    if (z19) {
                    }
                    int i21113 = i13;
                    if ((j11 & 2359312) != 0) {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    } else {
                        icon = iconA;
                        i7 = i14;
                        j12 = j11;
                        i3 = i11;
                        observableBoolean = observableBoolean2;
                        z17 = z10;
                        z7 = z11;
                        i8 = i10;
                        z3 = z12;
                        z8 = z13;
                        observableArrayList = observableArrayList2;
                        i15 = 0;
                        spannedFromHtml = null;
                    }
                    if ((j12 & 2099216) == 0) {
                        str7 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.A1;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j12 & 2167056) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.U;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            order = (Order) observableField2.e();
                        } else {
                            order = null;
                        }
                        if ((j12 & j6) != 0) {
                            if (order != null) {
                                str11 = order.mRestaurantName;
                                str12 = order.mRestaurantAddress;
                                sb = new StringBuilder();
                                str13 = order.restaurantLocality;
                                if (str13 != null) {
                                    sb.append(order.restaurantLocality + "-");
                                }
                                str14 = order.mRestaurantAddress;
                                if (str14 != null) {
                                    sb.append(order.mRestaurantAddress);
                                }
                                string3 = sb.toString();
                            } else {
                                str11 = null;
                                str12 = null;
                                string3 = null;
                            }
                            string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                        } else {
                            str11 = null;
                            string2 = null;
                            string3 = null;
                        }
                        if ((j12 & 2166800) != 0) {
                            if (order != null) {
                                address = order.mDeliveryAddress;
                            } else {
                                address = null;
                            }
                            if (address != null) {
                                strJ = address.J();
                            } else {
                                strJ = null;
                            }
                            str8 = strD0;
                            string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                        } else {
                            str8 = strD0;
                            strJ = null;
                            string = null;
                        }
                        j16 = j12 & 2101520;
                        if (j16 != 0) {
                            if (order != null) {
                                r7 = order.mOnTime;
                            } else {
                                r7 = i15;
                            }
                            if (j16 != 0) {
                                if (r7 != 0) {
                                    j17 = j12 | j5;
                                } else {
                                    j17 = j12 | 4294967296L;
                                }
                                strJ = strJ;
                                str9 = string2;
                                String str21117 = string3;
                                str = str11;
                                j13 = j17;
                                string = string;
                                str5 = str21117;
                                r5 = r7;
                            } else {
                                r6 = r7;
                            }
                            j14 = j13 & 2105360;
                            if (j14 != 0) {
                                if (gVar != null) {
                                    observableField = gVar.X1;
                                } else {
                                    observableField = null;
                                }
                                R(13, observableField);
                                if (observableField != null) {
                                    str10 = (String) observableField.e();
                                } else {
                                    str10 = null;
                                }
                                zIsEmpty = TextUtils.isEmpty(str10);
                                if (j14 != 0) {
                                    if (zIsEmpty) {
                                        j15 = 176160768;
                                    } else {
                                        j15 = 88080384;
                                    }
                                    j13 |= j15;
                                }
                                constraintLayout = this.M;
                                if (zIsEmpty) {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                                } else {
                                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                                }
                                f2 = dimension2;
                                if (zIsEmpty) {
                                    i16 = 0;
                                } else {
                                    i16 = 8;
                                }
                                Resources resources111117 = this.E.getResources();
                                if (zIsEmpty) {
                                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                                } else {
                                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                }
                                dimension = resources111117.getDimension(i17);
                            } else {
                                spannedFromHtml = spannedFromHtml;
                                dimension = 0.0f;
                                str10 = null;
                                i16 = 0;
                            }
                            if ((j13 & j3) != 0) {
                                if (gVar != null) {
                                    observableBoolean3 = gVar.C1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i2 = i16;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & 2129936) != 0) {
                                    if (gVar != null) {
                                        observableInt = gVar.O;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z18;
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                    }
                                    String str311111111111111111111114 = str9;
                                    str3 = str7;
                                    z = z16;
                                    aVar = aVar4;
                                    i6 = i21113;
                                    j7 = j13;
                                    str2 = str10;
                                    str4 = str8;
                                    z2 = z17;
                                    str6 = str311111111111111111111114;
                                    r16 = r5;
                                } else {
                                    z5 = z18;
                                }
                                String str311111111111111111111115 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i21113;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111111111111115;
                                r16 = r5;
                            } else {
                                i2 = i16;
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str311111111111111111111116 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i21113;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str311111111111111111111116;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str311111111111111111111117 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21113;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111111111111111117;
                            r16 = r5;
                        } else {
                            r6 = i15;
                        }
                        str9 = string2;
                        str5 = string3;
                        str = str11;
                        r4 = r6;
                    } else {
                        str8 = strD0;
                        r4 = i15;
                        str = null;
                        str9 = null;
                        str5 = null;
                        strJ = null;
                        string = null;
                    }
                    j13 = j12;
                    r5 = r4;
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources111118 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources111118.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str311111111111111111111118 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21113;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str311111111111111111111118;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str311111111111111111111119 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21113;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str311111111111111111111119;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str3111111111111111111111110 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21113;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111111111111111110;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str3111111111111111111111111 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21113;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str3111111111111111111111111;
                    r16 = r5;
                } else {
                    j11 = j2;
                    i13 = 0;
                }
                int i21114 = i13;
                if ((j11 & 2359312) != 0) {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                } else {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                }
                if ((j12 & 2099216) == 0) {
                    str7 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.A1;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j12 & 2167056) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.U;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        order = (Order) observableField2.e();
                    } else {
                        order = null;
                    }
                    if ((j12 & j6) != 0) {
                        if (order != null) {
                            str11 = order.mRestaurantName;
                            str12 = order.mRestaurantAddress;
                            sb = new StringBuilder();
                            str13 = order.restaurantLocality;
                            if (str13 != null) {
                                sb.append(order.restaurantLocality + "-");
                            }
                            str14 = order.mRestaurantAddress;
                            if (str14 != null) {
                                sb.append(order.mRestaurantAddress);
                            }
                            string3 = sb.toString();
                        } else {
                            str11 = null;
                            str12 = null;
                            string3 = null;
                        }
                        string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                    } else {
                        str11 = null;
                        string2 = null;
                        string3 = null;
                    }
                    if ((j12 & 2166800) != 0) {
                        if (order != null) {
                            address = order.mDeliveryAddress;
                        } else {
                            address = null;
                        }
                        if (address != null) {
                            strJ = address.J();
                        } else {
                            strJ = null;
                        }
                        str8 = strD0;
                        string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                    } else {
                        str8 = strD0;
                        strJ = null;
                        string = null;
                    }
                    j16 = j12 & 2101520;
                    if (j16 != 0) {
                        if (order != null) {
                            r7 = order.mOnTime;
                        } else {
                            r7 = i15;
                        }
                        if (j16 != 0) {
                            if (r7 != 0) {
                                j17 = j12 | j5;
                            } else {
                                j17 = j12 | 4294967296L;
                            }
                            strJ = strJ;
                            str9 = string2;
                            String str21118 = string3;
                            str = str11;
                            j13 = j17;
                            string = string;
                            str5 = str21118;
                            r5 = r7;
                        } else {
                            r6 = r7;
                        }
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources111119 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources111119.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str3111111111111111111111112 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i21114;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str3111111111111111111111112;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str3111111111111111111111113 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21114;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111111111111113;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str3111111111111111111111114 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21114;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str3111111111111111111111114;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str3111111111111111111111115 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21114;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111111111111111115;
                        r16 = r5;
                    } else {
                        r6 = i15;
                    }
                    str9 = string2;
                    str5 = string3;
                    str = str11;
                    r4 = r6;
                } else {
                    str8 = strD0;
                    r4 = i15;
                    str = null;
                    str9 = null;
                    str5 = null;
                    strJ = null;
                    string = null;
                }
                j13 = j12;
                r5 = r4;
                j14 = j13 & 2105360;
                if (j14 != 0) {
                    if (gVar != null) {
                        observableField = gVar.X1;
                    } else {
                        observableField = null;
                    }
                    R(13, observableField);
                    if (observableField != null) {
                        str10 = (String) observableField.e();
                    } else {
                        str10 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str10);
                    if (j14 != 0) {
                        if (zIsEmpty) {
                            j15 = 176160768;
                        } else {
                            j15 = 88080384;
                        }
                        j13 |= j15;
                    }
                    constraintLayout = this.M;
                    if (zIsEmpty) {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                    } else {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                    }
                    f2 = dimension2;
                    if (zIsEmpty) {
                        i16 = 0;
                    } else {
                        i16 = 8;
                    }
                    Resources resources1111110 = this.E.getResources();
                    if (zIsEmpty) {
                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                    } else {
                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    }
                    dimension = resources1111110.getDimension(i17);
                } else {
                    spannedFromHtml = spannedFromHtml;
                    dimension = 0.0f;
                    str10 = null;
                    i16 = 0;
                }
                if ((j13 & j3) != 0) {
                    if (gVar != null) {
                        observableBoolean3 = gVar.C1;
                    } else {
                        observableBoolean3 = null;
                    }
                    i2 = i16;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str3111111111111111111111116 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21114;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str3111111111111111111111116;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str3111111111111111111111117 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21114;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str3111111111111111111111117;
                    r16 = r5;
                } else {
                    i2 = i16;
                }
                if ((j13 & 2129936) != 0) {
                    if (gVar != null) {
                        observableInt = gVar.O;
                    } else {
                        observableInt = null;
                    }
                    z5 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    String str3111111111111111111111118 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21114;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str3111111111111111111111118;
                    r16 = r5;
                } else {
                    z5 = z18;
                }
                String str3111111111111111111111119 = str9;
                str3 = str7;
                z = z16;
                aVar = aVar4;
                i6 = i21114;
                j7 = j13;
                str2 = str10;
                str4 = str8;
                z2 = z17;
                str6 = str3111111111111111111111119;
                r16 = r5;
            } else {
                aVar4 = aVar3;
                bVar = bVar2;
            }
            if ((j2 & 2228240) != 0) {
                i4 = i12;
                z16 = z14;
                z6 = z15;
                fVar = fVar2;
                iconA = null;
            } else {
                i4 = i12;
                z16 = z14;
                z6 = z15;
                fVar = fVar2;
                iconA = null;
            }
            j10 = j2 & 2098192;
            if (j10 != 0) {
                if (gVar != null) {
                    observableBoolean4 = gVar.Y;
                } else {
                    observableBoolean4 = null;
                }
                R(10, observableBoolean4);
                if (observableBoolean4 != null) {
                    z19 = observableBoolean4.b;
                } else {
                    z19 = false;
                }
                if (j10 != 0) {
                    if (z19) {
                        j18 = 34896609280L;
                    } else {
                        j18 = 17448304640L;
                    }
                    j11 = j2 | j18;
                } else {
                    j11 = j2;
                }
                if (z19) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                if (z19) {
                }
                int i21115 = i13;
                if ((j11 & 2359312) != 0) {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                } else {
                    icon = iconA;
                    i7 = i14;
                    j12 = j11;
                    i3 = i11;
                    observableBoolean = observableBoolean2;
                    z17 = z10;
                    z7 = z11;
                    i8 = i10;
                    z3 = z12;
                    z8 = z13;
                    observableArrayList = observableArrayList2;
                    i15 = 0;
                    spannedFromHtml = null;
                }
                if ((j12 & 2099216) == 0) {
                    str7 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.A1;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j12 & 2167056) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.U;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        order = (Order) observableField2.e();
                    } else {
                        order = null;
                    }
                    if ((j12 & j6) != 0) {
                        if (order != null) {
                            str11 = order.mRestaurantName;
                            str12 = order.mRestaurantAddress;
                            sb = new StringBuilder();
                            str13 = order.restaurantLocality;
                            if (str13 != null) {
                                sb.append(order.restaurantLocality + "-");
                            }
                            str14 = order.mRestaurantAddress;
                            if (str14 != null) {
                                sb.append(order.mRestaurantAddress);
                            }
                            string3 = sb.toString();
                        } else {
                            str11 = null;
                            str12 = null;
                            string3 = null;
                        }
                        string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                    } else {
                        str11 = null;
                        string2 = null;
                        string3 = null;
                    }
                    if ((j12 & 2166800) != 0) {
                        if (order != null) {
                            address = order.mDeliveryAddress;
                        } else {
                            address = null;
                        }
                        if (address != null) {
                            strJ = address.J();
                        } else {
                            strJ = null;
                        }
                        str8 = strD0;
                        string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                    } else {
                        str8 = strD0;
                        strJ = null;
                        string = null;
                    }
                    j16 = j12 & 2101520;
                    if (j16 != 0) {
                        if (order != null) {
                            r7 = order.mOnTime;
                        } else {
                            r7 = i15;
                        }
                        if (j16 != 0) {
                            if (r7 != 0) {
                                j17 = j12 | j5;
                            } else {
                                j17 = j12 | 4294967296L;
                            }
                            strJ = strJ;
                            str9 = string2;
                            String str21119 = string3;
                            str = str11;
                            j13 = j17;
                            string = string;
                            str5 = str21119;
                            r5 = r7;
                        } else {
                            r6 = r7;
                        }
                        j14 = j13 & 2105360;
                        if (j14 != 0) {
                            if (gVar != null) {
                                observableField = gVar.X1;
                            } else {
                                observableField = null;
                            }
                            R(13, observableField);
                            if (observableField != null) {
                                str10 = (String) observableField.e();
                            } else {
                                str10 = null;
                            }
                            zIsEmpty = TextUtils.isEmpty(str10);
                            if (j14 != 0) {
                                if (zIsEmpty) {
                                    j15 = 176160768;
                                } else {
                                    j15 = 88080384;
                                }
                                j13 |= j15;
                            }
                            constraintLayout = this.M;
                            if (zIsEmpty) {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                            } else {
                                dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            }
                            f2 = dimension2;
                            if (zIsEmpty) {
                                i16 = 0;
                            } else {
                                i16 = 8;
                            }
                            Resources resources1111111 = this.E.getResources();
                            if (zIsEmpty) {
                                i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                            } else {
                                i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                            }
                            dimension = resources1111111.getDimension(i17);
                        } else {
                            spannedFromHtml = spannedFromHtml;
                            dimension = 0.0f;
                            str10 = null;
                            i16 = 0;
                        }
                        if ((j13 & j3) != 0) {
                            if (gVar != null) {
                                observableBoolean3 = gVar.C1;
                            } else {
                                observableBoolean3 = null;
                            }
                            i2 = i16;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & 2129936) != 0) {
                                if (gVar != null) {
                                    observableInt = gVar.O;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z18;
                                R(15, observableInt);
                                if (observableInt != null) {
                                }
                                String str31111111111111111111111110 = str9;
                                str3 = str7;
                                z = z16;
                                aVar = aVar4;
                                i6 = i21115;
                                j7 = j13;
                                str2 = str10;
                                str4 = str8;
                                z2 = z17;
                                str6 = str31111111111111111111111110;
                                r16 = r5;
                            } else {
                                z5 = z18;
                            }
                            String str31111111111111111111111111 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21115;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111111111111;
                            r16 = r5;
                        } else {
                            i2 = i16;
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111111111111111111112 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21115;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111111111112;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111111111111111111113 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21115;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111111111113;
                        r16 = r5;
                    } else {
                        r6 = i15;
                    }
                    str9 = string2;
                    str5 = string3;
                    str = str11;
                    r4 = r6;
                } else {
                    str8 = strD0;
                    r4 = i15;
                    str = null;
                    str9 = null;
                    str5 = null;
                    strJ = null;
                    string = null;
                }
                j13 = j12;
                r5 = r4;
                j14 = j13 & 2105360;
                if (j14 != 0) {
                    if (gVar != null) {
                        observableField = gVar.X1;
                    } else {
                        observableField = null;
                    }
                    R(13, observableField);
                    if (observableField != null) {
                        str10 = (String) observableField.e();
                    } else {
                        str10 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str10);
                    if (j14 != 0) {
                        if (zIsEmpty) {
                            j15 = 176160768;
                        } else {
                            j15 = 88080384;
                        }
                        j13 |= j15;
                    }
                    constraintLayout = this.M;
                    if (zIsEmpty) {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                    } else {
                        dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                    }
                    f2 = dimension2;
                    if (zIsEmpty) {
                        i16 = 0;
                    } else {
                        i16 = 8;
                    }
                    Resources resources1111112 = this.E.getResources();
                    if (zIsEmpty) {
                        i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                    } else {
                        i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    }
                    dimension = resources1111112.getDimension(i17);
                } else {
                    spannedFromHtml = spannedFromHtml;
                    dimension = 0.0f;
                    str10 = null;
                    i16 = 0;
                }
                if ((j13 & j3) != 0) {
                    if (gVar != null) {
                        observableBoolean3 = gVar.C1;
                    } else {
                        observableBoolean3 = null;
                    }
                    i2 = i16;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str31111111111111111111111114 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21115;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111111111114;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str31111111111111111111111115 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21115;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111111111111111111111115;
                    r16 = r5;
                } else {
                    i2 = i16;
                }
                if ((j13 & 2129936) != 0) {
                    if (gVar != null) {
                        observableInt = gVar.O;
                    } else {
                        observableInt = null;
                    }
                    z5 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    String str31111111111111111111111116 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21115;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str31111111111111111111111116;
                    r16 = r5;
                } else {
                    z5 = z18;
                }
                String str31111111111111111111111117 = str9;
                str3 = str7;
                z = z16;
                aVar = aVar4;
                i6 = i21115;
                j7 = j13;
                str2 = str10;
                str4 = str8;
                z2 = z17;
                str6 = str31111111111111111111111117;
                r16 = r5;
            } else {
                j11 = j2;
                i13 = 0;
            }
            int i21116 = i13;
            if ((j11 & 2359312) != 0) {
                icon = iconA;
                i7 = i14;
                j12 = j11;
                i3 = i11;
                observableBoolean = observableBoolean2;
                z17 = z10;
                z7 = z11;
                i8 = i10;
                z3 = z12;
                z8 = z13;
                observableArrayList = observableArrayList2;
                i15 = 0;
                spannedFromHtml = null;
            } else {
                icon = iconA;
                i7 = i14;
                j12 = j11;
                i3 = i11;
                observableBoolean = observableBoolean2;
                z17 = z10;
                z7 = z11;
                i8 = i10;
                z3 = z12;
                z8 = z13;
                observableArrayList = observableArrayList2;
                i15 = 0;
                spannedFromHtml = null;
            }
            if ((j12 & 2099216) == 0) {
                str7 = null;
            } else {
                if (gVar != null) {
                    observableField3 = gVar.A1;
                } else {
                    observableField3 = null;
                }
                R(11, observableField3);
                if (observableField3 != null) {
                    str7 = (String) observableField3.e();
                } else {
                    str7 = null;
                }
            }
            if ((j12 & 2167056) != 0) {
                if (gVar != null) {
                    observableField2 = gVar.U;
                } else {
                    observableField2 = null;
                }
                R(12, observableField2);
                if (observableField2 != null) {
                    order = (Order) observableField2.e();
                } else {
                    order = null;
                }
                if ((j12 & j6) != 0) {
                    if (order != null) {
                        str11 = order.mRestaurantName;
                        str12 = order.mRestaurantAddress;
                        sb = new StringBuilder();
                        str13 = order.restaurantLocality;
                        if (str13 != null) {
                            sb.append(order.restaurantLocality + "-");
                        }
                        str14 = order.mRestaurantAddress;
                        if (str14 != null) {
                            sb.append(order.mRestaurantAddress);
                        }
                        string3 = sb.toString();
                    } else {
                        str11 = null;
                        str12 = null;
                        string3 = null;
                    }
                    string2 = this.O.getResources().getString(i.delivering_from_location, str11, str12);
                } else {
                    str11 = null;
                    string2 = null;
                    string3 = null;
                }
                if ((j12 & 2166800) != 0) {
                    if (order != null) {
                        address = order.mDeliveryAddress;
                    } else {
                        address = null;
                    }
                    if (address != null) {
                        strJ = address.J();
                    } else {
                        strJ = null;
                    }
                    str8 = strD0;
                    string = this.Y.getResources().getString(i.delivering_to_location, str8, strJ);
                } else {
                    str8 = strD0;
                    strJ = null;
                    string = null;
                }
                j16 = j12 & 2101520;
                if (j16 != 0) {
                    if (order != null) {
                        r7 = order.mOnTime;
                    } else {
                        r7 = i15;
                    }
                    if (j16 != 0) {
                        if (r7 != 0) {
                            j17 = j12 | j5;
                        } else {
                            j17 = j12 | 4294967296L;
                        }
                        strJ = strJ;
                        str9 = string2;
                        String str211110 = string3;
                        str = str11;
                        j13 = j17;
                        string = string;
                        str5 = str211110;
                        r5 = r7;
                    } else {
                        r6 = r7;
                    }
                    j14 = j13 & 2105360;
                    if (j14 != 0) {
                        if (gVar != null) {
                            observableField = gVar.X1;
                        } else {
                            observableField = null;
                        }
                        R(13, observableField);
                        if (observableField != null) {
                            str10 = (String) observableField.e();
                        } else {
                            str10 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str10);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j15 = 176160768;
                            } else {
                                j15 = 88080384;
                            }
                            j13 |= j15;
                        }
                        constraintLayout = this.M;
                        if (zIsEmpty) {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                        } else {
                            dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                        }
                        f2 = dimension2;
                        if (zIsEmpty) {
                            i16 = 0;
                        } else {
                            i16 = 8;
                        }
                        Resources resources1111113 = this.E.getResources();
                        if (zIsEmpty) {
                            i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                        } else {
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        }
                        dimension = resources1111113.getDimension(i17);
                    } else {
                        spannedFromHtml = spannedFromHtml;
                        dimension = 0.0f;
                        str10 = null;
                        i16 = 0;
                    }
                    if ((j13 & j3) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.C1;
                        } else {
                            observableBoolean3 = null;
                        }
                        i2 = i16;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & 2129936) != 0) {
                            if (gVar != null) {
                                observableInt = gVar.O;
                            } else {
                                observableInt = null;
                            }
                            z5 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            String str31111111111111111111111118 = str9;
                            str3 = str7;
                            z = z16;
                            aVar = aVar4;
                            i6 = i21116;
                            j7 = j13;
                            str2 = str10;
                            str4 = str8;
                            z2 = z17;
                            str6 = str31111111111111111111111118;
                            r16 = r5;
                        } else {
                            z5 = z18;
                        }
                        String str31111111111111111111111119 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21116;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str31111111111111111111111119;
                        r16 = r5;
                    } else {
                        i2 = i16;
                    }
                    if ((j13 & 2129936) != 0) {
                        if (gVar != null) {
                            observableInt = gVar.O;
                        } else {
                            observableInt = null;
                        }
                        z5 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        String str311111111111111111111111110 = str9;
                        str3 = str7;
                        z = z16;
                        aVar = aVar4;
                        i6 = i21116;
                        j7 = j13;
                        str2 = str10;
                        str4 = str8;
                        z2 = z17;
                        str6 = str311111111111111111111111110;
                        r16 = r5;
                    } else {
                        z5 = z18;
                    }
                    String str311111111111111111111111111 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21116;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str311111111111111111111111111;
                    r16 = r5;
                } else {
                    r6 = i15;
                }
                str9 = string2;
                str5 = string3;
                str = str11;
                r4 = r6;
            } else {
                str8 = strD0;
                r4 = i15;
                str = null;
                str9 = null;
                str5 = null;
                strJ = null;
                string = null;
            }
            j13 = j12;
            r5 = r4;
            j14 = j13 & 2105360;
            if (j14 != 0) {
                if (gVar != null) {
                    observableField = gVar.X1;
                } else {
                    observableField = null;
                }
                R(13, observableField);
                if (observableField != null) {
                    str10 = (String) observableField.e();
                } else {
                    str10 = null;
                }
                zIsEmpty = TextUtils.isEmpty(str10);
                if (j14 != 0) {
                    if (zIsEmpty) {
                        j15 = 176160768;
                    } else {
                        j15 = 88080384;
                    }
                    j13 |= j15;
                }
                constraintLayout = this.M;
                if (zIsEmpty) {
                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_92dp);
                } else {
                    dimension2 = constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                }
                f2 = dimension2;
                if (zIsEmpty) {
                    i16 = 0;
                } else {
                    i16 = 8;
                }
                Resources resources1111114 = this.E.getResources();
                if (zIsEmpty) {
                    i17 = in.swiggy.android.commonsui.ui.g.margin_20dp;
                } else {
                    i17 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                dimension = resources1111114.getDimension(i17);
            } else {
                spannedFromHtml = spannedFromHtml;
                dimension = 0.0f;
                str10 = null;
                i16 = 0;
            }
            if ((j13 & j3) != 0) {
                if (gVar != null) {
                    observableBoolean3 = gVar.C1;
                } else {
                    observableBoolean3 = null;
                }
                i2 = i16;
                R(14, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j13 & 2129936) != 0) {
                    if (gVar != null) {
                        observableInt = gVar.O;
                    } else {
                        observableInt = null;
                    }
                    z5 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    String str311111111111111111111111112 = str9;
                    str3 = str7;
                    z = z16;
                    aVar = aVar4;
                    i6 = i21116;
                    j7 = j13;
                    str2 = str10;
                    str4 = str8;
                    z2 = z17;
                    str6 = str311111111111111111111111112;
                    r16 = r5;
                } else {
                    z5 = z18;
                }
                String str311111111111111111111111113 = str9;
                str3 = str7;
                z = z16;
                aVar = aVar4;
                i6 = i21116;
                j7 = j13;
                str2 = str10;
                str4 = str8;
                z2 = z17;
                str6 = str311111111111111111111111113;
                r16 = r5;
            } else {
                i2 = i16;
            }
            if ((j13 & 2129936) != 0) {
                if (gVar != null) {
                    observableInt = gVar.O;
                } else {
                    observableInt = null;
                }
                z5 = z18;
                R(15, observableInt);
                if (observableInt != null) {
                }
                String str311111111111111111111111114 = str9;
                str3 = str7;
                z = z16;
                aVar = aVar4;
                i6 = i21116;
                j7 = j13;
                str2 = str10;
                str4 = str8;
                z2 = z17;
                str6 = str311111111111111111111111114;
                r16 = r5;
            } else {
                z5 = z18;
            }
            String str311111111111111111111111115 = str9;
            str3 = str7;
            z = z16;
            aVar = aVar4;
            i6 = i21116;
            j7 = j13;
            str2 = str10;
            str4 = str8;
            z2 = z17;
            str6 = str311111111111111111111111115;
            r16 = r5;
        } else {
            j3 = 2113552;
            j4 = 2105360;
            j5 = 8589934592L;
            j6 = 2101264;
            j7 = j2;
            dimension = 0.0f;
            f2 = 0.0f;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            strJ = null;
            str5 = null;
            str6 = null;
            icon = null;
            spannedFromHtml = null;
            fVar = null;
            bVar = null;
            aVar = null;
            observableBoolean = null;
            string = null;
            observableArrayList = null;
            aVar2 = null;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            i3 = 0;
            r16 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            i8 = 0;
            z8 = false;
        }
        float f3 = dimension;
        HashMap map = (j7 & 2097152) != 0 ? (HashMap) in.swiggy.android.orderdetails.b.b.getF87262a() : null;
        if ((j7 & j5) != 0) {
            ObservableBoolean observableBoolean10 = gVar != null ? gVar.W1 : observableBoolean;
            R(8, observableBoolean10);
            if (observableBoolean10 != null) {
                z6 = observableBoolean10.b;
            }
            z9 = !z6;
        } else {
            z9 = false;
        }
        boolean z24 = z6;
        long j21 = j7 & 2101520;
        if (j21 != 0) {
            if (r16 == 0) {
                z9 = false;
            }
            j8 = j21 != 0 ? j7 | (z9 ? 137438953472L : 68719476736L) : j7;
            i9 = z9 ? 0 : 4;
        } else {
            j8 = j7;
            i9 = 0;
        }
        if ((j8 & 2099216) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j8 & 2097152) != 0) {
            SwiggyTextView swiggyTextView = this.w;
            com.facebook.appevents.c.W(swiggyTextView, null, swiggyTextView.getResources().getString(n.accessibility_role_button), null, null, null);
            in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.N(this.W);
            u.f(this.A, true, true);
            s.c0(this.C, map);
            com.facebook.appevents.c.Q(this.D, true);
            in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.N(this.F);
        }
        if ((j8 & 2097176) != 0) {
            this.I.setContentLoading(z3);
        }
        if ((j8 & 2097170) != 0) {
            this.I.setClearAnimationListeners(z2);
        }
        if ((j8 & 2162704) != 0) {
            com.bumptech.glide.d.y0(this.J, str4);
        }
        if ((j8 & j6) != 0) {
            com.bumptech.glide.d.y0(this.K, strJ);
            com.bumptech.glide.d.y0(this.U, str5);
            com.bumptech.glide.d.y0(this.D, str);
            if (z.p >= 4) {
                this.O.setContentDescription(str6);
            }
        }
        if ((j8 & 2097232) != 0) {
            m.d(this.L, i3);
            com.facebook.appevents.c.z0(this.M, z);
        }
        if ((j8 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.k(this.M, f2);
            com.bumptech.glide.d.y0(this.N, str2);
            m.d(this.N, i2);
            m.e0(this.E, f3);
        }
        if ((j8 & 2097168) != 0) {
            com.facebook.appevents.c.o0(this.P, aVar);
            this.C.b(bVar);
            com.facebook.appevents.c.o0(this.D, aVar2);
        }
        if ((j8 & j3) != 0) {
            com.facebook.appevents.c.z0(this.P, z5);
        }
        if ((j8 & 2621456) != 0) {
            boolean z25 = z8;
            com.facebook.appevents.c.z0(this.Q, z25);
            this.R.Z(Boolean.valueOf(z25));
        }
        if ((j8 & 2097169) != 0) {
            in.swiggy.android.viewmodelfactoryutils.f fVar3 = fVar;
            this.R.a0(fVar3);
            this.T.Z(fVar3);
        }
        if ((j8 & 3145744) != 0) {
            com.facebook.appevents.c.z0(this.S, z4);
        }
        if ((j8 & 2097172) != 0) {
            com.facebook.appevents.c.z0(this.V, z7);
        }
        if ((j8 & 2098192) != 0) {
            m.d(this.W, i7);
            m.d(this.X, i6);
        }
        if ((j8 & 2166800) != 0 && z.p >= 4) {
            this.Y.setContentDescription(string);
        }
        if ((j8 & 2101520) != 0) {
            m.d(this.y, i9);
        }
        if ((j8 & 2097424) != 0) {
            com.facebook.appevents.c.z0(this.z, z24);
        }
        if ((j8 & 2359312) != 0) {
            com.bumptech.glide.d.y0(this.B, spannedFromHtml);
        }
        if ((j8 & 2129936) != 0) {
            SwiggyViewPager swiggyViewPager = this.C;
            int i30 = i5;
            if (swiggyViewPager.getCurrentItem() != i30) {
                swiggyViewPager.setCurrentItem(i30);
            }
        }
        if ((j8 & 2097296) != 0) {
            s.b0(this.C, observableArrayList);
        }
        if ((j8 & 2097200) != 0) {
            this.E.setTextColor(i8);
        }
        if ((j8 & 2097680) != 0) {
            this.E.setFontIcon(i4);
        }
        if ((j8 & 2228240) != 0) {
            this.G.setIcon(icon);
        }
        this.R.h();
        this.T.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.Z != 0) {
                    return true;
                }
                return this.R.p() || this.T.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.Z = 2097152L;
        }
        this.R.t();
        this.T.t();
        C();
    }
}
