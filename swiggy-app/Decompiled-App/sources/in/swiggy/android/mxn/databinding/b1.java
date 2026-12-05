package in.swiggy.android.mxn.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commonsui.view.EmptyTooltipView;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z G;
    public final ConstraintLayout A;
    public final SwiggyCommonRecyclerView B;
    public in.swiggy.android.mxn.feature.habitforming.b C;
    public final e1 D;
    public final AppCompatImageView E;
    public long F;
    public final EmptyTooltipView w;
    public final ShimmerFrameLayout x;
    public final MaterialCardView y;
    public final f1 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        G = zVar;
        zVar.Q(0, new String[]{"item_hb_milestone_warning_info"}, new int[]{8}, new int[]{in.swiggy.android.mxn.l.item_hb_milestone_warning_info});
        zVar.Q(4, new String[]{"item_hb_milestone_info"}, new int[]{7}, new int[]{in.swiggy.android.mxn.l.item_hb_milestone_info});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, G, null);
        EmptyTooltipView emptyTooltipView = (EmptyTooltipView) objArrX[5];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[3];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        f1 f1Var = (f1) objArrX[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        this.w = emptyTooltipView;
        this.x = shimmerFrameLayout;
        this.y = materialCardView;
        this.z = f1Var;
        this.A = constraintLayout;
        this.B = swiggyCommonRecyclerView;
        this.F = -1L;
        emptyTooltipView.setTag(null);
        ((ConstraintLayout) objArrX[4]).setTag(null);
        e1 e1Var = (e1) objArrX[7];
        this.D = e1Var;
        if (e1Var != null) {
            e1Var.f10148k = this;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[6];
        this.E = appCompatImageView;
        appCompatImageView.setTag(null);
        shimmerFrameLayout.setTag(null);
        materialCardView.setTag(null);
        if (f1Var != null) {
            f1Var.f10148k = this;
        }
        constraintLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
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
                    this.F |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4096;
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
        this.D.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.mxn.feature.habitforming.b) obj;
        synchronized (this) {
            this.F |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0151  */
    /* JADX WARN: Code duplicated, block: B:107:0x015a  */
    /* JADX WARN: Code duplicated, block: B:108:0x015d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0166  */
    /* JADX WARN: Code duplicated, block: B:114:0x016b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0175  */
    /* JADX WARN: Code duplicated, block: B:118:0x0178  */
    /* JADX WARN: Code duplicated, block: B:122:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x0196  */
    /* JADX WARN: Code duplicated, block: B:131:0x019f  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:153:0x024c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0261  */
    /* JADX WARN: Code duplicated, block: B:159:0x0273  */
    /* JADX WARN: Code duplicated, block: B:161:0x027a  */
    /* JADX WARN: Code duplicated, block: B:164:0x0284  */
    /* JADX WARN: Code duplicated, block: B:167:0x028f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0296  */
    /* JADX WARN: Code duplicated, block: B:170:0x029b  */
    /* JADX WARN: Code duplicated, block: B:173:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:176:0x02af  */
    /* JADX WARN: Code duplicated, block: B:179:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:181:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:187:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:190:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:193:0x0307  */
    /* JADX WARN: Code duplicated, block: B:196:0x0312  */
    /* JADX WARN: Code duplicated, block: B:198:0x0321  */
    /* JADX WARN: Code duplicated, block: B:201:0x0346  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00df  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x0104  */
    /* JADX WARN: Code duplicated, block: B:80:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x010d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:85:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0125  */
    /* JADX WARN: Code duplicated, block: B:90:0x0128  */
    /* JADX WARN: Code duplicated, block: B:92:0x012c  */
    /* JADX WARN: Code duplicated, block: B:93:0x012f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0137  */
    /* JADX WARN: Code duplicated, block: B:97:0x013e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0145  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r12v10, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r14v10, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [androidx.databinding.ObservableFloat, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [androidx.databinding.q] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.recyclerview.widget.b1] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [in.swiggy.android.mxn.feature.habitforming.j] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [androidx.lifecycle.LiveData, androidx.lifecycle.MutableLiveData] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r51v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r61v0, types: [androidx.databinding.z, in.swiggy.android.mxn.databinding.b1] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [in.swiggy.android.mxn.feature.habitforming.m] */
    /* JADX WARN: Type inference failed for: r9v5, types: [in.swiggy.android.mxn.databinding.e1] */
    /* JADX WARN: Type inference failed for: r9v6, types: [in.swiggy.android.mxn.databinding.f1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        Throwable th;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        float f3;
        ?? r3;
        ?? r5;
        ?? r6;
        in.swiggy.android.mxn.feature.habitforming.a aVar;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        boolean z4;
        boolean z5;
        boolean z6;
        int i8;
        int i9;
        MaterialCardView materialCardView;
        in.swiggy.android.mxn.feature.habitforming.j jVar;
        Object tag;
        Boolean bool;
        ShimmerFrameLayout shimmerFrameLayout;
        AppCompatImageView appCompatImageView;
        Throwable th2;
        float dimension;
        in.swiggy.android.mxn.feature.habitforming.a aVar2;
        boolean z7;
        int i10;
        boolean z8;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean zG;
        boolean z9;
        int i15;
        Object obj;
        Object obj2;
        ?? r2;
        ?? r15;
        ?? r16;
        ?? r4;
        ?? r7;
        ?? r8;
        ?? r17;
        ?? r14;
        ?? r13;
        ?? r12;
        Throwable th3;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.mxn.feature.habitforming.b bVar = this.C;
        long j8 = 32766 & j2;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 28802) != 0) {
                if (bVar != null) {
                    observableBoolean = bVar.B;
                    th3 = null;
                    aVar2 = bVar.H;
                    j3 = 26624;
                    observableInt = bVar.A;
                    observableBoolean2 = bVar.u;
                } else {
                    th3 = null;
                    j3 = 26624;
                    aVar2 = null;
                    observableBoolean = null;
                    observableInt = null;
                    observableBoolean2 = null;
                }
                R(1, observableBoolean);
                j4 = 24576;
                R(7, observableInt);
                R(12, observableBoolean2);
                z7 = observableBoolean != null ? observableBoolean.b : false;
                i10 = observableInt != null ? observableInt.b : 0;
                z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j2 & 28672) != 0) {
                    j2 |= z8 ? 65536L : 32768L;
                }
                if ((j2 & 28672) != 0) {
                    dimension = this.y.getResources().getDimension(z8 ? in.swiggy.android.dls.h.spacing_medium : in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    th2 = th3;
                } else {
                    dimension = 0.0f;
                    th2 = th3;
                }
            } else {
                th2 = null;
                j3 = 26624;
                j4 = 24576;
                dimension = 0.0f;
                aVar2 = null;
                z7 = false;
                i10 = 0;
                z8 = false;
            }
            if ((j2 & 24580) != 0) {
                ?? r11 = bVar != null ? bVar.x : th2;
                j5 = 25600;
                R(2, r11);
                i11 = r11 != 0 ? r11.b : 0;
                if ((j2 & 24584) == 0) {
                    i12 = 0;
                } else {
                    if (bVar != null) {
                        r12 = bVar.w;
                    } else {
                        r12 = th2;
                    }
                    R(3, r12);
                    if (r12 != 0) {
                        i12 = r12.b;
                    } else {
                        i12 = 0;
                    }
                }
                if ((j2 & 24592) != 0) {
                    if (bVar != null) {
                        r13 = bVar.F;
                    } else {
                        r13 = th2;
                    }
                    j6 = 25088;
                    R(4, r13);
                    i13 = r13 != 0 ? r13.b : 0;
                    if ((j2 & 24640) == 0) {
                        i14 = 0;
                    } else {
                        if (bVar != null) {
                            r14 = bVar.v;
                        } else {
                            r14 = th2;
                        }
                        R(6, r14);
                        if (r14 != 0) {
                            i14 = r14.b;
                        } else {
                            i14 = 0;
                        }
                    }
                    if ((j2 & 24832) != 0) {
                        if (bVar != null) {
                            r17 = bVar.D;
                        } else {
                            r17 = th2;
                        }
                        R(8, r17);
                        if (r17 != 0) {
                            f4 = r17.b;
                        }
                    }
                    if ((j2 & 24608) != 0) {
                        if (bVar != null) {
                            r4 = bVar.J;
                        } else {
                            r4 = th2;
                        }
                        if (r4 != 0) {
                            r7 = r4.f58900e;
                        } else {
                            r7 = th2;
                        }
                        O(5, r7);
                        if (r7 != 0) {
                            r8 = (Boolean) r7.getValue();
                        } else {
                            r8 = th2;
                        }
                        zG = androidx.databinding.z.G(r8);
                    } else {
                        zG = false;
                    }
                    if ((j2 & j6) == 0) {
                        z9 = false;
                    } else {
                        if (bVar != null) {
                            r16 = bVar.C;
                        } else {
                            r16 = th2;
                        }
                        R(9, r16);
                        if (r16 != 0) {
                            z9 = r16.b;
                        } else {
                            z9 = false;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (bVar != null) {
                            r15 = bVar.y;
                        } else {
                            r15 = th2;
                        }
                        j7 = j2;
                        R(10, r15);
                        i15 = r15 != 0 ? r15.b : 0;
                        if ((j7 & j4) != 0 || bVar == null) {
                            Throwable th4 = th2;
                            obj = th4;
                            obj2 = th4;
                        } else {
                            in.swiggy.android.mxn.feature.habitforming.m mVar = bVar.G;
                            if (mVar == null) {
                                Intrinsics.l("milestoneInfoItemViewModel");
                                throw th2;
                            }
                            obj2 = mVar;
                            obj = (androidx.recyclerview.widget.b1) bVar.E.getF87262a();
                        }
                        if ((j7 & j3) != 0) {
                            int i16 = i15;
                            if (bVar != null) {
                                r2 = bVar.z;
                            } else {
                                r2 = th2;
                            }
                            Object obj3 = obj2;
                            T(11, r2);
                            float f5 = dimension;
                            z2 = z9;
                            f2 = f5;
                            r3 = obj;
                            i7 = i13;
                            i5 = i11;
                            i4 = i10;
                            f3 = f4;
                            z4 = zG;
                            i3 = i16;
                            aVar = aVar2;
                            r5 = r2;
                            i2 = i14;
                            i6 = i12;
                            z3 = z8;
                            z = z7;
                            r6 = obj3;
                            th = th2;
                        } else {
                            int i17 = i15;
                            Object obj4 = obj2;
                            float f6 = dimension;
                            z2 = z9;
                            f2 = f6;
                            i2 = i14;
                            r3 = obj;
                            i6 = i12;
                            i7 = i13;
                            z3 = z8;
                            i5 = i11;
                            z = z7;
                            i4 = i10;
                            f3 = f4;
                            r6 = obj4;
                            z4 = zG;
                            i3 = i17;
                            aVar = aVar2;
                            r5 = th2;
                            th = th2;
                        }
                    } else {
                        j7 = j2;
                    }
                    if ((j7 & j4) != 0) {
                        Throwable th5 = th2;
                        obj = th5;
                        obj2 = th5;
                    } else {
                        Throwable th6 = th2;
                        obj = th6;
                        obj2 = th6;
                    }
                    if ((j7 & j3) != 0) {
                        int i18 = i15;
                        if (bVar != null) {
                            r2 = bVar.z;
                        } else {
                            r2 = th2;
                        }
                        Object obj5 = obj2;
                        T(11, r2);
                        float f7 = dimension;
                        z2 = z9;
                        f2 = f7;
                        r3 = obj;
                        i7 = i13;
                        i5 = i11;
                        i4 = i10;
                        f3 = f4;
                        z4 = zG;
                        i3 = i18;
                        aVar = aVar2;
                        r5 = r2;
                        i2 = i14;
                        i6 = i12;
                        z3 = z8;
                        z = z7;
                        r6 = obj5;
                        th = th2;
                    } else {
                        int i19 = i15;
                        Object obj6 = obj2;
                        float f8 = dimension;
                        z2 = z9;
                        f2 = f8;
                        i2 = i14;
                        r3 = obj;
                        i6 = i12;
                        i7 = i13;
                        z3 = z8;
                        i5 = i11;
                        z = z7;
                        i4 = i10;
                        f3 = f4;
                        r6 = obj6;
                        z4 = zG;
                        i3 = i19;
                        aVar = aVar2;
                        r5 = th2;
                        th = th2;
                    }
                } else {
                    j6 = 25088;
                }
                if ((j2 & 24640) == 0) {
                    i14 = 0;
                } else {
                    if (bVar != null) {
                        r14 = bVar.v;
                    } else {
                        r14 = th2;
                    }
                    R(6, r14);
                    if (r14 != 0) {
                        i14 = r14.b;
                    } else {
                        i14 = 0;
                    }
                }
                if ((j2 & 24832) != 0) {
                    if (bVar != null) {
                        r17 = bVar.D;
                    } else {
                        r17 = th2;
                    }
                    R(8, r17);
                    if (r17 != 0) {
                        f4 = r17.b;
                    }
                }
                if ((j2 & 24608) != 0) {
                    if (bVar != null) {
                        r4 = bVar.J;
                    } else {
                        r4 = th2;
                    }
                    if (r4 != 0) {
                        r7 = r4.f58900e;
                    } else {
                        r7 = th2;
                    }
                    O(5, r7);
                    if (r7 != 0) {
                        r8 = (Boolean) r7.getValue();
                    } else {
                        r8 = th2;
                    }
                    zG = androidx.databinding.z.G(r8);
                } else {
                    zG = false;
                }
                if ((j2 & j6) == 0) {
                    z9 = false;
                } else {
                    if (bVar != null) {
                        r16 = bVar.C;
                    } else {
                        r16 = th2;
                    }
                    R(9, r16);
                    if (r16 != 0) {
                        z9 = r16.b;
                    } else {
                        z9 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (bVar != null) {
                        r15 = bVar.y;
                    } else {
                        r15 = th2;
                    }
                    j7 = j2;
                    R(10, r15);
                    if (r15 != 0) {
                    }
                    if ((j7 & j4) != 0) {
                        Throwable th7 = th2;
                        obj = th7;
                        obj2 = th7;
                    } else {
                        Throwable th8 = th2;
                        obj = th8;
                        obj2 = th8;
                    }
                    if ((j7 & j3) != 0) {
                        int i110 = i15;
                        if (bVar != null) {
                            r2 = bVar.z;
                        } else {
                            r2 = th2;
                        }
                        Object obj7 = obj2;
                        T(11, r2);
                        float f9 = dimension;
                        z2 = z9;
                        f2 = f9;
                        r3 = obj;
                        i7 = i13;
                        i5 = i11;
                        i4 = i10;
                        f3 = f4;
                        z4 = zG;
                        i3 = i110;
                        aVar = aVar2;
                        r5 = r2;
                        i2 = i14;
                        i6 = i12;
                        z3 = z8;
                        z = z7;
                        r6 = obj7;
                        th = th2;
                    } else {
                        int i111 = i15;
                        Object obj8 = obj2;
                        float f10 = dimension;
                        z2 = z9;
                        f2 = f10;
                        i2 = i14;
                        r3 = obj;
                        i6 = i12;
                        i7 = i13;
                        z3 = z8;
                        i5 = i11;
                        z = z7;
                        i4 = i10;
                        f3 = f4;
                        r6 = obj8;
                        z4 = zG;
                        i3 = i111;
                        aVar = aVar2;
                        r5 = th2;
                        th = th2;
                    }
                } else {
                    j7 = j2;
                }
                if ((j7 & j4) != 0) {
                    Throwable th9 = th2;
                    obj = th9;
                    obj2 = th9;
                } else {
                    Throwable th10 = th2;
                    obj = th10;
                    obj2 = th10;
                }
                if ((j7 & j3) != 0) {
                    int i112 = i15;
                    if (bVar != null) {
                        r2 = bVar.z;
                    } else {
                        r2 = th2;
                    }
                    Object obj9 = obj2;
                    T(11, r2);
                    float f11 = dimension;
                    z2 = z9;
                    f2 = f11;
                    r3 = obj;
                    i7 = i13;
                    i5 = i11;
                    i4 = i10;
                    f3 = f4;
                    z4 = zG;
                    i3 = i112;
                    aVar = aVar2;
                    r5 = r2;
                    i2 = i14;
                    i6 = i12;
                    z3 = z8;
                    z = z7;
                    r6 = obj9;
                    th = th2;
                } else {
                    int i113 = i15;
                    Object obj10 = obj2;
                    float f12 = dimension;
                    z2 = z9;
                    f2 = f12;
                    i2 = i14;
                    r3 = obj;
                    i6 = i12;
                    i7 = i13;
                    z3 = z8;
                    i5 = i11;
                    z = z7;
                    i4 = i10;
                    f3 = f4;
                    r6 = obj10;
                    z4 = zG;
                    i3 = i113;
                    aVar = aVar2;
                    r5 = th2;
                    th = th2;
                }
            } else {
                j5 = 25600;
            }
            if ((j2 & 24584) == 0) {
                i12 = 0;
            } else {
                if (bVar != null) {
                    r12 = bVar.w;
                } else {
                    r12 = th2;
                }
                R(3, r12);
                if (r12 != 0) {
                    i12 = r12.b;
                } else {
                    i12 = 0;
                }
            }
            if ((j2 & 24592) != 0) {
                if (bVar != null) {
                    r13 = bVar.F;
                } else {
                    r13 = th2;
                }
                j6 = 25088;
                R(4, r13);
                if (r13 != 0) {
                }
                if ((j2 & 24640) == 0) {
                    i14 = 0;
                } else {
                    if (bVar != null) {
                        r14 = bVar.v;
                    } else {
                        r14 = th2;
                    }
                    R(6, r14);
                    if (r14 != 0) {
                        i14 = r14.b;
                    } else {
                        i14 = 0;
                    }
                }
                if ((j2 & 24832) != 0) {
                    if (bVar != null) {
                        r17 = bVar.D;
                    } else {
                        r17 = th2;
                    }
                    R(8, r17);
                    if (r17 != 0) {
                        f4 = r17.b;
                    }
                }
                if ((j2 & 24608) != 0) {
                    if (bVar != null) {
                        r4 = bVar.J;
                    } else {
                        r4 = th2;
                    }
                    if (r4 != 0) {
                        r7 = r4.f58900e;
                    } else {
                        r7 = th2;
                    }
                    O(5, r7);
                    if (r7 != 0) {
                        r8 = (Boolean) r7.getValue();
                    } else {
                        r8 = th2;
                    }
                    zG = androidx.databinding.z.G(r8);
                } else {
                    zG = false;
                }
                if ((j2 & j6) == 0) {
                    z9 = false;
                } else {
                    if (bVar != null) {
                        r16 = bVar.C;
                    } else {
                        r16 = th2;
                    }
                    R(9, r16);
                    if (r16 != 0) {
                        z9 = r16.b;
                    } else {
                        z9 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (bVar != null) {
                        r15 = bVar.y;
                    } else {
                        r15 = th2;
                    }
                    j7 = j2;
                    R(10, r15);
                    if (r15 != 0) {
                    }
                    if ((j7 & j4) != 0) {
                        Throwable th11 = th2;
                        obj = th11;
                        obj2 = th11;
                    } else {
                        Throwable th12 = th2;
                        obj = th12;
                        obj2 = th12;
                    }
                    if ((j7 & j3) != 0) {
                        int i114 = i15;
                        if (bVar != null) {
                            r2 = bVar.z;
                        } else {
                            r2 = th2;
                        }
                        Object obj11 = obj2;
                        T(11, r2);
                        float f13 = dimension;
                        z2 = z9;
                        f2 = f13;
                        r3 = obj;
                        i7 = i13;
                        i5 = i11;
                        i4 = i10;
                        f3 = f4;
                        z4 = zG;
                        i3 = i114;
                        aVar = aVar2;
                        r5 = r2;
                        i2 = i14;
                        i6 = i12;
                        z3 = z8;
                        z = z7;
                        r6 = obj11;
                        th = th2;
                    } else {
                        int i115 = i15;
                        Object obj12 = obj2;
                        float f14 = dimension;
                        z2 = z9;
                        f2 = f14;
                        i2 = i14;
                        r3 = obj;
                        i6 = i12;
                        i7 = i13;
                        z3 = z8;
                        i5 = i11;
                        z = z7;
                        i4 = i10;
                        f3 = f4;
                        r6 = obj12;
                        z4 = zG;
                        i3 = i115;
                        aVar = aVar2;
                        r5 = th2;
                        th = th2;
                    }
                } else {
                    j7 = j2;
                }
                if ((j7 & j4) != 0) {
                    Throwable th13 = th2;
                    obj = th13;
                    obj2 = th13;
                } else {
                    Throwable th14 = th2;
                    obj = th14;
                    obj2 = th14;
                }
                if ((j7 & j3) != 0) {
                    int i116 = i15;
                    if (bVar != null) {
                        r2 = bVar.z;
                    } else {
                        r2 = th2;
                    }
                    Object obj13 = obj2;
                    T(11, r2);
                    float f15 = dimension;
                    z2 = z9;
                    f2 = f15;
                    r3 = obj;
                    i7 = i13;
                    i5 = i11;
                    i4 = i10;
                    f3 = f4;
                    z4 = zG;
                    i3 = i116;
                    aVar = aVar2;
                    r5 = r2;
                    i2 = i14;
                    i6 = i12;
                    z3 = z8;
                    z = z7;
                    r6 = obj13;
                    th = th2;
                } else {
                    int i117 = i15;
                    Object obj14 = obj2;
                    float f16 = dimension;
                    z2 = z9;
                    f2 = f16;
                    i2 = i14;
                    r3 = obj;
                    i6 = i12;
                    i7 = i13;
                    z3 = z8;
                    i5 = i11;
                    z = z7;
                    i4 = i10;
                    f3 = f4;
                    r6 = obj14;
                    z4 = zG;
                    i3 = i117;
                    aVar = aVar2;
                    r5 = th2;
                    th = th2;
                }
            } else {
                j6 = 25088;
            }
            if ((j2 & 24640) == 0) {
                i14 = 0;
            } else {
                if (bVar != null) {
                    r14 = bVar.v;
                } else {
                    r14 = th2;
                }
                R(6, r14);
                if (r14 != 0) {
                    i14 = r14.b;
                } else {
                    i14 = 0;
                }
            }
            if ((j2 & 24832) != 0) {
                if (bVar != null) {
                    r17 = bVar.D;
                } else {
                    r17 = th2;
                }
                R(8, r17);
                if (r17 != 0) {
                    f4 = r17.b;
                }
            }
            if ((j2 & 24608) != 0) {
                if (bVar != null) {
                    r4 = bVar.J;
                } else {
                    r4 = th2;
                }
                if (r4 != 0) {
                    r7 = r4.f58900e;
                } else {
                    r7 = th2;
                }
                O(5, r7);
                if (r7 != 0) {
                    r8 = (Boolean) r7.getValue();
                } else {
                    r8 = th2;
                }
                zG = androidx.databinding.z.G(r8);
            } else {
                zG = false;
            }
            if ((j2 & j6) == 0) {
                z9 = false;
            } else {
                if (bVar != null) {
                    r16 = bVar.C;
                } else {
                    r16 = th2;
                }
                R(9, r16);
                if (r16 != 0) {
                    z9 = r16.b;
                } else {
                    z9 = false;
                }
            }
            if ((j2 & j5) != 0) {
                if (bVar != null) {
                    r15 = bVar.y;
                } else {
                    r15 = th2;
                }
                j7 = j2;
                R(10, r15);
                if (r15 != 0) {
                }
                if ((j7 & j4) != 0) {
                    Throwable th15 = th2;
                    obj = th15;
                    obj2 = th15;
                } else {
                    Throwable th16 = th2;
                    obj = th16;
                    obj2 = th16;
                }
                if ((j7 & j3) != 0) {
                    int i118 = i15;
                    if (bVar != null) {
                        r2 = bVar.z;
                    } else {
                        r2 = th2;
                    }
                    Object obj15 = obj2;
                    T(11, r2);
                    float f17 = dimension;
                    z2 = z9;
                    f2 = f17;
                    r3 = obj;
                    i7 = i13;
                    i5 = i11;
                    i4 = i10;
                    f3 = f4;
                    z4 = zG;
                    i3 = i118;
                    aVar = aVar2;
                    r5 = r2;
                    i2 = i14;
                    i6 = i12;
                    z3 = z8;
                    z = z7;
                    r6 = obj15;
                    th = th2;
                } else {
                    int i119 = i15;
                    Object obj16 = obj2;
                    float f18 = dimension;
                    z2 = z9;
                    f2 = f18;
                    i2 = i14;
                    r3 = obj;
                    i6 = i12;
                    i7 = i13;
                    z3 = z8;
                    i5 = i11;
                    z = z7;
                    i4 = i10;
                    f3 = f4;
                    r6 = obj16;
                    z4 = zG;
                    i3 = i119;
                    aVar = aVar2;
                    r5 = th2;
                    th = th2;
                }
            } else {
                j7 = j2;
            }
            if ((j7 & j4) != 0) {
                Throwable th17 = th2;
                obj = th17;
                obj2 = th17;
            } else {
                Throwable th18 = th2;
                obj = th18;
                obj2 = th18;
            }
            if ((j7 & j3) != 0) {
                int i1110 = i15;
                if (bVar != null) {
                    r2 = bVar.z;
                } else {
                    r2 = th2;
                }
                Object obj17 = obj2;
                T(11, r2);
                float f19 = dimension;
                z2 = z9;
                f2 = f19;
                r3 = obj;
                i7 = i13;
                i5 = i11;
                i4 = i10;
                f3 = f4;
                z4 = zG;
                i3 = i1110;
                aVar = aVar2;
                r5 = r2;
                i2 = i14;
                i6 = i12;
                z3 = z8;
                z = z7;
                r6 = obj17;
                th = th2;
            } else {
                int i1111 = i15;
                Object obj18 = obj2;
                float f110 = dimension;
                z2 = z9;
                f2 = f110;
                i2 = i14;
                r3 = obj;
                i6 = i12;
                i7 = i13;
                z3 = z8;
                i5 = i11;
                z = z7;
                i4 = i10;
                f3 = f4;
                r6 = obj18;
                z4 = zG;
                i3 = i1111;
                aVar = aVar2;
                r5 = th2;
                th = th2;
            }
        } else {
            th = null;
            j3 = 26624;
            j4 = 24576;
            j5 = 25600;
            j6 = 25088;
            j7 = j2;
            f2 = 0.0f;
            f3 = 0.0f;
            r3 = 0;
            r5 = 0;
            r6 = 0;
            aVar = null;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            i4 = 0;
            z3 = false;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            z4 = false;
        }
        long j9 = j7 & 16384;
        Object obj19 = th;
        if (j9 != 0) {
            obj19 = (HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59453e.getF87262a();
        }
        ?? r51 = obj19;
        if ((j7 & 28802) != 0) {
            z5 = z;
            EmptyTooltipView emptyTooltipView = this.w;
            z6 = z2;
            Boolean boolValueOf = Boolean.valueOf(z3);
            emptyTooltipView.getClass();
            if (z5) {
                i9 = i7;
                i8 = i6;
                emptyTooltipView.a(i4, boolValueOf.equals(Boolean.TRUE));
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            if ((j7 & j4) != 0) {
                this.D.Z(r6);
                this.z.Z(r6);
                _COROUTINE.a.E(this.B, r3);
            }
            if ((j7 & 28672) != 0) {
                com.facebook.appevents.c.z0(this.E, z3);
                this.y.setRadius(f2);
            }
            if ((j7 & 24706) != 0) {
                appCompatImageView = this.E;
                appCompatImageView.getClass();
                if (z5) {
                    appCompatImageView.setX(i4);
                }
            }
            if ((j7 & 24832) != 0) {
                this.x.setAlpha(f3);
            }
            if ((j7 & j6) != 0) {
                shimmerFrameLayout = this.x;
                shimmerFrameLayout.getClass();
                if (z6) {
                    shimmerFrameLayout.showShimmer(true);
                } else {
                    shimmerFrameLayout.hideShimmer();
                }
            }
            if ((j7 & 24640) != 0) {
                in.swiggy.android.swiggylynx.utils.f.M(this.y, i2);
            }
            if ((j7 & j5) != 0) {
                this.y.setStrokeColor(i3);
            }
            if ((j7 & 24608) != 0) {
                materialCardView = this.y;
                materialCardView.getClass();
                bVar.getClass();
                jVar = bVar.J;
                jVar.getClass();
                if (jVar.b()) {
                    jVar.f58901f = new WeakReference(materialCardView);
                }
                if (z4) {
                    tag = materialCardView.getTag(in.swiggy.android.mxn.k.snapshot_taken_tag);
                    bool = Boolean.TRUE;
                    if (!Intrinsics.e(tag, bool)) {
                        materialCardView.setTag(in.swiggy.android.mxn.k.snapshot_taken_tag, bool);
                        androidx.core.view.z.a(materialCardView, new androidx.core.provider.j(19, materialCardView, materialCardView, bVar));
                    }
                }
            }
            if ((j7 & 24580) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.A, i5);
            }
            if ((j7 & j3) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, r5);
            }
            if ((j7 & 24584) != 0) {
                float f20 = i8;
                in.swiggy.android.network.interceptors.v.E(this.B, f20);
                in.swiggy.android.network.interceptors.v.B(this.B, f20);
            }
            if (j9 != 0) {
                this.B.setItemViewCacheSize(0);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, r51, false, false, null, null, 0, 0, null, false, null);
            }
            if ((j7 & 24592) != 0) {
                kotlin.jvm.internal.m.X(this.B, i9);
            }
            this.D.h();
            this.z.h();
        }
        z5 = z;
        z6 = z2;
        i8 = i6;
        i9 = i7;
        if ((j7 & j4) != 0) {
            this.D.Z(r6);
            this.z.Z(r6);
            _COROUTINE.a.E(this.B, r3);
        }
        if ((j7 & 28672) != 0) {
            com.facebook.appevents.c.z0(this.E, z3);
            this.y.setRadius(f2);
        }
        if ((j7 & 24706) != 0) {
            appCompatImageView = this.E;
            appCompatImageView.getClass();
            if (z5) {
                appCompatImageView.setX(i4);
            }
        }
        if ((j7 & 24832) != 0) {
            this.x.setAlpha(f3);
        }
        if ((j7 & j6) != 0) {
            shimmerFrameLayout = this.x;
            shimmerFrameLayout.getClass();
            if (z6) {
                shimmerFrameLayout.showShimmer(true);
            } else {
                shimmerFrameLayout.hideShimmer();
            }
        }
        if ((j7 & 24640) != 0) {
            in.swiggy.android.swiggylynx.utils.f.M(this.y, i2);
        }
        if ((j7 & j5) != 0) {
            this.y.setStrokeColor(i3);
        }
        if ((j7 & 24608) != 0) {
            materialCardView = this.y;
            materialCardView.getClass();
            bVar.getClass();
            jVar = bVar.J;
            jVar.getClass();
            if (jVar.b()) {
                jVar.f58901f = new WeakReference(materialCardView);
            }
            if (z4) {
                tag = materialCardView.getTag(in.swiggy.android.mxn.k.snapshot_taken_tag);
                bool = Boolean.TRUE;
                if (!Intrinsics.e(tag, bool)) {
                    materialCardView.setTag(in.swiggy.android.mxn.k.snapshot_taken_tag, bool);
                    androidx.core.view.z.a(materialCardView, new androidx.core.provider.j(19, materialCardView, materialCardView, bVar));
                }
            }
        }
        if ((j7 & 24580) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.A, i5);
        }
        if ((j7 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, r5);
        }
        if ((j7 & 24584) != 0) {
            float f21 = i8;
            in.swiggy.android.network.interceptors.v.E(this.B, f21);
            in.swiggy.android.network.interceptors.v.B(this.B, f21);
        }
        if (j9 != 0) {
            this.B.setItemViewCacheSize(0);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, r51, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j7 & 24592) != 0) {
            kotlin.jvm.internal.m.X(this.B, i9);
        }
        this.D.h();
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.D.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 16384L;
        }
        this.D.t();
        this.z.t();
        C();
    }
}
