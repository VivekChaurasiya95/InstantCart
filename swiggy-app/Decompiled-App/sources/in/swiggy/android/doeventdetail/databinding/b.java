package in.swiggy.android.doeventdetail.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.u;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dodineoutwidgets.databinding.f;
import in.swiggy.android.dodineoutwidgets.databinding.i;
import in.swiggy.android.dodineoutwidgets.databinding.j;
import in.swiggy.android.dodineoutwidgets.e;
import in.swiggy.android.doeventdetail.d;
import in.swiggy.android.lottieloader.l;
import in.swiggy.android.lottieloader.n;
import in.swiggy.android.mndutils.databinding.c;
import in.swiggy.android.mndutils.k;
import in.swiggy.android.mxn.bindingadapters.w;
import in.swiggy.android.view.DineoutToolbar;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z V;
    public static final SparseIntArray W;
    public final ShimmerFrameLayout A;
    public final in.swiggy.android.lottieloader.databinding.a B;
    public final AppCompatImageView C;
    public final View D;
    public final SwiggyCommonRecyclerView E;
    public final FrameLayout F;
    public final ShimmerFrameLayout G;
    public final MaterialCardView H;
    public final DineoutToolbar I;
    public final LinearLayout J;
    public final ConstraintLayout K;
    public final f L;
    public final LinearLayout M;
    public final DineoutToolbar N;
    public in.swiggy.android.doeventdetail.viewmodels.b O;
    public in.swiggy.android.doutils.viewmodels.a P;
    public l Q;
    public final View R;
    public final i S;
    public final j T;
    public long U;
    public final c w;
    public final FrameLayout x;
    public final ShimmerFrameLayout y;
    public final ShimmerFrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(23);
        V = zVar;
        zVar.Q(6, new String[]{"dineout_scenes_error_layout", "dineout_rdp_footer", "dineout_rdp_footer_v2"}, new int[]{16, 17, 18}, new int[]{k.dineout_scenes_error_layout, e.dineout_rdp_footer, e.dineout_rdp_footer_v2});
        zVar.Q(10, new String[]{"dineout_page_section_navigator_item"}, new int[]{15}, new int[]{e.dineout_page_section_navigator_item});
        zVar.Q(13, new String[]{"lottie_loader_layout"}, new int[]{19}, new int[]{n.lottie_loader_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(d.event_detail_shimmer, 14);
        sparseIntArray.put(d.status_bar_padding, 20);
        sparseIntArray.put(d.media_card_container, 21);
        sparseIntArray.put(d.overlay_toolbar, 22);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(16, view, gVar);
        Object[] objArrX = z.x(gVar, view, 23, V, W);
        c cVar = (c) objArrX[16];
        FrameLayout frameLayout = (FrameLayout) objArrX[13];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[3];
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) objArrX[4];
        ShimmerFrameLayout shimmerFrameLayout3 = (ShimmerFrameLayout) objArrX[5];
        in.swiggy.android.lottieloader.databinding.a aVar = (in.swiggy.android.lottieloader.databinding.a) objArrX[19];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        View view2 = (View) objArrX[14];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[7];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[10];
        ShimmerFrameLayout shimmerFrameLayout4 = (ShimmerFrameLayout) objArrX[12];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[21];
        DineoutToolbar dineoutToolbar = (DineoutToolbar) objArrX[22];
        LinearLayout linearLayout = (LinearLayout) objArrX[11];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[6];
        f fVar = (f) objArrX[15];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[8];
        DineoutToolbar dineoutToolbar2 = (DineoutToolbar) objArrX[9];
        this.w = cVar;
        this.x = frameLayout;
        this.y = shimmerFrameLayout;
        this.z = shimmerFrameLayout2;
        this.A = shimmerFrameLayout3;
        this.B = aVar;
        this.C = appCompatImageView;
        this.D = view2;
        this.E = swiggyCommonRecyclerView;
        this.F = frameLayout2;
        this.G = shimmerFrameLayout4;
        this.H = materialCardView;
        this.I = dineoutToolbar;
        this.J = linearLayout;
        this.K = constraintLayout;
        this.L = fVar;
        this.M = linearLayout2;
        this.N = dineoutToolbar2;
        this.U = -1L;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        frameLayout.setTag(null);
        shimmerFrameLayout.setTag(null);
        shimmerFrameLayout2.setTag(null);
        shimmerFrameLayout3.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        appCompatImageView.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        frameLayout2.setTag(null);
        shimmerFrameLayout4.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        View view3 = (View) objArrX[1];
        this.R = view3;
        view3.setTag(null);
        i iVar = (i) objArrX[17];
        this.S = iVar;
        if (iVar != null) {
            iVar.f10148k = this;
        }
        j jVar = (j) objArrX[18];
        this.T = jVar;
        if (jVar != null) {
            jVar.f10148k = this;
        }
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        if (fVar != null) {
            fVar.f10148k = this;
        }
        linearLayout2.setTag(null);
        dineoutToolbar2.setTag(null);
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
                    this.U |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 32768;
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
        this.L.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.S.J(lifecycleOwner);
        this.T.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.O = (in.swiggy.android.doeventdetail.viewmodels.b) obj;
            synchronized (this) {
                this.U |= 65536;
            }
            c(225);
            C();
            return true;
        }
        if (56 == i2) {
            Z((in.swiggy.android.doutils.viewmodels.a) obj);
            return true;
        }
        if (120 != i2) {
            return false;
        }
        a0((l) obj);
        return true;
    }

    public final void Z(in.swiggy.android.doutils.viewmodels.a aVar) {
        this.P = aVar;
        synchronized (this) {
            this.U |= 131072;
        }
        c(56);
        C();
    }

    public final void a0(l lVar) {
        this.Q = lVar;
        synchronized (this) {
            this.U |= 262144;
        }
        c(120);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0183  */
    /* JADX WARN: Code duplicated, block: B:106:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0193  */
    /* JADX WARN: Code duplicated, block: B:109:0x0198  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:129:0x01df  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:140:0x0201 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0203  */
    /* JADX WARN: Code duplicated, block: B:143:0x0208  */
    /* JADX WARN: Code duplicated, block: B:145:0x023a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    /* JADX WARN: Code duplicated, block: B:176:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0108  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x011b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:78:0x012a  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x0141  */
    /* JADX WARN: Code duplicated, block: B:88:0x014e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0154  */
    /* JADX WARN: Code duplicated, block: B:91:0x0158  */
    /* JADX WARN: Code duplicated, block: B:94:0x0163  */
    /* JADX WARN: Code duplicated, block: B:96:0x0167  */
    /* JADX WARN: Code duplicated, block: B:98:0x0172  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.e eVar;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        Boolean bool;
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar;
        in.swiggy.android.listingkit.f fVar2;
        q qVar;
        u uVar;
        ObservableBoolean observableBoolean;
        String str2;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar;
        Float f2;
        HashMap map;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        int i4;
        boolean z6;
        boolean z7;
        String str3;
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.e eVar2;
        u uVar2;
        String str4;
        in.swiggy.android.listingkit.f fVar3;
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar2;
        HashMap map2;
        ObservableBoolean observableBoolean2;
        boolean z8;
        boolean z9;
        Boolean bool2;
        Boolean bool3;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar2;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar3;
        boolean z10;
        in.swiggy.android.mxn.grid.helpers.f fVar4;
        boolean z11;
        in.swiggy.android.mxn.grid.helpers.f fVar5;
        boolean z12;
        Float f3;
        long j7;
        long j8;
        boolean z13;
        long j9;
        boolean z14;
        int i5;
        int i6;
        q qVar2;
        in.swiggy.android.doeventdetail.usecases.a aVar4;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField;
        Boolean bool4;
        boolean zG;
        ObservableField observableField2;
        ObservableBoolean observableBoolean3;
        in.swiggy.android.mxn.grid.helpers.f fVar6;
        ObservableBoolean observableBoolean4;
        ObservableField observableField3;
        ObservableField observableField4;
        int i7;
        ObservableBoolean observableBoolean5;
        synchronized (this) {
            j2 = this.U;
            this.U = 0L;
        }
        in.swiggy.android.doeventdetail.viewmodels.b bVar3 = this.O;
        in.swiggy.android.doutils.viewmodels.a aVar5 = this.P;
        l lVar = this.Q;
        int i8 = 8;
        if ((655203 & j2) != 0) {
            if ((j2 & 589826) == 0) {
                str3 = null;
            } else {
                ObservableField observableField5 = bVar3 != null ? bVar3.R : null;
                R(1, observableField5);
                if (observableField5 != null) {
                    str3 = (String) observableField5.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 589824) == 0 || bVar3 == null) {
                j4 = 589889;
                j5 = 2097152;
                j6 = 606240;
                eVar2 = null;
                uVar2 = null;
                str4 = null;
                fVar3 = null;
                bVar2 = null;
                map2 = null;
            } else {
                j4 = 589889;
                uVar2 = new u(bVar3, i8);
                str4 = bVar3.W1;
                j5 = 2097152;
                fVar3 = bVar3.U;
                bVar2 = bVar3.G;
                if (bVar2 == null) {
                    Intrinsics.l("dineoutRdpFooterViewModel");
                    throw null;
                }
                j6 = 606240;
                map2 = bVar3.V;
                eVar2 = bVar3.H;
                if (eVar2 == null) {
                    Intrinsics.l("dineoutRdpFooterViewModelV2");
                    throw null;
                }
            }
            if ((j2 & 589856) != 0) {
                observableBoolean2 = bVar3 != null ? bVar3.o : null;
                R(5, observableBoolean2);
                z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j2 & 590080) != 0) {
                    if (bVar3 != null) {
                        observableBoolean5 = bVar3.f46727m;
                        i7 = 8;
                    } else {
                        i7 = 8;
                        observableBoolean5 = null;
                    }
                    R(i7, observableBoolean5);
                    z9 = observableBoolean5 != null ? observableBoolean5.b : false;
                    if ((j2 & 590336) == 0) {
                        bool2 = null;
                    } else {
                        if (bVar3 != null) {
                            observableField4 = bVar3.Y;
                        } else {
                            observableField4 = null;
                        }
                        R(9, observableField4);
                        if (observableField4 != null) {
                            bool2 = (Boolean) observableField4.e();
                        } else {
                            bool2 = null;
                        }
                    }
                    if ((j2 & 590848) != 0) {
                        if (bVar3 != null) {
                            observableField3 = bVar3.W;
                        } else {
                            observableField3 = null;
                        }
                        bool3 = bool2;
                        R(10, observableField3);
                        if (observableField3 != null) {
                            aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) observableField3.e();
                        }
                        if ((j2 & 591872) != 0) {
                            if (bVar3 != null) {
                                observableBoolean4 = bVar3.P;
                            } else {
                                observableBoolean4 = null;
                            }
                            aVar3 = aVar2;
                            R(11, observableBoolean4);
                            z10 = observableBoolean4 != null ? observableBoolean4.b : false;
                            if ((j2 & 593920) != 0) {
                                if (bVar3 != null) {
                                    observableBoolean3 = bVar3.A0;
                                    fVar6 = bVar3.Y1;
                                } else {
                                    observableBoolean3 = null;
                                    fVar6 = null;
                                }
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z11 = observableBoolean3.b;
                                    fVar4 = fVar6;
                                } else {
                                    fVar4 = fVar6;
                                }
                                if ((j2 & 598016) != 0) {
                                    fVar5 = fVar4;
                                    if (bVar3 != null) {
                                        observableField2 = (ObservableField) bVar3.v.getF87262a();
                                    } else {
                                        observableField2 = null;
                                    }
                                    z12 = z9;
                                    R(13, observableField2);
                                    if (observableField2 != null) {
                                        f3 = (Float) observableField2.e();
                                    }
                                    j7 = j2 & j6;
                                    f2 = f3;
                                    if (j7 != 0) {
                                        if (bVar3 != null) {
                                            observableField = bVar3.q;
                                        } else {
                                            observableField = null;
                                        }
                                        R(14, observableField);
                                        if (observableField != null) {
                                            bool4 = (Boolean) observableField.e();
                                        } else {
                                            bool4 = null;
                                        }
                                        zG = z.G(bool4);
                                        if (j7 != 0) {
                                            if (zG) {
                                                j2 |= j5;
                                            } else {
                                                j2 |= FileUtils.ONE_MB;
                                            }
                                        }
                                        long j10 = j2;
                                        z13 = zG;
                                        j8 = j10;
                                    } else {
                                        j8 = j2;
                                        z13 = false;
                                    }
                                    j9 = j8;
                                    if ((j8 & j4) != 0) {
                                        if (bVar3 != null) {
                                            aVar4 = bVar3.A;
                                        } else {
                                            aVar4 = null;
                                        }
                                        if (aVar4 != null) {
                                            observableInt2 = aVar4.f47059e;
                                            observableInt = aVar4.f47060f;
                                        } else {
                                            observableInt = null;
                                            observableInt2 = null;
                                        }
                                        z14 = z11;
                                        R(0, observableInt2);
                                        R(6, observableInt);
                                        if (observableInt2 != null) {
                                            i6 = observableInt2.b;
                                        } else {
                                            i6 = 0;
                                        }
                                        if (observableInt != null) {
                                            i5 = observableInt.b;
                                        } else {
                                            i5 = 0;
                                        }
                                    } else {
                                        z14 = z11;
                                        i5 = 0;
                                        i6 = 0;
                                    }
                                    if ((j9 & 622592) != 0) {
                                        if (bVar3 != null) {
                                            qVar2 = bVar3.Q;
                                        } else {
                                            qVar2 = null;
                                        }
                                        int i9 = i5;
                                        T(15, qVar2);
                                        str = str4;
                                        z2 = z14;
                                        u uVar3 = uVar2;
                                        qVar = qVar2;
                                        eVar = eVar2;
                                        fVar2 = fVar3;
                                        i2 = i6;
                                        fVar = fVar5;
                                        aVar = aVar3;
                                        z3 = z8;
                                        bool = bool3;
                                        observableBoolean = observableBoolean2;
                                        z = z12;
                                        z4 = z10;
                                        str2 = str3;
                                        bVar = bVar2;
                                        i3 = i9;
                                        HashMap map3 = map2;
                                        uVar = uVar3;
                                        map = map3;
                                        z5 = z13;
                                        j3 = j9;
                                    } else {
                                        int i10 = i5;
                                        eVar = eVar2;
                                        str = str4;
                                        fVar2 = fVar3;
                                        z2 = z14;
                                        i2 = i6;
                                        fVar = fVar5;
                                        aVar = aVar3;
                                        z3 = z8;
                                        bool = bool3;
                                        observableBoolean = observableBoolean2;
                                        z = z12;
                                        z4 = z10;
                                        str2 = str3;
                                        bVar = bVar2;
                                        i3 = i10;
                                        HashMap map4 = map2;
                                        uVar = uVar2;
                                        qVar = null;
                                        map = map4;
                                        z5 = z13;
                                        j3 = j9;
                                    }
                                } else {
                                    fVar5 = fVar4;
                                    z12 = z9;
                                }
                                f3 = null;
                                j7 = j2 & j6;
                                f2 = f3;
                                if (j7 != 0) {
                                    if (bVar3 != null) {
                                        observableField = bVar3.q;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        bool4 = (Boolean) observableField.e();
                                    } else {
                                        bool4 = null;
                                    }
                                    zG = z.G(bool4);
                                    if (j7 != 0) {
                                        if (zG) {
                                            j2 |= j5;
                                        } else {
                                            j2 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    long j11 = j2;
                                    z13 = zG;
                                    j8 = j11;
                                } else {
                                    j8 = j2;
                                    z13 = false;
                                }
                                j9 = j8;
                                if ((j8 & j4) != 0) {
                                    if (bVar3 != null) {
                                        aVar4 = bVar3.A;
                                    } else {
                                        aVar4 = null;
                                    }
                                    if (aVar4 != null) {
                                        observableInt2 = aVar4.f47059e;
                                        observableInt = aVar4.f47060f;
                                    } else {
                                        observableInt = null;
                                        observableInt2 = null;
                                    }
                                    z14 = z11;
                                    R(0, observableInt2);
                                    R(6, observableInt);
                                    if (observableInt2 != null) {
                                        i6 = observableInt2.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (observableInt != null) {
                                        i5 = observableInt.b;
                                    } else {
                                        i5 = 0;
                                    }
                                } else {
                                    z14 = z11;
                                    i5 = 0;
                                    i6 = 0;
                                }
                                if ((j9 & 622592) != 0) {
                                    if (bVar3 != null) {
                                        qVar2 = bVar3.Q;
                                    } else {
                                        qVar2 = null;
                                    }
                                    int i11 = i5;
                                    T(15, qVar2);
                                    str = str4;
                                    z2 = z14;
                                    u uVar4 = uVar2;
                                    qVar = qVar2;
                                    eVar = eVar2;
                                    fVar2 = fVar3;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i11;
                                    HashMap map5 = map2;
                                    uVar = uVar4;
                                    map = map5;
                                    z5 = z13;
                                    j3 = j9;
                                } else {
                                    int i12 = i5;
                                    eVar = eVar2;
                                    str = str4;
                                    fVar2 = fVar3;
                                    z2 = z14;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i12;
                                    HashMap map6 = map2;
                                    uVar = uVar2;
                                    qVar = null;
                                    map = map6;
                                    z5 = z13;
                                    j3 = j9;
                                }
                            } else {
                                z10 = z10;
                                fVar4 = null;
                            }
                            z11 = false;
                            if ((j2 & 598016) != 0) {
                                fVar5 = fVar4;
                                if (bVar3 != null) {
                                    observableField2 = (ObservableField) bVar3.v.getF87262a();
                                } else {
                                    observableField2 = null;
                                }
                                z12 = z9;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                    f3 = (Float) observableField2.e();
                                }
                                j7 = j2 & j6;
                                f2 = f3;
                                if (j7 != 0) {
                                    if (bVar3 != null) {
                                        observableField = bVar3.q;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        bool4 = (Boolean) observableField.e();
                                    } else {
                                        bool4 = null;
                                    }
                                    zG = z.G(bool4);
                                    if (j7 != 0) {
                                        if (zG) {
                                            j2 |= j5;
                                        } else {
                                            j2 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    long j12 = j2;
                                    z13 = zG;
                                    j8 = j12;
                                } else {
                                    j8 = j2;
                                    z13 = false;
                                }
                                j9 = j8;
                                if ((j8 & j4) != 0) {
                                    if (bVar3 != null) {
                                        aVar4 = bVar3.A;
                                    } else {
                                        aVar4 = null;
                                    }
                                    if (aVar4 != null) {
                                        observableInt2 = aVar4.f47059e;
                                        observableInt = aVar4.f47060f;
                                    } else {
                                        observableInt = null;
                                        observableInt2 = null;
                                    }
                                    z14 = z11;
                                    R(0, observableInt2);
                                    R(6, observableInt);
                                    if (observableInt2 != null) {
                                        i6 = observableInt2.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (observableInt != null) {
                                        i5 = observableInt.b;
                                    } else {
                                        i5 = 0;
                                    }
                                } else {
                                    z14 = z11;
                                    i5 = 0;
                                    i6 = 0;
                                }
                                if ((j9 & 622592) != 0) {
                                    if (bVar3 != null) {
                                        qVar2 = bVar3.Q;
                                    } else {
                                        qVar2 = null;
                                    }
                                    int i13 = i5;
                                    T(15, qVar2);
                                    str = str4;
                                    z2 = z14;
                                    u uVar5 = uVar2;
                                    qVar = qVar2;
                                    eVar = eVar2;
                                    fVar2 = fVar3;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i13;
                                    HashMap map7 = map2;
                                    uVar = uVar5;
                                    map = map7;
                                    z5 = z13;
                                    j3 = j9;
                                } else {
                                    int i14 = i5;
                                    eVar = eVar2;
                                    str = str4;
                                    fVar2 = fVar3;
                                    z2 = z14;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i14;
                                    HashMap map8 = map2;
                                    uVar = uVar2;
                                    qVar = null;
                                    map = map8;
                                    z5 = z13;
                                    j3 = j9;
                                }
                            } else {
                                fVar5 = fVar4;
                                z12 = z9;
                            }
                            f3 = null;
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j13 = j2;
                                z13 = zG;
                                j8 = j13;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i15 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar6 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i15;
                                HashMap map9 = map2;
                                uVar = uVar6;
                                map = map9;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i16 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i16;
                                HashMap map10 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map10;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            aVar3 = aVar2;
                        }
                        if ((j2 & 593920) != 0) {
                            if (bVar3 != null) {
                                observableBoolean3 = bVar3.A0;
                                fVar6 = bVar3.Y1;
                            } else {
                                observableBoolean3 = null;
                                fVar6 = null;
                            }
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z11 = observableBoolean3.b;
                                fVar4 = fVar6;
                            } else {
                                fVar4 = fVar6;
                            }
                            if ((j2 & 598016) != 0) {
                                fVar5 = fVar4;
                                if (bVar3 != null) {
                                    observableField2 = (ObservableField) bVar3.v.getF87262a();
                                } else {
                                    observableField2 = null;
                                }
                                z12 = z9;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                    f3 = (Float) observableField2.e();
                                }
                                j7 = j2 & j6;
                                f2 = f3;
                                if (j7 != 0) {
                                    if (bVar3 != null) {
                                        observableField = bVar3.q;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        bool4 = (Boolean) observableField.e();
                                    } else {
                                        bool4 = null;
                                    }
                                    zG = z.G(bool4);
                                    if (j7 != 0) {
                                        if (zG) {
                                            j2 |= j5;
                                        } else {
                                            j2 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    long j14 = j2;
                                    z13 = zG;
                                    j8 = j14;
                                } else {
                                    j8 = j2;
                                    z13 = false;
                                }
                                j9 = j8;
                                if ((j8 & j4) != 0) {
                                    if (bVar3 != null) {
                                        aVar4 = bVar3.A;
                                    } else {
                                        aVar4 = null;
                                    }
                                    if (aVar4 != null) {
                                        observableInt2 = aVar4.f47059e;
                                        observableInt = aVar4.f47060f;
                                    } else {
                                        observableInt = null;
                                        observableInt2 = null;
                                    }
                                    z14 = z11;
                                    R(0, observableInt2);
                                    R(6, observableInt);
                                    if (observableInt2 != null) {
                                        i6 = observableInt2.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (observableInt != null) {
                                        i5 = observableInt.b;
                                    } else {
                                        i5 = 0;
                                    }
                                } else {
                                    z14 = z11;
                                    i5 = 0;
                                    i6 = 0;
                                }
                                if ((j9 & 622592) != 0) {
                                    if (bVar3 != null) {
                                        qVar2 = bVar3.Q;
                                    } else {
                                        qVar2 = null;
                                    }
                                    int i17 = i5;
                                    T(15, qVar2);
                                    str = str4;
                                    z2 = z14;
                                    u uVar7 = uVar2;
                                    qVar = qVar2;
                                    eVar = eVar2;
                                    fVar2 = fVar3;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i17;
                                    HashMap map11 = map2;
                                    uVar = uVar7;
                                    map = map11;
                                    z5 = z13;
                                    j3 = j9;
                                } else {
                                    int i18 = i5;
                                    eVar = eVar2;
                                    str = str4;
                                    fVar2 = fVar3;
                                    z2 = z14;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i18;
                                    HashMap map12 = map2;
                                    uVar = uVar2;
                                    qVar = null;
                                    map = map12;
                                    z5 = z13;
                                    j3 = j9;
                                }
                            } else {
                                fVar5 = fVar4;
                                z12 = z9;
                            }
                            f3 = null;
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j15 = j2;
                                z13 = zG;
                                j8 = j15;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i19 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar8 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i19;
                                HashMap map13 = map2;
                                uVar = uVar8;
                                map = map13;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i110 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i110;
                                HashMap map14 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map14;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            z10 = z10;
                            fVar4 = null;
                        }
                        z11 = false;
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j16 = j2;
                                z13 = zG;
                                j8 = j16;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i111 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar9 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i111;
                                HashMap map15 = map2;
                                uVar = uVar9;
                                map = map15;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i112 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i112;
                                HashMap map16 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map16;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j17 = j2;
                            z13 = zG;
                            j8 = j17;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i113 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar10 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i113;
                            HashMap map17 = map2;
                            uVar = uVar10;
                            map = map17;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i114 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i114;
                            HashMap map18 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map18;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        bool3 = bool2;
                    }
                    aVar2 = null;
                    if ((j2 & 591872) != 0) {
                        if (bVar3 != null) {
                            observableBoolean4 = bVar3.P;
                        } else {
                            observableBoolean4 = null;
                        }
                        aVar3 = aVar2;
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j2 & 593920) != 0) {
                            if (bVar3 != null) {
                                observableBoolean3 = bVar3.A0;
                                fVar6 = bVar3.Y1;
                            } else {
                                observableBoolean3 = null;
                                fVar6 = null;
                            }
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z11 = observableBoolean3.b;
                                fVar4 = fVar6;
                            } else {
                                fVar4 = fVar6;
                            }
                            if ((j2 & 598016) != 0) {
                                fVar5 = fVar4;
                                if (bVar3 != null) {
                                    observableField2 = (ObservableField) bVar3.v.getF87262a();
                                } else {
                                    observableField2 = null;
                                }
                                z12 = z9;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                    f3 = (Float) observableField2.e();
                                }
                                j7 = j2 & j6;
                                f2 = f3;
                                if (j7 != 0) {
                                    if (bVar3 != null) {
                                        observableField = bVar3.q;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        bool4 = (Boolean) observableField.e();
                                    } else {
                                        bool4 = null;
                                    }
                                    zG = z.G(bool4);
                                    if (j7 != 0) {
                                        if (zG) {
                                            j2 |= j5;
                                        } else {
                                            j2 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    long j18 = j2;
                                    z13 = zG;
                                    j8 = j18;
                                } else {
                                    j8 = j2;
                                    z13 = false;
                                }
                                j9 = j8;
                                if ((j8 & j4) != 0) {
                                    if (bVar3 != null) {
                                        aVar4 = bVar3.A;
                                    } else {
                                        aVar4 = null;
                                    }
                                    if (aVar4 != null) {
                                        observableInt2 = aVar4.f47059e;
                                        observableInt = aVar4.f47060f;
                                    } else {
                                        observableInt = null;
                                        observableInt2 = null;
                                    }
                                    z14 = z11;
                                    R(0, observableInt2);
                                    R(6, observableInt);
                                    if (observableInt2 != null) {
                                        i6 = observableInt2.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (observableInt != null) {
                                        i5 = observableInt.b;
                                    } else {
                                        i5 = 0;
                                    }
                                } else {
                                    z14 = z11;
                                    i5 = 0;
                                    i6 = 0;
                                }
                                if ((j9 & 622592) != 0) {
                                    if (bVar3 != null) {
                                        qVar2 = bVar3.Q;
                                    } else {
                                        qVar2 = null;
                                    }
                                    int i115 = i5;
                                    T(15, qVar2);
                                    str = str4;
                                    z2 = z14;
                                    u uVar11 = uVar2;
                                    qVar = qVar2;
                                    eVar = eVar2;
                                    fVar2 = fVar3;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i115;
                                    HashMap map19 = map2;
                                    uVar = uVar11;
                                    map = map19;
                                    z5 = z13;
                                    j3 = j9;
                                } else {
                                    int i116 = i5;
                                    eVar = eVar2;
                                    str = str4;
                                    fVar2 = fVar3;
                                    z2 = z14;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i116;
                                    HashMap map110 = map2;
                                    uVar = uVar2;
                                    qVar = null;
                                    map = map110;
                                    z5 = z13;
                                    j3 = j9;
                                }
                            } else {
                                fVar5 = fVar4;
                                z12 = z9;
                            }
                            f3 = null;
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j19 = j2;
                                z13 = zG;
                                j8 = j19;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i117 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar12 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i117;
                                HashMap map111 = map2;
                                uVar = uVar12;
                                map = map111;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i118 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i118;
                                HashMap map112 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map112;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            z10 = z10;
                            fVar4 = null;
                        }
                        z11 = false;
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j110 = j2;
                                z13 = zG;
                                j8 = j110;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i119 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar13 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i119;
                                HashMap map113 = map2;
                                uVar = uVar13;
                                map = map113;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i1110 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i1110;
                                HashMap map114 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map114;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j111 = j2;
                            z13 = zG;
                            j8 = j111;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i1111 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar14 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111;
                            HashMap map115 = map2;
                            uVar = uVar14;
                            map = map115;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1112 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1112;
                            HashMap map116 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map116;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        aVar3 = aVar2;
                    }
                    if ((j2 & 593920) != 0) {
                        if (bVar3 != null) {
                            observableBoolean3 = bVar3.A0;
                            fVar6 = bVar3.Y1;
                        } else {
                            observableBoolean3 = null;
                            fVar6 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z11 = observableBoolean3.b;
                            fVar4 = fVar6;
                        } else {
                            fVar4 = fVar6;
                        }
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j112 = j2;
                                z13 = zG;
                                j8 = j112;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i1113 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar15 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i1113;
                                HashMap map117 = map2;
                                uVar = uVar15;
                                map = map117;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i1114 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i1114;
                                HashMap map118 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map118;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j113 = j2;
                            z13 = zG;
                            j8 = j113;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i1115 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar16 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1115;
                            HashMap map119 = map2;
                            uVar = uVar16;
                            map = map119;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1116 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1116;
                            HashMap map1110 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map1110;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        z10 = z10;
                        fVar4 = null;
                    }
                    z11 = false;
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j114 = j2;
                            z13 = zG;
                            j8 = j114;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i1117 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar17 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1117;
                            HashMap map1111 = map2;
                            uVar = uVar17;
                            map = map1111;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1118 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1118;
                            HashMap map1112 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map1112;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j115 = j2;
                        z13 = zG;
                        j8 = j115;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i1119 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar18 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1119;
                        HashMap map1113 = map2;
                        uVar = uVar18;
                        map = map1113;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i11110 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i11110;
                        HashMap map1114 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map1114;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    j2 = j2;
                }
                if ((j2 & 590336) == 0) {
                    bool2 = null;
                } else {
                    if (bVar3 != null) {
                        observableField4 = bVar3.Y;
                    } else {
                        observableField4 = null;
                    }
                    R(9, observableField4);
                    if (observableField4 != null) {
                        bool2 = (Boolean) observableField4.e();
                    } else {
                        bool2 = null;
                    }
                }
                if ((j2 & 590848) != 0) {
                    if (bVar3 != null) {
                        observableField3 = bVar3.W;
                    } else {
                        observableField3 = null;
                    }
                    bool3 = bool2;
                    R(10, observableField3);
                    if (observableField3 != null) {
                        aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) observableField3.e();
                    }
                    if ((j2 & 591872) != 0) {
                        if (bVar3 != null) {
                            observableBoolean4 = bVar3.P;
                        } else {
                            observableBoolean4 = null;
                        }
                        aVar3 = aVar2;
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j2 & 593920) != 0) {
                            if (bVar3 != null) {
                                observableBoolean3 = bVar3.A0;
                                fVar6 = bVar3.Y1;
                            } else {
                                observableBoolean3 = null;
                                fVar6 = null;
                            }
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z11 = observableBoolean3.b;
                                fVar4 = fVar6;
                            } else {
                                fVar4 = fVar6;
                            }
                            if ((j2 & 598016) != 0) {
                                fVar5 = fVar4;
                                if (bVar3 != null) {
                                    observableField2 = (ObservableField) bVar3.v.getF87262a();
                                } else {
                                    observableField2 = null;
                                }
                                z12 = z9;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                    f3 = (Float) observableField2.e();
                                }
                                j7 = j2 & j6;
                                f2 = f3;
                                if (j7 != 0) {
                                    if (bVar3 != null) {
                                        observableField = bVar3.q;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        bool4 = (Boolean) observableField.e();
                                    } else {
                                        bool4 = null;
                                    }
                                    zG = z.G(bool4);
                                    if (j7 != 0) {
                                        if (zG) {
                                            j2 |= j5;
                                        } else {
                                            j2 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    long j116 = j2;
                                    z13 = zG;
                                    j8 = j116;
                                } else {
                                    j8 = j2;
                                    z13 = false;
                                }
                                j9 = j8;
                                if ((j8 & j4) != 0) {
                                    if (bVar3 != null) {
                                        aVar4 = bVar3.A;
                                    } else {
                                        aVar4 = null;
                                    }
                                    if (aVar4 != null) {
                                        observableInt2 = aVar4.f47059e;
                                        observableInt = aVar4.f47060f;
                                    } else {
                                        observableInt = null;
                                        observableInt2 = null;
                                    }
                                    z14 = z11;
                                    R(0, observableInt2);
                                    R(6, observableInt);
                                    if (observableInt2 != null) {
                                        i6 = observableInt2.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (observableInt != null) {
                                        i5 = observableInt.b;
                                    } else {
                                        i5 = 0;
                                    }
                                } else {
                                    z14 = z11;
                                    i5 = 0;
                                    i6 = 0;
                                }
                                if ((j9 & 622592) != 0) {
                                    if (bVar3 != null) {
                                        qVar2 = bVar3.Q;
                                    } else {
                                        qVar2 = null;
                                    }
                                    int i11111 = i5;
                                    T(15, qVar2);
                                    str = str4;
                                    z2 = z14;
                                    u uVar19 = uVar2;
                                    qVar = qVar2;
                                    eVar = eVar2;
                                    fVar2 = fVar3;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i11111;
                                    HashMap map1115 = map2;
                                    uVar = uVar19;
                                    map = map1115;
                                    z5 = z13;
                                    j3 = j9;
                                } else {
                                    int i11112 = i5;
                                    eVar = eVar2;
                                    str = str4;
                                    fVar2 = fVar3;
                                    z2 = z14;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i11112;
                                    HashMap map1116 = map2;
                                    uVar = uVar2;
                                    qVar = null;
                                    map = map1116;
                                    z5 = z13;
                                    j3 = j9;
                                }
                            } else {
                                fVar5 = fVar4;
                                z12 = z9;
                            }
                            f3 = null;
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j117 = j2;
                                z13 = zG;
                                j8 = j117;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i11113 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar110 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11113;
                                HashMap map1117 = map2;
                                uVar = uVar110;
                                map = map1117;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i11114 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11114;
                                HashMap map1118 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map1118;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            z10 = z10;
                            fVar4 = null;
                        }
                        z11 = false;
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j118 = j2;
                                z13 = zG;
                                j8 = j118;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i11115 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar111 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11115;
                                HashMap map1119 = map2;
                                uVar = uVar111;
                                map = map1119;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i11116 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11116;
                                HashMap map11110 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map11110;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j119 = j2;
                            z13 = zG;
                            j8 = j119;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i11117 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar112 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i11117;
                            HashMap map11111 = map2;
                            uVar = uVar112;
                            map = map11111;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i11118 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i11118;
                            HashMap map11112 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map11112;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        aVar3 = aVar2;
                    }
                    if ((j2 & 593920) != 0) {
                        if (bVar3 != null) {
                            observableBoolean3 = bVar3.A0;
                            fVar6 = bVar3.Y1;
                        } else {
                            observableBoolean3 = null;
                            fVar6 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z11 = observableBoolean3.b;
                            fVar4 = fVar6;
                        } else {
                            fVar4 = fVar6;
                        }
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j1110 = j2;
                                z13 = zG;
                                j8 = j1110;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i11119 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar113 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11119;
                                HashMap map11113 = map2;
                                uVar = uVar113;
                                map = map11113;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i111110 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i111110;
                                HashMap map11114 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map11114;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j1111 = j2;
                            z13 = zG;
                            j8 = j1111;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i111111 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar114 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111111;
                            HashMap map11115 = map2;
                            uVar = uVar114;
                            map = map11115;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i111112 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111112;
                            HashMap map11116 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map11116;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        z10 = z10;
                        fVar4 = null;
                    }
                    z11 = false;
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j1112 = j2;
                            z13 = zG;
                            j8 = j1112;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i111113 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar115 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111113;
                            HashMap map11117 = map2;
                            uVar = uVar115;
                            map = map11117;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i111114 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111114;
                            HashMap map11118 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map11118;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j1113 = j2;
                        z13 = zG;
                        j8 = j1113;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i111115 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar116 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111115;
                        HashMap map11119 = map2;
                        uVar = uVar116;
                        map = map11119;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i111116 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111116;
                        HashMap map111110 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map111110;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    bool3 = bool2;
                }
                aVar2 = null;
                if ((j2 & 591872) != 0) {
                    if (bVar3 != null) {
                        observableBoolean4 = bVar3.P;
                    } else {
                        observableBoolean4 = null;
                    }
                    aVar3 = aVar2;
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j2 & 593920) != 0) {
                        if (bVar3 != null) {
                            observableBoolean3 = bVar3.A0;
                            fVar6 = bVar3.Y1;
                        } else {
                            observableBoolean3 = null;
                            fVar6 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z11 = observableBoolean3.b;
                            fVar4 = fVar6;
                        } else {
                            fVar4 = fVar6;
                        }
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j1114 = j2;
                                z13 = zG;
                                j8 = j1114;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i111117 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar117 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i111117;
                                HashMap map111111 = map2;
                                uVar = uVar117;
                                map = map111111;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i111118 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i111118;
                                HashMap map111112 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map111112;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j1115 = j2;
                            z13 = zG;
                            j8 = j1115;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i111119 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar118 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111119;
                            HashMap map111113 = map2;
                            uVar = uVar118;
                            map = map111113;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1111110 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111110;
                            HashMap map111114 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map111114;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        z10 = z10;
                        fVar4 = null;
                    }
                    z11 = false;
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j1116 = j2;
                            z13 = zG;
                            j8 = j1116;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i1111111 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar119 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111111;
                            HashMap map111115 = map2;
                            uVar = uVar119;
                            map = map111115;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1111112 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111112;
                            HashMap map111116 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map111116;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j1117 = j2;
                        z13 = zG;
                        j8 = j1117;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i1111113 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar1110 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111113;
                        HashMap map111117 = map2;
                        uVar = uVar1110;
                        map = map111117;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i1111114 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111114;
                        HashMap map111118 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map111118;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    aVar3 = aVar2;
                }
                if ((j2 & 593920) != 0) {
                    if (bVar3 != null) {
                        observableBoolean3 = bVar3.A0;
                        fVar6 = bVar3.Y1;
                    } else {
                        observableBoolean3 = null;
                        fVar6 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z11 = observableBoolean3.b;
                        fVar4 = fVar6;
                    } else {
                        fVar4 = fVar6;
                    }
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j1118 = j2;
                            z13 = zG;
                            j8 = j1118;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i1111115 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar1111 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111115;
                            HashMap map111119 = map2;
                            uVar = uVar1111;
                            map = map111119;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1111116 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111116;
                            HashMap map1111110 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map1111110;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j1119 = j2;
                        z13 = zG;
                        j8 = j1119;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i1111117 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar1112 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111117;
                        HashMap map1111111 = map2;
                        uVar = uVar1112;
                        map = map1111111;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i1111118 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111118;
                        HashMap map1111112 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map1111112;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    z10 = z10;
                    fVar4 = null;
                }
                z11 = false;
                if ((j2 & 598016) != 0) {
                    fVar5 = fVar4;
                    if (bVar3 != null) {
                        observableField2 = (ObservableField) bVar3.v.getF87262a();
                    } else {
                        observableField2 = null;
                    }
                    z12 = z9;
                    R(13, observableField2);
                    if (observableField2 != null) {
                        f3 = (Float) observableField2.e();
                    }
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j11110 = j2;
                        z13 = zG;
                        j8 = j11110;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i1111119 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar1113 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111119;
                        HashMap map1111113 = map2;
                        uVar = uVar1113;
                        map = map1111113;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i11111110 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i11111110;
                        HashMap map1111114 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map1111114;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    fVar5 = fVar4;
                    z12 = z9;
                }
                f3 = null;
                j7 = j2 & j6;
                f2 = f3;
                if (j7 != 0) {
                    if (bVar3 != null) {
                        observableField = bVar3.q;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        bool4 = (Boolean) observableField.e();
                    } else {
                        bool4 = null;
                    }
                    zG = z.G(bool4);
                    if (j7 != 0) {
                        if (zG) {
                            j2 |= j5;
                        } else {
                            j2 |= FileUtils.ONE_MB;
                        }
                    }
                    long j11111 = j2;
                    z13 = zG;
                    j8 = j11111;
                } else {
                    j8 = j2;
                    z13 = false;
                }
                j9 = j8;
                if ((j8 & j4) != 0) {
                    if (bVar3 != null) {
                        aVar4 = bVar3.A;
                    } else {
                        aVar4 = null;
                    }
                    if (aVar4 != null) {
                        observableInt2 = aVar4.f47059e;
                        observableInt = aVar4.f47060f;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    z14 = z11;
                    R(0, observableInt2);
                    R(6, observableInt);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    } else {
                        i5 = 0;
                    }
                } else {
                    z14 = z11;
                    i5 = 0;
                    i6 = 0;
                }
                if ((j9 & 622592) != 0) {
                    if (bVar3 != null) {
                        qVar2 = bVar3.Q;
                    } else {
                        qVar2 = null;
                    }
                    int i11111111 = i5;
                    T(15, qVar2);
                    str = str4;
                    z2 = z14;
                    u uVar1114 = uVar2;
                    qVar = qVar2;
                    eVar = eVar2;
                    fVar2 = fVar3;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i11111111;
                    HashMap map1111115 = map2;
                    uVar = uVar1114;
                    map = map1111115;
                    z5 = z13;
                    j3 = j9;
                } else {
                    int i11111112 = i5;
                    eVar = eVar2;
                    str = str4;
                    fVar2 = fVar3;
                    z2 = z14;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i11111112;
                    HashMap map1111116 = map2;
                    uVar = uVar2;
                    qVar = null;
                    map = map1111116;
                    z5 = z13;
                    j3 = j9;
                }
            } else {
                observableBoolean2 = null;
            }
            if ((j2 & 590080) != 0) {
                if (bVar3 != null) {
                    observableBoolean5 = bVar3.f46727m;
                    i7 = 8;
                } else {
                    i7 = 8;
                    observableBoolean5 = null;
                }
                R(i7, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j2 & 590336) == 0) {
                    bool2 = null;
                } else {
                    if (bVar3 != null) {
                        observableField4 = bVar3.Y;
                    } else {
                        observableField4 = null;
                    }
                    R(9, observableField4);
                    if (observableField4 != null) {
                        bool2 = (Boolean) observableField4.e();
                    } else {
                        bool2 = null;
                    }
                }
                if ((j2 & 590848) != 0) {
                    if (bVar3 != null) {
                        observableField3 = bVar3.W;
                    } else {
                        observableField3 = null;
                    }
                    bool3 = bool2;
                    R(10, observableField3);
                    if (observableField3 != null) {
                        aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) observableField3.e();
                    }
                    if ((j2 & 591872) != 0) {
                        if (bVar3 != null) {
                            observableBoolean4 = bVar3.P;
                        } else {
                            observableBoolean4 = null;
                        }
                        aVar3 = aVar2;
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j2 & 593920) != 0) {
                            if (bVar3 != null) {
                                observableBoolean3 = bVar3.A0;
                                fVar6 = bVar3.Y1;
                            } else {
                                observableBoolean3 = null;
                                fVar6 = null;
                            }
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z11 = observableBoolean3.b;
                                fVar4 = fVar6;
                            } else {
                                fVar4 = fVar6;
                            }
                            if ((j2 & 598016) != 0) {
                                fVar5 = fVar4;
                                if (bVar3 != null) {
                                    observableField2 = (ObservableField) bVar3.v.getF87262a();
                                } else {
                                    observableField2 = null;
                                }
                                z12 = z9;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                    f3 = (Float) observableField2.e();
                                }
                                j7 = j2 & j6;
                                f2 = f3;
                                if (j7 != 0) {
                                    if (bVar3 != null) {
                                        observableField = bVar3.q;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        bool4 = (Boolean) observableField.e();
                                    } else {
                                        bool4 = null;
                                    }
                                    zG = z.G(bool4);
                                    if (j7 != 0) {
                                        if (zG) {
                                            j2 |= j5;
                                        } else {
                                            j2 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    long j11112 = j2;
                                    z13 = zG;
                                    j8 = j11112;
                                } else {
                                    j8 = j2;
                                    z13 = false;
                                }
                                j9 = j8;
                                if ((j8 & j4) != 0) {
                                    if (bVar3 != null) {
                                        aVar4 = bVar3.A;
                                    } else {
                                        aVar4 = null;
                                    }
                                    if (aVar4 != null) {
                                        observableInt2 = aVar4.f47059e;
                                        observableInt = aVar4.f47060f;
                                    } else {
                                        observableInt = null;
                                        observableInt2 = null;
                                    }
                                    z14 = z11;
                                    R(0, observableInt2);
                                    R(6, observableInt);
                                    if (observableInt2 != null) {
                                        i6 = observableInt2.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (observableInt != null) {
                                        i5 = observableInt.b;
                                    } else {
                                        i5 = 0;
                                    }
                                } else {
                                    z14 = z11;
                                    i5 = 0;
                                    i6 = 0;
                                }
                                if ((j9 & 622592) != 0) {
                                    if (bVar3 != null) {
                                        qVar2 = bVar3.Q;
                                    } else {
                                        qVar2 = null;
                                    }
                                    int i11111113 = i5;
                                    T(15, qVar2);
                                    str = str4;
                                    z2 = z14;
                                    u uVar1115 = uVar2;
                                    qVar = qVar2;
                                    eVar = eVar2;
                                    fVar2 = fVar3;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i11111113;
                                    HashMap map1111117 = map2;
                                    uVar = uVar1115;
                                    map = map1111117;
                                    z5 = z13;
                                    j3 = j9;
                                } else {
                                    int i11111114 = i5;
                                    eVar = eVar2;
                                    str = str4;
                                    fVar2 = fVar3;
                                    z2 = z14;
                                    i2 = i6;
                                    fVar = fVar5;
                                    aVar = aVar3;
                                    z3 = z8;
                                    bool = bool3;
                                    observableBoolean = observableBoolean2;
                                    z = z12;
                                    z4 = z10;
                                    str2 = str3;
                                    bVar = bVar2;
                                    i3 = i11111114;
                                    HashMap map1111118 = map2;
                                    uVar = uVar2;
                                    qVar = null;
                                    map = map1111118;
                                    z5 = z13;
                                    j3 = j9;
                                }
                            } else {
                                fVar5 = fVar4;
                                z12 = z9;
                            }
                            f3 = null;
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j11113 = j2;
                                z13 = zG;
                                j8 = j11113;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i11111115 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar1116 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11111115;
                                HashMap map1111119 = map2;
                                uVar = uVar1116;
                                map = map1111119;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i11111116 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11111116;
                                HashMap map11111110 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map11111110;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            z10 = z10;
                            fVar4 = null;
                        }
                        z11 = false;
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j11114 = j2;
                                z13 = zG;
                                j8 = j11114;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i11111117 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar1117 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11111117;
                                HashMap map11111111 = map2;
                                uVar = uVar1117;
                                map = map11111111;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i11111118 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11111118;
                                HashMap map11111112 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map11111112;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j11115 = j2;
                            z13 = zG;
                            j8 = j11115;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i11111119 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar1118 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i11111119;
                            HashMap map11111113 = map2;
                            uVar = uVar1118;
                            map = map11111113;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i111111110 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111111110;
                            HashMap map11111114 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map11111114;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        aVar3 = aVar2;
                    }
                    if ((j2 & 593920) != 0) {
                        if (bVar3 != null) {
                            observableBoolean3 = bVar3.A0;
                            fVar6 = bVar3.Y1;
                        } else {
                            observableBoolean3 = null;
                            fVar6 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z11 = observableBoolean3.b;
                            fVar4 = fVar6;
                        } else {
                            fVar4 = fVar6;
                        }
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j11116 = j2;
                                z13 = zG;
                                j8 = j11116;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i111111111 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar1119 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i111111111;
                                HashMap map11111115 = map2;
                                uVar = uVar1119;
                                map = map11111115;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i111111112 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i111111112;
                                HashMap map11111116 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map11111116;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j11117 = j2;
                            z13 = zG;
                            j8 = j11117;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i111111113 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar11110 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111111113;
                            HashMap map11111117 = map2;
                            uVar = uVar11110;
                            map = map11111117;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i111111114 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111111114;
                            HashMap map11111118 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map11111118;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        z10 = z10;
                        fVar4 = null;
                    }
                    z11 = false;
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j11118 = j2;
                            z13 = zG;
                            j8 = j11118;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i111111115 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar11111 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111111115;
                            HashMap map11111119 = map2;
                            uVar = uVar11111;
                            map = map11111119;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i111111116 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111111116;
                            HashMap map111111110 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map111111110;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j11119 = j2;
                        z13 = zG;
                        j8 = j11119;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i111111117 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar11112 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111111117;
                        HashMap map111111111 = map2;
                        uVar = uVar11112;
                        map = map111111111;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i111111118 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111111118;
                        HashMap map111111112 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map111111112;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    bool3 = bool2;
                }
                aVar2 = null;
                if ((j2 & 591872) != 0) {
                    if (bVar3 != null) {
                        observableBoolean4 = bVar3.P;
                    } else {
                        observableBoolean4 = null;
                    }
                    aVar3 = aVar2;
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j2 & 593920) != 0) {
                        if (bVar3 != null) {
                            observableBoolean3 = bVar3.A0;
                            fVar6 = bVar3.Y1;
                        } else {
                            observableBoolean3 = null;
                            fVar6 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z11 = observableBoolean3.b;
                            fVar4 = fVar6;
                        } else {
                            fVar4 = fVar6;
                        }
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j111110 = j2;
                                z13 = zG;
                                j8 = j111110;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i111111119 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar11113 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i111111119;
                                HashMap map111111113 = map2;
                                uVar = uVar11113;
                                map = map111111113;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i1111111110 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i1111111110;
                                HashMap map111111114 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map111111114;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j111111 = j2;
                            z13 = zG;
                            j8 = j111111;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i1111111111 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar11114 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111111111;
                            HashMap map111111115 = map2;
                            uVar = uVar11114;
                            map = map111111115;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1111111112 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111111112;
                            HashMap map111111116 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map111111116;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        z10 = z10;
                        fVar4 = null;
                    }
                    z11 = false;
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j111112 = j2;
                            z13 = zG;
                            j8 = j111112;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i1111111113 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar11115 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111111113;
                            HashMap map111111117 = map2;
                            uVar = uVar11115;
                            map = map111111117;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1111111114 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111111114;
                            HashMap map111111118 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map111111118;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j111113 = j2;
                        z13 = zG;
                        j8 = j111113;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i1111111115 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar11116 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111111115;
                        HashMap map111111119 = map2;
                        uVar = uVar11116;
                        map = map111111119;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i1111111116 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111111116;
                        HashMap map1111111110 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map1111111110;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    aVar3 = aVar2;
                }
                if ((j2 & 593920) != 0) {
                    if (bVar3 != null) {
                        observableBoolean3 = bVar3.A0;
                        fVar6 = bVar3.Y1;
                    } else {
                        observableBoolean3 = null;
                        fVar6 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z11 = observableBoolean3.b;
                        fVar4 = fVar6;
                    } else {
                        fVar4 = fVar6;
                    }
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j111114 = j2;
                            z13 = zG;
                            j8 = j111114;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i1111111117 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar11117 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111111117;
                            HashMap map1111111111 = map2;
                            uVar = uVar11117;
                            map = map1111111111;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1111111118 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111111118;
                            HashMap map1111111112 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map1111111112;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j111115 = j2;
                        z13 = zG;
                        j8 = j111115;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i1111111119 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar11118 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111111119;
                        HashMap map1111111113 = map2;
                        uVar = uVar11118;
                        map = map1111111113;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i11111111110 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i11111111110;
                        HashMap map1111111114 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map1111111114;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    z10 = z10;
                    fVar4 = null;
                }
                z11 = false;
                if ((j2 & 598016) != 0) {
                    fVar5 = fVar4;
                    if (bVar3 != null) {
                        observableField2 = (ObservableField) bVar3.v.getF87262a();
                    } else {
                        observableField2 = null;
                    }
                    z12 = z9;
                    R(13, observableField2);
                    if (observableField2 != null) {
                        f3 = (Float) observableField2.e();
                    }
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j111116 = j2;
                        z13 = zG;
                        j8 = j111116;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i11111111111 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar11119 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i11111111111;
                        HashMap map1111111115 = map2;
                        uVar = uVar11119;
                        map = map1111111115;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i11111111112 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i11111111112;
                        HashMap map1111111116 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map1111111116;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    fVar5 = fVar4;
                    z12 = z9;
                }
                f3 = null;
                j7 = j2 & j6;
                f2 = f3;
                if (j7 != 0) {
                    if (bVar3 != null) {
                        observableField = bVar3.q;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        bool4 = (Boolean) observableField.e();
                    } else {
                        bool4 = null;
                    }
                    zG = z.G(bool4);
                    if (j7 != 0) {
                        if (zG) {
                            j2 |= j5;
                        } else {
                            j2 |= FileUtils.ONE_MB;
                        }
                    }
                    long j111117 = j2;
                    z13 = zG;
                    j8 = j111117;
                } else {
                    j8 = j2;
                    z13 = false;
                }
                j9 = j8;
                if ((j8 & j4) != 0) {
                    if (bVar3 != null) {
                        aVar4 = bVar3.A;
                    } else {
                        aVar4 = null;
                    }
                    if (aVar4 != null) {
                        observableInt2 = aVar4.f47059e;
                        observableInt = aVar4.f47060f;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    z14 = z11;
                    R(0, observableInt2);
                    R(6, observableInt);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    } else {
                        i5 = 0;
                    }
                } else {
                    z14 = z11;
                    i5 = 0;
                    i6 = 0;
                }
                if ((j9 & 622592) != 0) {
                    if (bVar3 != null) {
                        qVar2 = bVar3.Q;
                    } else {
                        qVar2 = null;
                    }
                    int i11111111113 = i5;
                    T(15, qVar2);
                    str = str4;
                    z2 = z14;
                    u uVar111110 = uVar2;
                    qVar = qVar2;
                    eVar = eVar2;
                    fVar2 = fVar3;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i11111111113;
                    HashMap map1111111117 = map2;
                    uVar = uVar111110;
                    map = map1111111117;
                    z5 = z13;
                    j3 = j9;
                } else {
                    int i11111111114 = i5;
                    eVar = eVar2;
                    str = str4;
                    fVar2 = fVar3;
                    z2 = z14;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i11111111114;
                    HashMap map1111111118 = map2;
                    uVar = uVar2;
                    qVar = null;
                    map = map1111111118;
                    z5 = z13;
                    j3 = j9;
                }
            } else {
                j2 = j2;
            }
            if ((j2 & 590336) == 0) {
                bool2 = null;
            } else {
                if (bVar3 != null) {
                    observableField4 = bVar3.Y;
                } else {
                    observableField4 = null;
                }
                R(9, observableField4);
                if (observableField4 != null) {
                    bool2 = (Boolean) observableField4.e();
                } else {
                    bool2 = null;
                }
            }
            if ((j2 & 590848) != 0) {
                if (bVar3 != null) {
                    observableField3 = bVar3.W;
                } else {
                    observableField3 = null;
                }
                bool3 = bool2;
                R(10, observableField3);
                if (observableField3 != null) {
                    aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) observableField3.e();
                }
                if ((j2 & 591872) != 0) {
                    if (bVar3 != null) {
                        observableBoolean4 = bVar3.P;
                    } else {
                        observableBoolean4 = null;
                    }
                    aVar3 = aVar2;
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j2 & 593920) != 0) {
                        if (bVar3 != null) {
                            observableBoolean3 = bVar3.A0;
                            fVar6 = bVar3.Y1;
                        } else {
                            observableBoolean3 = null;
                            fVar6 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z11 = observableBoolean3.b;
                            fVar4 = fVar6;
                        } else {
                            fVar4 = fVar6;
                        }
                        if ((j2 & 598016) != 0) {
                            fVar5 = fVar4;
                            if (bVar3 != null) {
                                observableField2 = (ObservableField) bVar3.v.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            z12 = z9;
                            R(13, observableField2);
                            if (observableField2 != null) {
                                f3 = (Float) observableField2.e();
                            }
                            j7 = j2 & j6;
                            f2 = f3;
                            if (j7 != 0) {
                                if (bVar3 != null) {
                                    observableField = bVar3.q;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    bool4 = (Boolean) observableField.e();
                                } else {
                                    bool4 = null;
                                }
                                zG = z.G(bool4);
                                if (j7 != 0) {
                                    if (zG) {
                                        j2 |= j5;
                                    } else {
                                        j2 |= FileUtils.ONE_MB;
                                    }
                                }
                                long j111118 = j2;
                                z13 = zG;
                                j8 = j111118;
                            } else {
                                j8 = j2;
                                z13 = false;
                            }
                            j9 = j8;
                            if ((j8 & j4) != 0) {
                                if (bVar3 != null) {
                                    aVar4 = bVar3.A;
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    observableInt2 = aVar4.f47059e;
                                    observableInt = aVar4.f47060f;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                z14 = z11;
                                R(0, observableInt2);
                                R(6, observableInt);
                                if (observableInt2 != null) {
                                    i6 = observableInt2.b;
                                } else {
                                    i6 = 0;
                                }
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                } else {
                                    i5 = 0;
                                }
                            } else {
                                z14 = z11;
                                i5 = 0;
                                i6 = 0;
                            }
                            if ((j9 & 622592) != 0) {
                                if (bVar3 != null) {
                                    qVar2 = bVar3.Q;
                                } else {
                                    qVar2 = null;
                                }
                                int i11111111115 = i5;
                                T(15, qVar2);
                                str = str4;
                                z2 = z14;
                                u uVar111111 = uVar2;
                                qVar = qVar2;
                                eVar = eVar2;
                                fVar2 = fVar3;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11111111115;
                                HashMap map1111111119 = map2;
                                uVar = uVar111111;
                                map = map1111111119;
                                z5 = z13;
                                j3 = j9;
                            } else {
                                int i11111111116 = i5;
                                eVar = eVar2;
                                str = str4;
                                fVar2 = fVar3;
                                z2 = z14;
                                i2 = i6;
                                fVar = fVar5;
                                aVar = aVar3;
                                z3 = z8;
                                bool = bool3;
                                observableBoolean = observableBoolean2;
                                z = z12;
                                z4 = z10;
                                str2 = str3;
                                bVar = bVar2;
                                i3 = i11111111116;
                                HashMap map11111111110 = map2;
                                uVar = uVar2;
                                qVar = null;
                                map = map11111111110;
                                z5 = z13;
                                j3 = j9;
                            }
                        } else {
                            fVar5 = fVar4;
                            z12 = z9;
                        }
                        f3 = null;
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j111119 = j2;
                            z13 = zG;
                            j8 = j111119;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i11111111117 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar111112 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i11111111117;
                            HashMap map11111111111 = map2;
                            uVar = uVar111112;
                            map = map11111111111;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i11111111118 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i11111111118;
                            HashMap map11111111112 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map11111111112;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        z10 = z10;
                        fVar4 = null;
                    }
                    z11 = false;
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j1111110 = j2;
                            z13 = zG;
                            j8 = j1111110;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i11111111119 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar111113 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i11111111119;
                            HashMap map11111111113 = map2;
                            uVar = uVar111113;
                            map = map11111111113;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i111111111110 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111111111110;
                            HashMap map11111111114 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map11111111114;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j1111111 = j2;
                        z13 = zG;
                        j8 = j1111111;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i111111111111 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar111114 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111111111111;
                        HashMap map11111111115 = map2;
                        uVar = uVar111114;
                        map = map11111111115;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i111111111112 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111111111112;
                        HashMap map11111111116 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map11111111116;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    aVar3 = aVar2;
                }
                if ((j2 & 593920) != 0) {
                    if (bVar3 != null) {
                        observableBoolean3 = bVar3.A0;
                        fVar6 = bVar3.Y1;
                    } else {
                        observableBoolean3 = null;
                        fVar6 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z11 = observableBoolean3.b;
                        fVar4 = fVar6;
                    } else {
                        fVar4 = fVar6;
                    }
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j1111112 = j2;
                            z13 = zG;
                            j8 = j1111112;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i111111111113 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar111115 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111111111113;
                            HashMap map11111111117 = map2;
                            uVar = uVar111115;
                            map = map11111111117;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i111111111114 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i111111111114;
                            HashMap map11111111118 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map11111111118;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j1111113 = j2;
                        z13 = zG;
                        j8 = j1111113;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i111111111115 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar111116 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111111111115;
                        HashMap map11111111119 = map2;
                        uVar = uVar111116;
                        map = map11111111119;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i111111111116 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111111111116;
                        HashMap map111111111110 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map111111111110;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    z10 = z10;
                    fVar4 = null;
                }
                z11 = false;
                if ((j2 & 598016) != 0) {
                    fVar5 = fVar4;
                    if (bVar3 != null) {
                        observableField2 = (ObservableField) bVar3.v.getF87262a();
                    } else {
                        observableField2 = null;
                    }
                    z12 = z9;
                    R(13, observableField2);
                    if (observableField2 != null) {
                        f3 = (Float) observableField2.e();
                    }
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j1111114 = j2;
                        z13 = zG;
                        j8 = j1111114;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i111111111117 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar111117 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111111111117;
                        HashMap map111111111111 = map2;
                        uVar = uVar111117;
                        map = map111111111111;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i111111111118 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i111111111118;
                        HashMap map111111111112 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map111111111112;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    fVar5 = fVar4;
                    z12 = z9;
                }
                f3 = null;
                j7 = j2 & j6;
                f2 = f3;
                if (j7 != 0) {
                    if (bVar3 != null) {
                        observableField = bVar3.q;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        bool4 = (Boolean) observableField.e();
                    } else {
                        bool4 = null;
                    }
                    zG = z.G(bool4);
                    if (j7 != 0) {
                        if (zG) {
                            j2 |= j5;
                        } else {
                            j2 |= FileUtils.ONE_MB;
                        }
                    }
                    long j1111115 = j2;
                    z13 = zG;
                    j8 = j1111115;
                } else {
                    j8 = j2;
                    z13 = false;
                }
                j9 = j8;
                if ((j8 & j4) != 0) {
                    if (bVar3 != null) {
                        aVar4 = bVar3.A;
                    } else {
                        aVar4 = null;
                    }
                    if (aVar4 != null) {
                        observableInt2 = aVar4.f47059e;
                        observableInt = aVar4.f47060f;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    z14 = z11;
                    R(0, observableInt2);
                    R(6, observableInt);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    } else {
                        i5 = 0;
                    }
                } else {
                    z14 = z11;
                    i5 = 0;
                    i6 = 0;
                }
                if ((j9 & 622592) != 0) {
                    if (bVar3 != null) {
                        qVar2 = bVar3.Q;
                    } else {
                        qVar2 = null;
                    }
                    int i111111111119 = i5;
                    T(15, qVar2);
                    str = str4;
                    z2 = z14;
                    u uVar111118 = uVar2;
                    qVar = qVar2;
                    eVar = eVar2;
                    fVar2 = fVar3;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i111111111119;
                    HashMap map111111111113 = map2;
                    uVar = uVar111118;
                    map = map111111111113;
                    z5 = z13;
                    j3 = j9;
                } else {
                    int i1111111111110 = i5;
                    eVar = eVar2;
                    str = str4;
                    fVar2 = fVar3;
                    z2 = z14;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i1111111111110;
                    HashMap map111111111114 = map2;
                    uVar = uVar2;
                    qVar = null;
                    map = map111111111114;
                    z5 = z13;
                    j3 = j9;
                }
            } else {
                bool3 = bool2;
            }
            aVar2 = null;
            if ((j2 & 591872) != 0) {
                if (bVar3 != null) {
                    observableBoolean4 = bVar3.P;
                } else {
                    observableBoolean4 = null;
                }
                aVar3 = aVar2;
                R(11, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                if ((j2 & 593920) != 0) {
                    if (bVar3 != null) {
                        observableBoolean3 = bVar3.A0;
                        fVar6 = bVar3.Y1;
                    } else {
                        observableBoolean3 = null;
                        fVar6 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z11 = observableBoolean3.b;
                        fVar4 = fVar6;
                    } else {
                        fVar4 = fVar6;
                    }
                    if ((j2 & 598016) != 0) {
                        fVar5 = fVar4;
                        if (bVar3 != null) {
                            observableField2 = (ObservableField) bVar3.v.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        z12 = z9;
                        R(13, observableField2);
                        if (observableField2 != null) {
                            f3 = (Float) observableField2.e();
                        }
                        j7 = j2 & j6;
                        f2 = f3;
                        if (j7 != 0) {
                            if (bVar3 != null) {
                                observableField = bVar3.q;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                bool4 = (Boolean) observableField.e();
                            } else {
                                bool4 = null;
                            }
                            zG = z.G(bool4);
                            if (j7 != 0) {
                                if (zG) {
                                    j2 |= j5;
                                } else {
                                    j2 |= FileUtils.ONE_MB;
                                }
                            }
                            long j1111116 = j2;
                            z13 = zG;
                            j8 = j1111116;
                        } else {
                            j8 = j2;
                            z13 = false;
                        }
                        j9 = j8;
                        if ((j8 & j4) != 0) {
                            if (bVar3 != null) {
                                aVar4 = bVar3.A;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                observableInt2 = aVar4.f47059e;
                                observableInt = aVar4.f47060f;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            z14 = z11;
                            R(0, observableInt2);
                            R(6, observableInt);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                            if (observableInt != null) {
                                i5 = observableInt.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            z14 = z11;
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((j9 & 622592) != 0) {
                            if (bVar3 != null) {
                                qVar2 = bVar3.Q;
                            } else {
                                qVar2 = null;
                            }
                            int i1111111111111 = i5;
                            T(15, qVar2);
                            str = str4;
                            z2 = z14;
                            u uVar111119 = uVar2;
                            qVar = qVar2;
                            eVar = eVar2;
                            fVar2 = fVar3;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111111111111;
                            HashMap map111111111115 = map2;
                            uVar = uVar111119;
                            map = map111111111115;
                            z5 = z13;
                            j3 = j9;
                        } else {
                            int i1111111111112 = i5;
                            eVar = eVar2;
                            str = str4;
                            fVar2 = fVar3;
                            z2 = z14;
                            i2 = i6;
                            fVar = fVar5;
                            aVar = aVar3;
                            z3 = z8;
                            bool = bool3;
                            observableBoolean = observableBoolean2;
                            z = z12;
                            z4 = z10;
                            str2 = str3;
                            bVar = bVar2;
                            i3 = i1111111111112;
                            HashMap map111111111116 = map2;
                            uVar = uVar2;
                            qVar = null;
                            map = map111111111116;
                            z5 = z13;
                            j3 = j9;
                        }
                    } else {
                        fVar5 = fVar4;
                        z12 = z9;
                    }
                    f3 = null;
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j1111117 = j2;
                        z13 = zG;
                        j8 = j1111117;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i1111111111113 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar1111110 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111111111113;
                        HashMap map111111111117 = map2;
                        uVar = uVar1111110;
                        map = map111111111117;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i1111111111114 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111111111114;
                        HashMap map111111111118 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map111111111118;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    z10 = z10;
                    fVar4 = null;
                }
                z11 = false;
                if ((j2 & 598016) != 0) {
                    fVar5 = fVar4;
                    if (bVar3 != null) {
                        observableField2 = (ObservableField) bVar3.v.getF87262a();
                    } else {
                        observableField2 = null;
                    }
                    z12 = z9;
                    R(13, observableField2);
                    if (observableField2 != null) {
                        f3 = (Float) observableField2.e();
                    }
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j1111118 = j2;
                        z13 = zG;
                        j8 = j1111118;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i1111111111115 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar1111111 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111111111115;
                        HashMap map111111111119 = map2;
                        uVar = uVar1111111;
                        map = map111111111119;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i1111111111116 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111111111116;
                        HashMap map1111111111110 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map1111111111110;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    fVar5 = fVar4;
                    z12 = z9;
                }
                f3 = null;
                j7 = j2 & j6;
                f2 = f3;
                if (j7 != 0) {
                    if (bVar3 != null) {
                        observableField = bVar3.q;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        bool4 = (Boolean) observableField.e();
                    } else {
                        bool4 = null;
                    }
                    zG = z.G(bool4);
                    if (j7 != 0) {
                        if (zG) {
                            j2 |= j5;
                        } else {
                            j2 |= FileUtils.ONE_MB;
                        }
                    }
                    long j1111119 = j2;
                    z13 = zG;
                    j8 = j1111119;
                } else {
                    j8 = j2;
                    z13 = false;
                }
                j9 = j8;
                if ((j8 & j4) != 0) {
                    if (bVar3 != null) {
                        aVar4 = bVar3.A;
                    } else {
                        aVar4 = null;
                    }
                    if (aVar4 != null) {
                        observableInt2 = aVar4.f47059e;
                        observableInt = aVar4.f47060f;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    z14 = z11;
                    R(0, observableInt2);
                    R(6, observableInt);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    } else {
                        i5 = 0;
                    }
                } else {
                    z14 = z11;
                    i5 = 0;
                    i6 = 0;
                }
                if ((j9 & 622592) != 0) {
                    if (bVar3 != null) {
                        qVar2 = bVar3.Q;
                    } else {
                        qVar2 = null;
                    }
                    int i1111111111117 = i5;
                    T(15, qVar2);
                    str = str4;
                    z2 = z14;
                    u uVar1111112 = uVar2;
                    qVar = qVar2;
                    eVar = eVar2;
                    fVar2 = fVar3;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i1111111111117;
                    HashMap map1111111111111 = map2;
                    uVar = uVar1111112;
                    map = map1111111111111;
                    z5 = z13;
                    j3 = j9;
                } else {
                    int i1111111111118 = i5;
                    eVar = eVar2;
                    str = str4;
                    fVar2 = fVar3;
                    z2 = z14;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i1111111111118;
                    HashMap map1111111111112 = map2;
                    uVar = uVar2;
                    qVar = null;
                    map = map1111111111112;
                    z5 = z13;
                    j3 = j9;
                }
            } else {
                aVar3 = aVar2;
            }
            if ((j2 & 593920) != 0) {
                if (bVar3 != null) {
                    observableBoolean3 = bVar3.A0;
                    fVar6 = bVar3.Y1;
                } else {
                    observableBoolean3 = null;
                    fVar6 = null;
                }
                R(12, observableBoolean3);
                if (observableBoolean3 != null) {
                    z11 = observableBoolean3.b;
                    fVar4 = fVar6;
                } else {
                    fVar4 = fVar6;
                }
                if ((j2 & 598016) != 0) {
                    fVar5 = fVar4;
                    if (bVar3 != null) {
                        observableField2 = (ObservableField) bVar3.v.getF87262a();
                    } else {
                        observableField2 = null;
                    }
                    z12 = z9;
                    R(13, observableField2);
                    if (observableField2 != null) {
                        f3 = (Float) observableField2.e();
                    }
                    j7 = j2 & j6;
                    f2 = f3;
                    if (j7 != 0) {
                        if (bVar3 != null) {
                            observableField = bVar3.q;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            bool4 = (Boolean) observableField.e();
                        } else {
                            bool4 = null;
                        }
                        zG = z.G(bool4);
                        if (j7 != 0) {
                            if (zG) {
                                j2 |= j5;
                            } else {
                                j2 |= FileUtils.ONE_MB;
                            }
                        }
                        long j11111110 = j2;
                        z13 = zG;
                        j8 = j11111110;
                    } else {
                        j8 = j2;
                        z13 = false;
                    }
                    j9 = j8;
                    if ((j8 & j4) != 0) {
                        if (bVar3 != null) {
                            aVar4 = bVar3.A;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            observableInt2 = aVar4.f47059e;
                            observableInt = aVar4.f47060f;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        z14 = z11;
                        R(0, observableInt2);
                        R(6, observableInt);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        z14 = z11;
                        i5 = 0;
                        i6 = 0;
                    }
                    if ((j9 & 622592) != 0) {
                        if (bVar3 != null) {
                            qVar2 = bVar3.Q;
                        } else {
                            qVar2 = null;
                        }
                        int i1111111111119 = i5;
                        T(15, qVar2);
                        str = str4;
                        z2 = z14;
                        u uVar1111113 = uVar2;
                        qVar = qVar2;
                        eVar = eVar2;
                        fVar2 = fVar3;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i1111111111119;
                        HashMap map1111111111113 = map2;
                        uVar = uVar1111113;
                        map = map1111111111113;
                        z5 = z13;
                        j3 = j9;
                    } else {
                        int i11111111111110 = i5;
                        eVar = eVar2;
                        str = str4;
                        fVar2 = fVar3;
                        z2 = z14;
                        i2 = i6;
                        fVar = fVar5;
                        aVar = aVar3;
                        z3 = z8;
                        bool = bool3;
                        observableBoolean = observableBoolean2;
                        z = z12;
                        z4 = z10;
                        str2 = str3;
                        bVar = bVar2;
                        i3 = i11111111111110;
                        HashMap map1111111111114 = map2;
                        uVar = uVar2;
                        qVar = null;
                        map = map1111111111114;
                        z5 = z13;
                        j3 = j9;
                    }
                } else {
                    fVar5 = fVar4;
                    z12 = z9;
                }
                f3 = null;
                j7 = j2 & j6;
                f2 = f3;
                if (j7 != 0) {
                    if (bVar3 != null) {
                        observableField = bVar3.q;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        bool4 = (Boolean) observableField.e();
                    } else {
                        bool4 = null;
                    }
                    zG = z.G(bool4);
                    if (j7 != 0) {
                        if (zG) {
                            j2 |= j5;
                        } else {
                            j2 |= FileUtils.ONE_MB;
                        }
                    }
                    long j11111111 = j2;
                    z13 = zG;
                    j8 = j11111111;
                } else {
                    j8 = j2;
                    z13 = false;
                }
                j9 = j8;
                if ((j8 & j4) != 0) {
                    if (bVar3 != null) {
                        aVar4 = bVar3.A;
                    } else {
                        aVar4 = null;
                    }
                    if (aVar4 != null) {
                        observableInt2 = aVar4.f47059e;
                        observableInt = aVar4.f47060f;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    z14 = z11;
                    R(0, observableInt2);
                    R(6, observableInt);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    } else {
                        i5 = 0;
                    }
                } else {
                    z14 = z11;
                    i5 = 0;
                    i6 = 0;
                }
                if ((j9 & 622592) != 0) {
                    if (bVar3 != null) {
                        qVar2 = bVar3.Q;
                    } else {
                        qVar2 = null;
                    }
                    int i11111111111111 = i5;
                    T(15, qVar2);
                    str = str4;
                    z2 = z14;
                    u uVar1111114 = uVar2;
                    qVar = qVar2;
                    eVar = eVar2;
                    fVar2 = fVar3;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i11111111111111;
                    HashMap map1111111111115 = map2;
                    uVar = uVar1111114;
                    map = map1111111111115;
                    z5 = z13;
                    j3 = j9;
                } else {
                    int i11111111111112 = i5;
                    eVar = eVar2;
                    str = str4;
                    fVar2 = fVar3;
                    z2 = z14;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i11111111111112;
                    HashMap map1111111111116 = map2;
                    uVar = uVar2;
                    qVar = null;
                    map = map1111111111116;
                    z5 = z13;
                    j3 = j9;
                }
            } else {
                z10 = z10;
                fVar4 = null;
            }
            z11 = false;
            if ((j2 & 598016) != 0) {
                fVar5 = fVar4;
                if (bVar3 != null) {
                    observableField2 = (ObservableField) bVar3.v.getF87262a();
                } else {
                    observableField2 = null;
                }
                z12 = z9;
                R(13, observableField2);
                if (observableField2 != null) {
                    f3 = (Float) observableField2.e();
                }
                j7 = j2 & j6;
                f2 = f3;
                if (j7 != 0) {
                    if (bVar3 != null) {
                        observableField = bVar3.q;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        bool4 = (Boolean) observableField.e();
                    } else {
                        bool4 = null;
                    }
                    zG = z.G(bool4);
                    if (j7 != 0) {
                        if (zG) {
                            j2 |= j5;
                        } else {
                            j2 |= FileUtils.ONE_MB;
                        }
                    }
                    long j11111112 = j2;
                    z13 = zG;
                    j8 = j11111112;
                } else {
                    j8 = j2;
                    z13 = false;
                }
                j9 = j8;
                if ((j8 & j4) != 0) {
                    if (bVar3 != null) {
                        aVar4 = bVar3.A;
                    } else {
                        aVar4 = null;
                    }
                    if (aVar4 != null) {
                        observableInt2 = aVar4.f47059e;
                        observableInt = aVar4.f47060f;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    z14 = z11;
                    R(0, observableInt2);
                    R(6, observableInt);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    } else {
                        i5 = 0;
                    }
                } else {
                    z14 = z11;
                    i5 = 0;
                    i6 = 0;
                }
                if ((j9 & 622592) != 0) {
                    if (bVar3 != null) {
                        qVar2 = bVar3.Q;
                    } else {
                        qVar2 = null;
                    }
                    int i11111111111113 = i5;
                    T(15, qVar2);
                    str = str4;
                    z2 = z14;
                    u uVar1111115 = uVar2;
                    qVar = qVar2;
                    eVar = eVar2;
                    fVar2 = fVar3;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i11111111111113;
                    HashMap map1111111111117 = map2;
                    uVar = uVar1111115;
                    map = map1111111111117;
                    z5 = z13;
                    j3 = j9;
                } else {
                    int i11111111111114 = i5;
                    eVar = eVar2;
                    str = str4;
                    fVar2 = fVar3;
                    z2 = z14;
                    i2 = i6;
                    fVar = fVar5;
                    aVar = aVar3;
                    z3 = z8;
                    bool = bool3;
                    observableBoolean = observableBoolean2;
                    z = z12;
                    z4 = z10;
                    str2 = str3;
                    bVar = bVar2;
                    i3 = i11111111111114;
                    HashMap map1111111111118 = map2;
                    uVar = uVar2;
                    qVar = null;
                    map = map1111111111118;
                    z5 = z13;
                    j3 = j9;
                }
            } else {
                fVar5 = fVar4;
                z12 = z9;
            }
            f3 = null;
            j7 = j2 & j6;
            f2 = f3;
            if (j7 != 0) {
                if (bVar3 != null) {
                    observableField = bVar3.q;
                } else {
                    observableField = null;
                }
                R(14, observableField);
                if (observableField != null) {
                    bool4 = (Boolean) observableField.e();
                } else {
                    bool4 = null;
                }
                zG = z.G(bool4);
                if (j7 != 0) {
                    if (zG) {
                        j2 |= j5;
                    } else {
                        j2 |= FileUtils.ONE_MB;
                    }
                }
                long j11111113 = j2;
                z13 = zG;
                j8 = j11111113;
            } else {
                j8 = j2;
                z13 = false;
            }
            j9 = j8;
            if ((j8 & j4) != 0) {
                if (bVar3 != null) {
                    aVar4 = bVar3.A;
                } else {
                    aVar4 = null;
                }
                if (aVar4 != null) {
                    observableInt2 = aVar4.f47059e;
                    observableInt = aVar4.f47060f;
                } else {
                    observableInt = null;
                    observableInt2 = null;
                }
                z14 = z11;
                R(0, observableInt2);
                R(6, observableInt);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
            } else {
                z14 = z11;
                i5 = 0;
                i6 = 0;
            }
            if ((j9 & 622592) != 0) {
                if (bVar3 != null) {
                    qVar2 = bVar3.Q;
                } else {
                    qVar2 = null;
                }
                int i11111111111115 = i5;
                T(15, qVar2);
                str = str4;
                z2 = z14;
                u uVar1111116 = uVar2;
                qVar = qVar2;
                eVar = eVar2;
                fVar2 = fVar3;
                i2 = i6;
                fVar = fVar5;
                aVar = aVar3;
                z3 = z8;
                bool = bool3;
                observableBoolean = observableBoolean2;
                z = z12;
                z4 = z10;
                str2 = str3;
                bVar = bVar2;
                i3 = i11111111111115;
                HashMap map1111111111119 = map2;
                uVar = uVar1111116;
                map = map1111111111119;
                z5 = z13;
                j3 = j9;
            } else {
                int i11111111111116 = i5;
                eVar = eVar2;
                str = str4;
                fVar2 = fVar3;
                z2 = z14;
                i2 = i6;
                fVar = fVar5;
                aVar = aVar3;
                z3 = z8;
                bool = bool3;
                observableBoolean = observableBoolean2;
                z = z12;
                z4 = z10;
                str2 = str3;
                bVar = bVar2;
                i3 = i11111111111116;
                HashMap map11111111111110 = map2;
                uVar = uVar2;
                qVar = null;
                map = map11111111111110;
                z5 = z13;
                j3 = j9;
            }
        } else {
            j3 = j2;
            j4 = 589889;
            j5 = 2097152;
            j6 = 606240;
            str = null;
            eVar = null;
            fVar = null;
            bool = null;
            bVar = null;
            fVar2 = null;
            qVar = null;
            uVar = null;
            observableBoolean = null;
            str2 = null;
            aVar = null;
            f2 = null;
            map = null;
            z = false;
            z2 = false;
            i2 = 0;
            i3 = 0;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        long j20 = j3 & 786560;
        Boolean bool5 = bool;
        if (j20 != 0) {
            ObservableBoolean observableBoolean6 = lVar != null ? lVar.f55623m : null;
            R(7, observableBoolean6);
            boolean z15 = observableBoolean6 != null ? observableBoolean6.b : false;
            if (j20 != 0) {
                j3 |= z15 ? 8388608L : 4194304L;
            }
            i4 = z15 ? 8 : 0;
        } else {
            i4 = 0;
        }
        if ((j3 & j5) == 0) {
            z6 = z3;
        } else {
            ObservableBoolean observableBoolean7 = bVar3 != null ? bVar3.o : observableBoolean;
            R(5, observableBoolean7);
            if (observableBoolean7 != null) {
                z6 = observableBoolean7.b;
            } else {
                z6 = z3;
            }
        }
        long j21 = j3 & j6;
        if (j21 != 0) {
            z7 = z5 ? z6 : false;
        } else {
            z7 = false;
        }
        if ((j3 & 590080) != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z);
            this.w.Z(Boolean.valueOf(z));
        }
        if ((j3 & 655360) != 0) {
            this.w.a0(aVar5);
        }
        if ((j3 & 786560) != 0) {
            m.d(this.x, i4);
        }
        if ((j3 & 524288) != 0) {
            com.facebook.appevents.c.z0(this.y, true);
            com.facebook.appevents.c.z0(this.z, true);
            com.facebook.appevents.c.z0(this.A, true);
            in.swiggy.android.lottieloader.databinding.a aVar6 = this.B;
            Boolean bool6 = Boolean.TRUE;
            aVar6.Z(bool6);
            this.B.a0(bool6);
            com.bumptech.glide.d.w0(this.R);
            kotlin.jvm.internal.u.h(this.K, false, true, false);
            this.L.Z(bool6);
            kotlin.jvm.internal.u.h(this.M, true, false, false);
            this.N.setEnableCenterAlignment(true);
        }
        if ((j3 & 786432) != 0) {
            this.B.c0(lVar);
        }
        if ((j3 & 589824) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.C, str, BucketKey$BucketKeyValue.AGGRESSIVE);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.E, fVar2);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.E, uVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.E, map, true, false, null, null, 0, 0, null, false, null);
            this.S.Z(bVar);
            this.T.Z(eVar);
        }
        if ((j3 & 589856) != 0) {
            com.facebook.appevents.c.z0(this.E, z6);
            com.facebook.appevents.c.z0(this.M, z6);
        }
        if ((j3 & 622592) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.E, qVar);
        }
        if ((j3 & 593920) != 0) {
            w.u(this.E, fVar, z2);
        }
        if ((j3 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.H0(this.E, i2, i3);
        }
        if ((j3 & 590336) != 0) {
            m.e(this.F, bool5);
        }
        if ((j3 & 591872) != 0) {
            boolean z16 = z4;
            com.facebook.appevents.c.z0(this.G, z16);
            in.swiggy.android.discovery.b.S(this.G, z16);
        }
        if (j21 != 0) {
            com.facebook.appevents.c.z0(this.J, z7);
        }
        if ((j3 & 590848) != 0) {
            this.L.a0(aVar);
        }
        if ((j3 & 598016) != 0) {
            LinearLayout linearLayout = this.M;
            linearLayout.getClass();
            if (f2 != null) {
                linearLayout.animate().translationY(f2.floatValue()).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
            }
        }
        if ((j3 & 589826) != 0) {
            this.N.setTitle(str2);
        }
        this.L.h();
        this.w.h();
        this.S.h();
        this.T.h();
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.U != 0) {
                    return true;
                }
                return this.L.p() || this.w.p() || this.S.p() || this.T.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.U = 524288L;
        }
        this.L.t();
        this.w.t();
        this.S.t();
        this.T.t();
        this.B.t();
        C();
    }
}
