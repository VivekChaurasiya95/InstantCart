package in.swiggy.android.widget.stackedDiscovery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart_widgets_kit.bindingadapters.n;
import in.swiggy.android.mxn.GridWidgetOutline;
import in.swiggy.android.mxn.bindingadapters.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.widget.stackedDiscovery.animation.StackedDiscoveryAnimationCommand;
import in.swiggy.android.widget.stackedDiscovery.viewmodels.h;
import in.swiggy.android.widget.stackedDiscovery.viewmodels.l;
import in.swiggy.dls.im.componentkit.items.CreativeImage;
import in.swiggy.dls.im.componentkit.items.i;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public static final androidx.work.impl.model.z N;
    public static final SparseIntArray O;
    public final SwiggyCommonRecyclerView A;
    public final GridWidgetOutline B;
    public final FrameLayout C;
    public final b D;
    public final DlsTextView E;
    public final ConstraintLayout F;
    public final View G;
    public final View H;
    public final androidx.compose.runtime.internal.b I;
    public final DlsTextView J;
    public final CreativeImage K;
    public l L;
    public long M;
    public final Space w;
    public final ConstraintLayout x;
    public final androidx.compose.runtime.internal.b y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(18);
        N = zVar;
        zVar.Q(2, new String[]{"layout_stacked_discovery_tabs_grid"}, new int[]{12}, new int[]{in.swiggy.android.widget.stackedDiscovery.c.layout_stacked_discovery_tabs_grid});
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.title_shimmer, 8);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.footer_layout, 11);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.bottomBarrier, 13);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.title_bg, 14);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.title_contents_container, 15);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.title_leading_asset, 16);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.title_and_header_barrier, 17);
    }

    public c(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 18, N, O);
        Space space = (Space) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[11]);
        View view2 = (View) objArrX[4];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[10];
        GridWidgetOutline gridWidgetOutline = (GridWidgetOutline) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        b bVar2 = (b) objArrX[12];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[5];
        View view3 = (View) objArrX[14];
        View view4 = (View) objArrX[16];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[8]);
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        CreativeImage creativeImage = (CreativeImage) objArrX[3];
        super(10, view, gVar);
        this.w = space;
        this.x = constraintLayout;
        this.y = bVar;
        this.z = view2;
        this.A = swiggyCommonRecyclerView;
        this.B = gridWidgetOutline;
        this.C = frameLayout;
        this.D = bVar2;
        this.E = dlsTextView;
        this.F = constraintLayout2;
        this.G = view3;
        this.H = view4;
        this.I = bVar3;
        this.J = dlsTextView2;
        this.K = creativeImage;
        this.M = -1L;
        space.setTag(null);
        constraintLayout.setTag(null);
        bVar.f6555e = this;
        view2.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        gridWidgetOutline.setTag(null);
        frameLayout.setTag(null);
        if (bVar2 != null) {
            bVar2.f10148k = this;
        }
        dlsTextView.setTag(null);
        constraintLayout2.setTag(null);
        bVar3.f6555e = this;
        dlsTextView2.setTag(null);
        creativeImage.setTag(null);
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
                    this.M |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 512;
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
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.L = (l) obj;
        synchronized (this) {
            this.M |= FileUtils.ONE_KB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x021b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0220  */
    /* JADX WARN: Code duplicated, block: B:108:0x0229  */
    /* JADX WARN: Code duplicated, block: B:109:0x0230  */
    /* JADX WARN: Code duplicated, block: B:113:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x023c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0241  */
    /* JADX WARN: Code duplicated, block: B:119:0x024a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0255  */
    /* JADX WARN: Code duplicated, block: B:123:0x0257  */
    /* JADX WARN: Code duplicated, block: B:127:0x0262  */
    /* JADX WARN: Code duplicated, block: B:129:0x0266  */
    /* JADX WARN: Code duplicated, block: B:131:0x026b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0274  */
    /* JADX WARN: Code duplicated, block: B:135:0x027b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0287 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0289  */
    /* JADX WARN: Code duplicated, block: B:142:0x0295  */
    /* JADX WARN: Code duplicated, block: B:145:0x02a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:147:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:150:0x02b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:152:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:154:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:155:0x0307  */
    /* JADX WARN: Code duplicated, block: B:157:0x034c  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0200 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0202  */
    /* JADX WARN: Code duplicated, block: B:97:0x0208  */
    /* JADX WARN: Code duplicated, block: B:99:0x020f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [in.swiggy.android.widget.stackedDiscovery.databinding.b] */
    /* JADX WARN: Type inference failed for: r0v52, types: [android.view.View, androidx.constraintlayout.widget.ConstraintLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v54, types: [android.view.View, androidx.constraintlayout.widget.ConstraintLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r2v12, types: [in.swiggy.android.widget.stackedDiscovery.viewmodels.h] */
    /* JADX WARN: Type inference failed for: r2v120 */
    /* JADX WARN: Type inference failed for: r2v121 */
    /* JADX WARN: Type inference failed for: r2v122 */
    /* JADX WARN: Type inference failed for: r2v123 */
    /* JADX WARN: Type inference failed for: r2v124 */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.recyclerview.widget.b1] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [in.swiggy.android.widget.stackedDiscovery.animation.b] */
    /* JADX WARN: Type inference failed for: r2v25, types: [android.view.View$OnAttachStateChangeListener, in.swiggy.android.widget.stackedDiscovery.animation.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v37, types: [in.swiggy.android.dls.textview.TextColor] */
    /* JADX WARN: Type inference failed for: r2v38, types: [in.swiggy.android.dls.textview.TextStyleV2] */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v73, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v82, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [in.swiggy.android.listingkit.interfaces.l] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v9, types: [in.swiggy.android.widget.stackedDiscovery.animation.g] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [androidx.databinding.q] */
    /* JADX WARN: Type inference failed for: r4v22, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [in.swiggy.android.widget.stackedDiscovery.animation.StackedDiscoveryAnimationCommand] */
    /* JADX WARN: Type inference failed for: r4v6, types: [in.swiggy.android.widget.stackedDiscovery.animation.StackedDiscoveryAnimationCommand] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r53v9 */
    /* JADX WARN: Type inference failed for: r73v0 */
    /* JADX WARN: Type inference failed for: r73v1 */
    /* JADX WARN: Type inference failed for: r73v5 */
    /* JADX WARN: Type inference failed for: r86v0, types: [androidx.databinding.z, in.swiggy.android.widget.stackedDiscovery.databinding.c] */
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
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        HashMap map;
        long j6;
        in.swiggy.android.mxn.f fVar;
        ?? r14;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        HashMap map2;
        Object obj5;
        ?? r73;
        i iVar;
        Object obj6;
        String str;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        boolean z3;
        int i13;
        boolean z4;
        boolean z5;
        int i14;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object obj12;
        int i15;
        int i16;
        Object obj13;
        Object obj14;
        int i17;
        long j7;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        ?? r4;
        Object obj19;
        Object obj20;
        Object obj21;
        boolean z11;
        Object obj22;
        ?? r2;
        boolean z12;
        ?? r3;
        ?? r5;
        ?? r6;
        ?? r7;
        Object obj23;
        ?? r8;
        ?? r9;
        ?? r10;
        boolean z13;
        in.swiggy.android.mxn.grid.nativemxn.c cVar;
        in.swiggy.android.widget.stackedDiscovery.utils.c cVar2;
        in.swiggy.android.mxn.grid.nativemxn.b bVar;
        List list;
        int i18;
        Object obj24;
        int i19;
        Object obj25;
        synchronized (this) {
            j2 = this.M;
            this.M = 0L;
        }
        l lVar = this.L;
        if ((4091 & j2) != 0) {
            if ((j2 & 3073) == 0) {
                i14 = 0;
            } else {
                ObservableInt observableInt = lVar != null ? lVar.A0 : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i14 = observableInt.b;
                } else {
                    i14 = 0;
                }
            }
            long j8 = j2 & 3072;
            j3 = 32768;
            if (j8 != 0) {
                if (lVar != null) {
                    in.swiggy.android.mxn.grid.nativemxn.c cVarU0 = lVar.U0();
                    j4 = 3200;
                    bVar = (in.swiggy.android.mxn.grid.nativemxn.b) lVar.V1.getF87262a();
                    z13 = lVar.R;
                    j5 = 3136;
                    iVar = (i) lVar.Y1.getF87262a();
                    list = lVar.T;
                    map = null;
                    in.swiggy.android.mxn.f fVar2 = (in.swiggy.android.mxn.f) lVar.W1.getF87262a();
                    String str2 = lVar.V;
                    cVar2 = lVar.D;
                    if (cVar2 == null) {
                        Intrinsics.l("stackedDiscoveryViewMapperV2");
                        throw null;
                    }
                    z2 = lVar.S;
                    fVar = fVar2;
                    cVar = cVarU0;
                    str = str2;
                } else {
                    j4 = 3200;
                    j5 = 3136;
                    map = null;
                    z2 = false;
                    z13 = false;
                    cVar = null;
                    fVar = null;
                    cVar2 = null;
                    bVar = null;
                    iVar = null;
                    list = null;
                    str = null;
                }
                if (j8 != 0) {
                    j2 |= z13 ? 8192L : 4096L;
                }
                if ((j2 & 3072) != 0) {
                    j2 = z2 ? j2 | 524288 : j2 | 262144;
                }
                if (cVar != null) {
                    int i20 = cVar.f59439d;
                    int i21 = cVar.f59442g;
                    int i22 = cVar.f59443h;
                    int i23 = cVar.f59438c;
                    int i24 = cVar.f59437a;
                    i5 = cVar.b;
                    i18 = i23;
                    i9 = i20;
                    i10 = i21;
                    i8 = cVar.f59440e;
                    i2 = i22;
                    i17 = i24;
                } else {
                    i18 = 0;
                    i5 = 0;
                    i17 = 0;
                    i2 = 0;
                    i8 = 0;
                    i10 = 0;
                    i9 = 0;
                }
                i6 = i18;
                if (bVar != null) {
                    obj7 = bVar.b;
                    int i25 = bVar.f59435f;
                    i12 = bVar.f59434e;
                    obj24 = bVar.f59432c;
                    i3 = bVar.f59433d;
                    String str3 = bVar.f59431a;
                    i4 = bVar.f59436g;
                    obj25 = str3;
                    i19 = i25;
                } else {
                    obj7 = map;
                    Object obj26 = obj7;
                    obj24 = obj26;
                    i19 = 0;
                    i4 = 0;
                    i12 = 0;
                    i3 = 0;
                    obj25 = obj26;
                }
                i11 = z13 ? 4 : 8;
                i13 = i19;
                if (list != null) {
                    obj9 = (String) (1 >= list.size() ? map : list.get(1));
                    obj10 = (String) (list.size() <= 0 ? map : list.get(0));
                    obj6 = (String) (2 >= list.size() ? map : list.get(2));
                } else {
                    obj6 = map;
                    obj9 = obj6;
                    obj10 = obj9;
                }
                map2 = cVar2 != null ? (HashMap) cVar2.f78596c.getF87262a() : map;
                j2 = j2;
                obj13 = obj25;
                obj14 = obj24;
            } else {
                j4 = 3200;
                j5 = 3136;
                map = null;
                map2 = null;
                fVar = null;
                iVar = null;
                obj6 = null;
                str = null;
                obj7 = null;
                obj13 = null;
                obj14 = null;
                obj9 = null;
                obj10 = null;
                i17 = 0;
                i2 = 0;
                i8 = 0;
                i10 = 0;
                z2 = false;
                i4 = 0;
                i11 = 0;
                i9 = 0;
                i6 = 0;
                i12 = 0;
                i3 = 0;
                i13 = 0;
                i5 = 0;
            }
            if ((j2 & 3330) != 0) {
                j7 = j2;
                if (lVar != null) {
                    r10 = lVar.P;
                    r9 = lVar.W;
                } else {
                    HashMap map3 = map;
                    r9 = map3;
                    r10 = map3;
                }
                i7 = i17;
                R(1, r10);
                R(8, r9);
                obj15 = r10 != 0 ? (in.swiggy.android.widget.stackedDiscovery.animation.g) r10.e() : map;
                obj16 = r9 != 0 ? (StackedDiscoveryAnimationCommand) r9.e() : map;
            } else {
                j7 = j2;
                i7 = i17;
                obj15 = map;
                obj16 = obj15;
            }
            if ((j7 & 3080) != 0) {
                if (lVar != null) {
                    ObservableBoolean observableBoolean = lVar.c0;
                    obj23 = lVar.C0;
                    r8 = observableBoolean;
                } else {
                    HashMap map4 = map;
                    obj23 = map4;
                    r8 = map4;
                }
                R(3, r8);
                obj17 = obj23;
                if (r8 != 0) {
                    z5 = r8.b;
                    obj18 = obj23;
                }
                if ((j7 & 3088) != 0) {
                    if (lVar != null) {
                        r7 = lVar.Y;
                    } else {
                        r7 = map;
                    }
                    T(4, r7);
                    r4 = r7;
                } else {
                    r4 = map;
                }
                if ((j7 & 3104) != 0) {
                    if (lVar != null) {
                        r6 = lVar.X;
                    } else {
                        r6 = map;
                    }
                    obj4 = obj16;
                    R(5, r6);
                    if (r6 != 0) {
                        obj19 = (h) r6.e();
                    }
                    if ((j7 & j5) != 0) {
                        if (lVar != null) {
                            r5 = lVar.Z;
                        } else {
                            r5 = map;
                        }
                        obj20 = obj19;
                        R(6, r5);
                        if (r5 != 0) {
                            obj21 = (in.swiggy.android.mvvm.base.a) r5.e();
                        } else {
                            obj21 = map;
                        }
                        z11 = obj21 != null;
                        if ((j7 & j4) != 0) {
                            obj3 = obj21;
                            if (lVar != null) {
                                r3 = lVar.e1;
                            } else {
                                r3 = map;
                            }
                            z4 = z11;
                            R(7, r3);
                            if (r3 != 0) {
                                obj22 = (in.swiggy.android.commonsui.rv.d) r3.e();
                            }
                            if ((j7 & 3584) != 0) {
                                if (lVar != null) {
                                    ObservableBoolean observableBoolean2 = lVar.p0;
                                    z12 = lVar.Q;
                                    r2 = observableBoolean2;
                                } else {
                                    r2 = map;
                                    z12 = false;
                                }
                                R(9, r2);
                                if ((j7 & 3072) != 0) {
                                    if (z12) {
                                        j7 |= 32768;
                                    } else {
                                        j7 |= 16384;
                                    }
                                }
                                if ((j7 & 3584) != 0) {
                                    if (z12) {
                                        j7 |= 131072;
                                    } else {
                                        j7 |= 65536;
                                    }
                                }
                                if (r2 != 0) {
                                    boolean z14 = r2.b;
                                    r73 = r4;
                                    i2 = i2;
                                    i14 = i14;
                                    fVar = fVar;
                                    i4 = i4;
                                    iVar = iVar;
                                    obj6 = obj6;
                                    str = str;
                                    z5 = z5;
                                    i9 = i9;
                                    obj7 = obj7;
                                    r14 = obj13;
                                    i12 = i12;
                                    obj8 = obj14;
                                    i5 = i5;
                                    obj9 = obj9;
                                    obj10 = obj10;
                                    obj11 = obj18;
                                    obj4 = obj4;
                                    z4 = z4;
                                    obj2 = obj22;
                                    map2 = map2;
                                    i10 = i10;
                                    z2 = z2;
                                    i6 = i6;
                                    i7 = i7;
                                    obj3 = obj3;
                                    i8 = i8;
                                    i13 = i13;
                                    z = z12;
                                    long j9 = j7;
                                    z3 = z14;
                                    i3 = i3;
                                    obj = obj20;
                                    obj5 = obj15;
                                    j6 = j9;
                                } else {
                                    obj2 = obj22;
                                    z = z12;
                                }
                            } else {
                                obj2 = obj22;
                                z = false;
                            }
                            Object obj27 = obj20;
                            obj5 = obj15;
                            j6 = j7;
                            obj = obj27;
                            z3 = false;
                            r14 = obj13;
                            r73 = r4;
                            obj8 = obj14;
                            obj11 = obj18;
                        } else {
                            obj3 = obj21;
                            z4 = z11;
                        }
                        obj22 = map;
                        if ((j7 & 3584) != 0) {
                            if (lVar != null) {
                                ObservableBoolean observableBoolean3 = lVar.p0;
                                z12 = lVar.Q;
                                r2 = observableBoolean3;
                            } else {
                                r2 = map;
                                z12 = false;
                            }
                            R(9, r2);
                            if ((j7 & 3072) != 0) {
                                if (z12) {
                                    j7 |= 32768;
                                } else {
                                    j7 |= 16384;
                                }
                            }
                            if ((j7 & 3584) != 0) {
                                if (z12) {
                                    j7 |= 131072;
                                } else {
                                    j7 |= 65536;
                                }
                            }
                            if (r2 != 0) {
                                boolean z15 = r2.b;
                                r73 = r4;
                                i2 = i2;
                                i14 = i14;
                                fVar = fVar;
                                i4 = i4;
                                iVar = iVar;
                                obj6 = obj6;
                                str = str;
                                z5 = z5;
                                i9 = i9;
                                obj7 = obj7;
                                r14 = obj13;
                                i12 = i12;
                                obj8 = obj14;
                                i5 = i5;
                                obj9 = obj9;
                                obj10 = obj10;
                                obj11 = obj18;
                                obj4 = obj4;
                                z4 = z4;
                                obj2 = obj22;
                                map2 = map2;
                                i10 = i10;
                                z2 = z2;
                                i6 = i6;
                                i7 = i7;
                                obj3 = obj3;
                                i8 = i8;
                                i13 = i13;
                                z = z12;
                                long j10 = j7;
                                z3 = z15;
                                i3 = i3;
                                obj = obj20;
                                obj5 = obj15;
                                j6 = j10;
                            } else {
                                obj2 = obj22;
                                z = z12;
                            }
                        } else {
                            obj2 = obj22;
                            z = false;
                        }
                        Object obj28 = obj20;
                        obj5 = obj15;
                        j6 = j7;
                        obj = obj28;
                        z3 = false;
                        r14 = obj13;
                        r73 = r4;
                        obj8 = obj14;
                        obj11 = obj18;
                    } else {
                        obj20 = obj19;
                        obj21 = map;
                    }
                    if ((j7 & j4) != 0) {
                        obj3 = obj21;
                        if (lVar != null) {
                            r3 = lVar.e1;
                        } else {
                            r3 = map;
                        }
                        z4 = z11;
                        R(7, r3);
                        if (r3 != 0) {
                            obj22 = (in.swiggy.android.commonsui.rv.d) r3.e();
                        }
                        if ((j7 & 3584) != 0) {
                            if (lVar != null) {
                                ObservableBoolean observableBoolean4 = lVar.p0;
                                z12 = lVar.Q;
                                r2 = observableBoolean4;
                            } else {
                                r2 = map;
                                z12 = false;
                            }
                            R(9, r2);
                            if ((j7 & 3072) != 0) {
                                if (z12) {
                                    j7 |= 32768;
                                } else {
                                    j7 |= 16384;
                                }
                            }
                            if ((j7 & 3584) != 0) {
                                if (z12) {
                                    j7 |= 131072;
                                } else {
                                    j7 |= 65536;
                                }
                            }
                            if (r2 != 0) {
                                boolean z16 = r2.b;
                                r73 = r4;
                                i2 = i2;
                                i14 = i14;
                                fVar = fVar;
                                i4 = i4;
                                iVar = iVar;
                                obj6 = obj6;
                                str = str;
                                z5 = z5;
                                i9 = i9;
                                obj7 = obj7;
                                r14 = obj13;
                                i12 = i12;
                                obj8 = obj14;
                                i5 = i5;
                                obj9 = obj9;
                                obj10 = obj10;
                                obj11 = obj18;
                                obj4 = obj4;
                                z4 = z4;
                                obj2 = obj22;
                                map2 = map2;
                                i10 = i10;
                                z2 = z2;
                                i6 = i6;
                                i7 = i7;
                                obj3 = obj3;
                                i8 = i8;
                                i13 = i13;
                                z = z12;
                                long j11 = j7;
                                z3 = z16;
                                i3 = i3;
                                obj = obj20;
                                obj5 = obj15;
                                j6 = j11;
                            } else {
                                obj2 = obj22;
                                z = z12;
                            }
                        } else {
                            obj2 = obj22;
                            z = false;
                        }
                        Object obj29 = obj20;
                        obj5 = obj15;
                        j6 = j7;
                        obj = obj29;
                        z3 = false;
                        r14 = obj13;
                        r73 = r4;
                        obj8 = obj14;
                        obj11 = obj18;
                    } else {
                        obj3 = obj21;
                        z4 = z11;
                    }
                    obj22 = map;
                    if ((j7 & 3584) != 0) {
                        if (lVar != null) {
                            ObservableBoolean observableBoolean5 = lVar.p0;
                            z12 = lVar.Q;
                            r2 = observableBoolean5;
                        } else {
                            r2 = map;
                            z12 = false;
                        }
                        R(9, r2);
                        if ((j7 & 3072) != 0) {
                            if (z12) {
                                j7 |= 32768;
                            } else {
                                j7 |= 16384;
                            }
                        }
                        if ((j7 & 3584) != 0) {
                            if (z12) {
                                j7 |= 131072;
                            } else {
                                j7 |= 65536;
                            }
                        }
                        if (r2 != 0) {
                            boolean z17 = r2.b;
                            r73 = r4;
                            i2 = i2;
                            i14 = i14;
                            fVar = fVar;
                            i4 = i4;
                            iVar = iVar;
                            obj6 = obj6;
                            str = str;
                            z5 = z5;
                            i9 = i9;
                            obj7 = obj7;
                            r14 = obj13;
                            i12 = i12;
                            obj8 = obj14;
                            i5 = i5;
                            obj9 = obj9;
                            obj10 = obj10;
                            obj11 = obj18;
                            obj4 = obj4;
                            z4 = z4;
                            obj2 = obj22;
                            map2 = map2;
                            i10 = i10;
                            z2 = z2;
                            i6 = i6;
                            i7 = i7;
                            obj3 = obj3;
                            i8 = i8;
                            i13 = i13;
                            z = z12;
                            long j12 = j7;
                            z3 = z17;
                            i3 = i3;
                            obj = obj20;
                            obj5 = obj15;
                            j6 = j12;
                        } else {
                            obj2 = obj22;
                            z = z12;
                        }
                    } else {
                        obj2 = obj22;
                        z = false;
                    }
                    Object obj210 = obj20;
                    obj5 = obj15;
                    j6 = j7;
                    obj = obj210;
                    z3 = false;
                    r14 = obj13;
                    r73 = r4;
                    obj8 = obj14;
                    obj11 = obj18;
                } else {
                    obj4 = obj16;
                }
                obj19 = map;
                if ((j7 & j5) != 0) {
                    if (lVar != null) {
                        r5 = lVar.Z;
                    } else {
                        r5 = map;
                    }
                    obj20 = obj19;
                    R(6, r5);
                    if (r5 != 0) {
                        obj21 = (in.swiggy.android.mvvm.base.a) r5.e();
                    } else {
                        obj21 = map;
                    }
                    if (obj21 != null) {
                    }
                    if ((j7 & j4) != 0) {
                        obj3 = obj21;
                        if (lVar != null) {
                            r3 = lVar.e1;
                        } else {
                            r3 = map;
                        }
                        z4 = z11;
                        R(7, r3);
                        if (r3 != 0) {
                            obj22 = (in.swiggy.android.commonsui.rv.d) r3.e();
                        }
                        if ((j7 & 3584) != 0) {
                            if (lVar != null) {
                                ObservableBoolean observableBoolean6 = lVar.p0;
                                z12 = lVar.Q;
                                r2 = observableBoolean6;
                            } else {
                                r2 = map;
                                z12 = false;
                            }
                            R(9, r2);
                            if ((j7 & 3072) != 0) {
                                if (z12) {
                                    j7 |= 32768;
                                } else {
                                    j7 |= 16384;
                                }
                            }
                            if ((j7 & 3584) != 0) {
                                if (z12) {
                                    j7 |= 131072;
                                } else {
                                    j7 |= 65536;
                                }
                            }
                            if (r2 != 0) {
                                boolean z18 = r2.b;
                                r73 = r4;
                                i2 = i2;
                                i14 = i14;
                                fVar = fVar;
                                i4 = i4;
                                iVar = iVar;
                                obj6 = obj6;
                                str = str;
                                z5 = z5;
                                i9 = i9;
                                obj7 = obj7;
                                r14 = obj13;
                                i12 = i12;
                                obj8 = obj14;
                                i5 = i5;
                                obj9 = obj9;
                                obj10 = obj10;
                                obj11 = obj18;
                                obj4 = obj4;
                                z4 = z4;
                                obj2 = obj22;
                                map2 = map2;
                                i10 = i10;
                                z2 = z2;
                                i6 = i6;
                                i7 = i7;
                                obj3 = obj3;
                                i8 = i8;
                                i13 = i13;
                                z = z12;
                                long j13 = j7;
                                z3 = z18;
                                i3 = i3;
                                obj = obj20;
                                obj5 = obj15;
                                j6 = j13;
                            } else {
                                obj2 = obj22;
                                z = z12;
                            }
                        } else {
                            obj2 = obj22;
                            z = false;
                        }
                        Object obj211 = obj20;
                        obj5 = obj15;
                        j6 = j7;
                        obj = obj211;
                        z3 = false;
                        r14 = obj13;
                        r73 = r4;
                        obj8 = obj14;
                        obj11 = obj18;
                    } else {
                        obj3 = obj21;
                        z4 = z11;
                    }
                    obj22 = map;
                    if ((j7 & 3584) != 0) {
                        if (lVar != null) {
                            ObservableBoolean observableBoolean7 = lVar.p0;
                            z12 = lVar.Q;
                            r2 = observableBoolean7;
                        } else {
                            r2 = map;
                            z12 = false;
                        }
                        R(9, r2);
                        if ((j7 & 3072) != 0) {
                            if (z12) {
                                j7 |= 32768;
                            } else {
                                j7 |= 16384;
                            }
                        }
                        if ((j7 & 3584) != 0) {
                            if (z12) {
                                j7 |= 131072;
                            } else {
                                j7 |= 65536;
                            }
                        }
                        if (r2 != 0) {
                            boolean z19 = r2.b;
                            r73 = r4;
                            i2 = i2;
                            i14 = i14;
                            fVar = fVar;
                            i4 = i4;
                            iVar = iVar;
                            obj6 = obj6;
                            str = str;
                            z5 = z5;
                            i9 = i9;
                            obj7 = obj7;
                            r14 = obj13;
                            i12 = i12;
                            obj8 = obj14;
                            i5 = i5;
                            obj9 = obj9;
                            obj10 = obj10;
                            obj11 = obj18;
                            obj4 = obj4;
                            z4 = z4;
                            obj2 = obj22;
                            map2 = map2;
                            i10 = i10;
                            z2 = z2;
                            i6 = i6;
                            i7 = i7;
                            obj3 = obj3;
                            i8 = i8;
                            i13 = i13;
                            z = z12;
                            long j14 = j7;
                            z3 = z19;
                            i3 = i3;
                            obj = obj20;
                            obj5 = obj15;
                            j6 = j14;
                        } else {
                            obj2 = obj22;
                            z = z12;
                        }
                    } else {
                        obj2 = obj22;
                        z = false;
                    }
                    Object obj212 = obj20;
                    obj5 = obj15;
                    j6 = j7;
                    obj = obj212;
                    z3 = false;
                    r14 = obj13;
                    r73 = r4;
                    obj8 = obj14;
                    obj11 = obj18;
                } else {
                    obj20 = obj19;
                    obj21 = map;
                }
                if ((j7 & j4) != 0) {
                    obj3 = obj21;
                    if (lVar != null) {
                        r3 = lVar.e1;
                    } else {
                        r3 = map;
                    }
                    z4 = z11;
                    R(7, r3);
                    if (r3 != 0) {
                        obj22 = (in.swiggy.android.commonsui.rv.d) r3.e();
                    }
                    if ((j7 & 3584) != 0) {
                        if (lVar != null) {
                            ObservableBoolean observableBoolean8 = lVar.p0;
                            z12 = lVar.Q;
                            r2 = observableBoolean8;
                        } else {
                            r2 = map;
                            z12 = false;
                        }
                        R(9, r2);
                        if ((j7 & 3072) != 0) {
                            if (z12) {
                                j7 |= 32768;
                            } else {
                                j7 |= 16384;
                            }
                        }
                        if ((j7 & 3584) != 0) {
                            if (z12) {
                                j7 |= 131072;
                            } else {
                                j7 |= 65536;
                            }
                        }
                        if (r2 != 0) {
                            boolean z110 = r2.b;
                            r73 = r4;
                            i2 = i2;
                            i14 = i14;
                            fVar = fVar;
                            i4 = i4;
                            iVar = iVar;
                            obj6 = obj6;
                            str = str;
                            z5 = z5;
                            i9 = i9;
                            obj7 = obj7;
                            r14 = obj13;
                            i12 = i12;
                            obj8 = obj14;
                            i5 = i5;
                            obj9 = obj9;
                            obj10 = obj10;
                            obj11 = obj18;
                            obj4 = obj4;
                            z4 = z4;
                            obj2 = obj22;
                            map2 = map2;
                            i10 = i10;
                            z2 = z2;
                            i6 = i6;
                            i7 = i7;
                            obj3 = obj3;
                            i8 = i8;
                            i13 = i13;
                            z = z12;
                            long j15 = j7;
                            z3 = z110;
                            i3 = i3;
                            obj = obj20;
                            obj5 = obj15;
                            j6 = j15;
                        } else {
                            obj2 = obj22;
                            z = z12;
                        }
                    } else {
                        obj2 = obj22;
                        z = false;
                    }
                    Object obj213 = obj20;
                    obj5 = obj15;
                    j6 = j7;
                    obj = obj213;
                    z3 = false;
                    r14 = obj13;
                    r73 = r4;
                    obj8 = obj14;
                    obj11 = obj18;
                } else {
                    obj3 = obj21;
                    z4 = z11;
                }
                obj22 = map;
                if ((j7 & 3584) != 0) {
                    if (lVar != null) {
                        ObservableBoolean observableBoolean9 = lVar.p0;
                        z12 = lVar.Q;
                        r2 = observableBoolean9;
                    } else {
                        r2 = map;
                        z12 = false;
                    }
                    R(9, r2);
                    if ((j7 & 3072) != 0) {
                        if (z12) {
                            j7 |= 32768;
                        } else {
                            j7 |= 16384;
                        }
                    }
                    if ((j7 & 3584) != 0) {
                        if (z12) {
                            j7 |= 131072;
                        } else {
                            j7 |= 65536;
                        }
                    }
                    if (r2 != 0) {
                        boolean z111 = r2.b;
                        r73 = r4;
                        i2 = i2;
                        i14 = i14;
                        fVar = fVar;
                        i4 = i4;
                        iVar = iVar;
                        obj6 = obj6;
                        str = str;
                        z5 = z5;
                        i9 = i9;
                        obj7 = obj7;
                        r14 = obj13;
                        i12 = i12;
                        obj8 = obj14;
                        i5 = i5;
                        obj9 = obj9;
                        obj10 = obj10;
                        obj11 = obj18;
                        obj4 = obj4;
                        z4 = z4;
                        obj2 = obj22;
                        map2 = map2;
                        i10 = i10;
                        z2 = z2;
                        i6 = i6;
                        i7 = i7;
                        obj3 = obj3;
                        i8 = i8;
                        i13 = i13;
                        z = z12;
                        long j16 = j7;
                        z3 = z111;
                        i3 = i3;
                        obj = obj20;
                        obj5 = obj15;
                        j6 = j16;
                    } else {
                        obj2 = obj22;
                        z = z12;
                    }
                } else {
                    obj2 = obj22;
                    z = false;
                }
                Object obj214 = obj20;
                obj5 = obj15;
                j6 = j7;
                obj = obj214;
                z3 = false;
                r14 = obj13;
                r73 = r4;
                obj8 = obj14;
                obj11 = obj18;
            } else {
                obj15 = obj15;
                obj17 = map;
            }
            z5 = false;
            obj18 = obj17;
            if ((j7 & 3088) != 0) {
                if (lVar != null) {
                    r7 = lVar.Y;
                } else {
                    r7 = map;
                }
                T(4, r7);
                r4 = r7;
            } else {
                r4 = map;
            }
            if ((j7 & 3104) != 0) {
                if (lVar != null) {
                    r6 = lVar.X;
                } else {
                    r6 = map;
                }
                obj4 = obj16;
                R(5, r6);
                if (r6 != 0) {
                    obj19 = (h) r6.e();
                }
                if ((j7 & j5) != 0) {
                    if (lVar != null) {
                        r5 = lVar.Z;
                    } else {
                        r5 = map;
                    }
                    obj20 = obj19;
                    R(6, r5);
                    if (r5 != 0) {
                        obj21 = (in.swiggy.android.mvvm.base.a) r5.e();
                    } else {
                        obj21 = map;
                    }
                    if (obj21 != null) {
                    }
                    if ((j7 & j4) != 0) {
                        obj3 = obj21;
                        if (lVar != null) {
                            r3 = lVar.e1;
                        } else {
                            r3 = map;
                        }
                        z4 = z11;
                        R(7, r3);
                        if (r3 != 0) {
                            obj22 = (in.swiggy.android.commonsui.rv.d) r3.e();
                        }
                        if ((j7 & 3584) != 0) {
                            if (lVar != null) {
                                ObservableBoolean observableBoolean10 = lVar.p0;
                                z12 = lVar.Q;
                                r2 = observableBoolean10;
                            } else {
                                r2 = map;
                                z12 = false;
                            }
                            R(9, r2);
                            if ((j7 & 3072) != 0) {
                                if (z12) {
                                    j7 |= 32768;
                                } else {
                                    j7 |= 16384;
                                }
                            }
                            if ((j7 & 3584) != 0) {
                                if (z12) {
                                    j7 |= 131072;
                                } else {
                                    j7 |= 65536;
                                }
                            }
                            if (r2 != 0) {
                                boolean z112 = r2.b;
                                r73 = r4;
                                i2 = i2;
                                i14 = i14;
                                fVar = fVar;
                                i4 = i4;
                                iVar = iVar;
                                obj6 = obj6;
                                str = str;
                                z5 = z5;
                                i9 = i9;
                                obj7 = obj7;
                                r14 = obj13;
                                i12 = i12;
                                obj8 = obj14;
                                i5 = i5;
                                obj9 = obj9;
                                obj10 = obj10;
                                obj11 = obj18;
                                obj4 = obj4;
                                z4 = z4;
                                obj2 = obj22;
                                map2 = map2;
                                i10 = i10;
                                z2 = z2;
                                i6 = i6;
                                i7 = i7;
                                obj3 = obj3;
                                i8 = i8;
                                i13 = i13;
                                z = z12;
                                long j17 = j7;
                                z3 = z112;
                                i3 = i3;
                                obj = obj20;
                                obj5 = obj15;
                                j6 = j17;
                            } else {
                                obj2 = obj22;
                                z = z12;
                            }
                        } else {
                            obj2 = obj22;
                            z = false;
                        }
                        Object obj215 = obj20;
                        obj5 = obj15;
                        j6 = j7;
                        obj = obj215;
                        z3 = false;
                        r14 = obj13;
                        r73 = r4;
                        obj8 = obj14;
                        obj11 = obj18;
                    } else {
                        obj3 = obj21;
                        z4 = z11;
                    }
                    obj22 = map;
                    if ((j7 & 3584) != 0) {
                        if (lVar != null) {
                            ObservableBoolean observableBoolean11 = lVar.p0;
                            z12 = lVar.Q;
                            r2 = observableBoolean11;
                        } else {
                            r2 = map;
                            z12 = false;
                        }
                        R(9, r2);
                        if ((j7 & 3072) != 0) {
                            if (z12) {
                                j7 |= 32768;
                            } else {
                                j7 |= 16384;
                            }
                        }
                        if ((j7 & 3584) != 0) {
                            if (z12) {
                                j7 |= 131072;
                            } else {
                                j7 |= 65536;
                            }
                        }
                        if (r2 != 0) {
                            boolean z113 = r2.b;
                            r73 = r4;
                            i2 = i2;
                            i14 = i14;
                            fVar = fVar;
                            i4 = i4;
                            iVar = iVar;
                            obj6 = obj6;
                            str = str;
                            z5 = z5;
                            i9 = i9;
                            obj7 = obj7;
                            r14 = obj13;
                            i12 = i12;
                            obj8 = obj14;
                            i5 = i5;
                            obj9 = obj9;
                            obj10 = obj10;
                            obj11 = obj18;
                            obj4 = obj4;
                            z4 = z4;
                            obj2 = obj22;
                            map2 = map2;
                            i10 = i10;
                            z2 = z2;
                            i6 = i6;
                            i7 = i7;
                            obj3 = obj3;
                            i8 = i8;
                            i13 = i13;
                            z = z12;
                            long j18 = j7;
                            z3 = z113;
                            i3 = i3;
                            obj = obj20;
                            obj5 = obj15;
                            j6 = j18;
                        } else {
                            obj2 = obj22;
                            z = z12;
                        }
                    } else {
                        obj2 = obj22;
                        z = false;
                    }
                    Object obj216 = obj20;
                    obj5 = obj15;
                    j6 = j7;
                    obj = obj216;
                    z3 = false;
                    r14 = obj13;
                    r73 = r4;
                    obj8 = obj14;
                    obj11 = obj18;
                } else {
                    obj20 = obj19;
                    obj21 = map;
                }
                if ((j7 & j4) != 0) {
                    obj3 = obj21;
                    if (lVar != null) {
                        r3 = lVar.e1;
                    } else {
                        r3 = map;
                    }
                    z4 = z11;
                    R(7, r3);
                    if (r3 != 0) {
                        obj22 = (in.swiggy.android.commonsui.rv.d) r3.e();
                    }
                    if ((j7 & 3584) != 0) {
                        if (lVar != null) {
                            ObservableBoolean observableBoolean12 = lVar.p0;
                            z12 = lVar.Q;
                            r2 = observableBoolean12;
                        } else {
                            r2 = map;
                            z12 = false;
                        }
                        R(9, r2);
                        if ((j7 & 3072) != 0) {
                            if (z12) {
                                j7 |= 32768;
                            } else {
                                j7 |= 16384;
                            }
                        }
                        if ((j7 & 3584) != 0) {
                            if (z12) {
                                j7 |= 131072;
                            } else {
                                j7 |= 65536;
                            }
                        }
                        if (r2 != 0) {
                            boolean z114 = r2.b;
                            r73 = r4;
                            i2 = i2;
                            i14 = i14;
                            fVar = fVar;
                            i4 = i4;
                            iVar = iVar;
                            obj6 = obj6;
                            str = str;
                            z5 = z5;
                            i9 = i9;
                            obj7 = obj7;
                            r14 = obj13;
                            i12 = i12;
                            obj8 = obj14;
                            i5 = i5;
                            obj9 = obj9;
                            obj10 = obj10;
                            obj11 = obj18;
                            obj4 = obj4;
                            z4 = z4;
                            obj2 = obj22;
                            map2 = map2;
                            i10 = i10;
                            z2 = z2;
                            i6 = i6;
                            i7 = i7;
                            obj3 = obj3;
                            i8 = i8;
                            i13 = i13;
                            z = z12;
                            long j19 = j7;
                            z3 = z114;
                            i3 = i3;
                            obj = obj20;
                            obj5 = obj15;
                            j6 = j19;
                        } else {
                            obj2 = obj22;
                            z = z12;
                        }
                    } else {
                        obj2 = obj22;
                        z = false;
                    }
                    Object obj217 = obj20;
                    obj5 = obj15;
                    j6 = j7;
                    obj = obj217;
                    z3 = false;
                    r14 = obj13;
                    r73 = r4;
                    obj8 = obj14;
                    obj11 = obj18;
                } else {
                    obj3 = obj21;
                    z4 = z11;
                }
                obj22 = map;
                if ((j7 & 3584) != 0) {
                    if (lVar != null) {
                        ObservableBoolean observableBoolean13 = lVar.p0;
                        z12 = lVar.Q;
                        r2 = observableBoolean13;
                    } else {
                        r2 = map;
                        z12 = false;
                    }
                    R(9, r2);
                    if ((j7 & 3072) != 0) {
                        if (z12) {
                            j7 |= 32768;
                        } else {
                            j7 |= 16384;
                        }
                    }
                    if ((j7 & 3584) != 0) {
                        if (z12) {
                            j7 |= 131072;
                        } else {
                            j7 |= 65536;
                        }
                    }
                    if (r2 != 0) {
                        boolean z115 = r2.b;
                        r73 = r4;
                        i2 = i2;
                        i14 = i14;
                        fVar = fVar;
                        i4 = i4;
                        iVar = iVar;
                        obj6 = obj6;
                        str = str;
                        z5 = z5;
                        i9 = i9;
                        obj7 = obj7;
                        r14 = obj13;
                        i12 = i12;
                        obj8 = obj14;
                        i5 = i5;
                        obj9 = obj9;
                        obj10 = obj10;
                        obj11 = obj18;
                        obj4 = obj4;
                        z4 = z4;
                        obj2 = obj22;
                        map2 = map2;
                        i10 = i10;
                        z2 = z2;
                        i6 = i6;
                        i7 = i7;
                        obj3 = obj3;
                        i8 = i8;
                        i13 = i13;
                        z = z12;
                        long j110 = j7;
                        z3 = z115;
                        i3 = i3;
                        obj = obj20;
                        obj5 = obj15;
                        j6 = j110;
                    } else {
                        obj2 = obj22;
                        z = z12;
                    }
                } else {
                    obj2 = obj22;
                    z = false;
                }
                Object obj218 = obj20;
                obj5 = obj15;
                j6 = j7;
                obj = obj218;
                z3 = false;
                r14 = obj13;
                r73 = r4;
                obj8 = obj14;
                obj11 = obj18;
            } else {
                obj4 = obj16;
            }
            obj19 = map;
            if ((j7 & j5) != 0) {
                if (lVar != null) {
                    r5 = lVar.Z;
                } else {
                    r5 = map;
                }
                obj20 = obj19;
                R(6, r5);
                if (r5 != 0) {
                    obj21 = (in.swiggy.android.mvvm.base.a) r5.e();
                } else {
                    obj21 = map;
                }
                if (obj21 != null) {
                }
                if ((j7 & j4) != 0) {
                    obj3 = obj21;
                    if (lVar != null) {
                        r3 = lVar.e1;
                    } else {
                        r3 = map;
                    }
                    z4 = z11;
                    R(7, r3);
                    if (r3 != 0) {
                        obj22 = (in.swiggy.android.commonsui.rv.d) r3.e();
                    }
                    if ((j7 & 3584) != 0) {
                        if (lVar != null) {
                            ObservableBoolean observableBoolean14 = lVar.p0;
                            z12 = lVar.Q;
                            r2 = observableBoolean14;
                        } else {
                            r2 = map;
                            z12 = false;
                        }
                        R(9, r2);
                        if ((j7 & 3072) != 0) {
                            if (z12) {
                                j7 |= 32768;
                            } else {
                                j7 |= 16384;
                            }
                        }
                        if ((j7 & 3584) != 0) {
                            if (z12) {
                                j7 |= 131072;
                            } else {
                                j7 |= 65536;
                            }
                        }
                        if (r2 != 0) {
                            boolean z116 = r2.b;
                            r73 = r4;
                            i2 = i2;
                            i14 = i14;
                            fVar = fVar;
                            i4 = i4;
                            iVar = iVar;
                            obj6 = obj6;
                            str = str;
                            z5 = z5;
                            i9 = i9;
                            obj7 = obj7;
                            r14 = obj13;
                            i12 = i12;
                            obj8 = obj14;
                            i5 = i5;
                            obj9 = obj9;
                            obj10 = obj10;
                            obj11 = obj18;
                            obj4 = obj4;
                            z4 = z4;
                            obj2 = obj22;
                            map2 = map2;
                            i10 = i10;
                            z2 = z2;
                            i6 = i6;
                            i7 = i7;
                            obj3 = obj3;
                            i8 = i8;
                            i13 = i13;
                            z = z12;
                            long j111 = j7;
                            z3 = z116;
                            i3 = i3;
                            obj = obj20;
                            obj5 = obj15;
                            j6 = j111;
                        } else {
                            obj2 = obj22;
                            z = z12;
                        }
                    } else {
                        obj2 = obj22;
                        z = false;
                    }
                    Object obj219 = obj20;
                    obj5 = obj15;
                    j6 = j7;
                    obj = obj219;
                    z3 = false;
                    r14 = obj13;
                    r73 = r4;
                    obj8 = obj14;
                    obj11 = obj18;
                } else {
                    obj3 = obj21;
                    z4 = z11;
                }
                obj22 = map;
                if ((j7 & 3584) != 0) {
                    if (lVar != null) {
                        ObservableBoolean observableBoolean15 = lVar.p0;
                        z12 = lVar.Q;
                        r2 = observableBoolean15;
                    } else {
                        r2 = map;
                        z12 = false;
                    }
                    R(9, r2);
                    if ((j7 & 3072) != 0) {
                        if (z12) {
                            j7 |= 32768;
                        } else {
                            j7 |= 16384;
                        }
                    }
                    if ((j7 & 3584) != 0) {
                        if (z12) {
                            j7 |= 131072;
                        } else {
                            j7 |= 65536;
                        }
                    }
                    if (r2 != 0) {
                        boolean z117 = r2.b;
                        r73 = r4;
                        i2 = i2;
                        i14 = i14;
                        fVar = fVar;
                        i4 = i4;
                        iVar = iVar;
                        obj6 = obj6;
                        str = str;
                        z5 = z5;
                        i9 = i9;
                        obj7 = obj7;
                        r14 = obj13;
                        i12 = i12;
                        obj8 = obj14;
                        i5 = i5;
                        obj9 = obj9;
                        obj10 = obj10;
                        obj11 = obj18;
                        obj4 = obj4;
                        z4 = z4;
                        obj2 = obj22;
                        map2 = map2;
                        i10 = i10;
                        z2 = z2;
                        i6 = i6;
                        i7 = i7;
                        obj3 = obj3;
                        i8 = i8;
                        i13 = i13;
                        z = z12;
                        long j112 = j7;
                        z3 = z117;
                        i3 = i3;
                        obj = obj20;
                        obj5 = obj15;
                        j6 = j112;
                    } else {
                        obj2 = obj22;
                        z = z12;
                    }
                } else {
                    obj2 = obj22;
                    z = false;
                }
                Object obj2110 = obj20;
                obj5 = obj15;
                j6 = j7;
                obj = obj2110;
                z3 = false;
                r14 = obj13;
                r73 = r4;
                obj8 = obj14;
                obj11 = obj18;
            } else {
                obj20 = obj19;
                obj21 = map;
            }
            if ((j7 & j4) != 0) {
                obj3 = obj21;
                if (lVar != null) {
                    r3 = lVar.e1;
                } else {
                    r3 = map;
                }
                z4 = z11;
                R(7, r3);
                if (r3 != 0) {
                    obj22 = (in.swiggy.android.commonsui.rv.d) r3.e();
                }
                if ((j7 & 3584) != 0) {
                    if (lVar != null) {
                        ObservableBoolean observableBoolean16 = lVar.p0;
                        z12 = lVar.Q;
                        r2 = observableBoolean16;
                    } else {
                        r2 = map;
                        z12 = false;
                    }
                    R(9, r2);
                    if ((j7 & 3072) != 0) {
                        if (z12) {
                            j7 |= 32768;
                        } else {
                            j7 |= 16384;
                        }
                    }
                    if ((j7 & 3584) != 0) {
                        if (z12) {
                            j7 |= 131072;
                        } else {
                            j7 |= 65536;
                        }
                    }
                    if (r2 != 0) {
                        boolean z118 = r2.b;
                        r73 = r4;
                        i2 = i2;
                        i14 = i14;
                        fVar = fVar;
                        i4 = i4;
                        iVar = iVar;
                        obj6 = obj6;
                        str = str;
                        z5 = z5;
                        i9 = i9;
                        obj7 = obj7;
                        r14 = obj13;
                        i12 = i12;
                        obj8 = obj14;
                        i5 = i5;
                        obj9 = obj9;
                        obj10 = obj10;
                        obj11 = obj18;
                        obj4 = obj4;
                        z4 = z4;
                        obj2 = obj22;
                        map2 = map2;
                        i10 = i10;
                        z2 = z2;
                        i6 = i6;
                        i7 = i7;
                        obj3 = obj3;
                        i8 = i8;
                        i13 = i13;
                        z = z12;
                        long j113 = j7;
                        z3 = z118;
                        i3 = i3;
                        obj = obj20;
                        obj5 = obj15;
                        j6 = j113;
                    } else {
                        obj2 = obj22;
                        z = z12;
                    }
                } else {
                    obj2 = obj22;
                    z = false;
                }
                Object obj2111 = obj20;
                obj5 = obj15;
                j6 = j7;
                obj = obj2111;
                z3 = false;
                r14 = obj13;
                r73 = r4;
                obj8 = obj14;
                obj11 = obj18;
            } else {
                obj3 = obj21;
                z4 = z11;
            }
            obj22 = map;
            if ((j7 & 3584) != 0) {
                if (lVar != null) {
                    ObservableBoolean observableBoolean17 = lVar.p0;
                    z12 = lVar.Q;
                    r2 = observableBoolean17;
                } else {
                    r2 = map;
                    z12 = false;
                }
                R(9, r2);
                if ((j7 & 3072) != 0) {
                    if (z12) {
                        j7 |= 32768;
                    } else {
                        j7 |= 16384;
                    }
                }
                if ((j7 & 3584) != 0) {
                    if (z12) {
                        j7 |= 131072;
                    } else {
                        j7 |= 65536;
                    }
                }
                if (r2 != 0) {
                    boolean z119 = r2.b;
                    r73 = r4;
                    i2 = i2;
                    i14 = i14;
                    fVar = fVar;
                    i4 = i4;
                    iVar = iVar;
                    obj6 = obj6;
                    str = str;
                    z5 = z5;
                    i9 = i9;
                    obj7 = obj7;
                    r14 = obj13;
                    i12 = i12;
                    obj8 = obj14;
                    i5 = i5;
                    obj9 = obj9;
                    obj10 = obj10;
                    obj11 = obj18;
                    obj4 = obj4;
                    z4 = z4;
                    obj2 = obj22;
                    map2 = map2;
                    i10 = i10;
                    z2 = z2;
                    i6 = i6;
                    i7 = i7;
                    obj3 = obj3;
                    i8 = i8;
                    i13 = i13;
                    z = z12;
                    long j114 = j7;
                    z3 = z119;
                    i3 = i3;
                    obj = obj20;
                    obj5 = obj15;
                    j6 = j114;
                } else {
                    obj2 = obj22;
                    z = z12;
                }
            } else {
                obj2 = obj22;
                z = false;
            }
            Object obj2112 = obj20;
            obj5 = obj15;
            j6 = j7;
            obj = obj2112;
            z3 = false;
            r14 = obj13;
            r73 = r4;
            obj8 = obj14;
            obj11 = obj18;
        } else {
            j3 = 32768;
            j4 = 3200;
            j5 = 3136;
            map = null;
            j6 = j2;
            fVar = null;
            r14 = 0;
            obj = null;
            obj2 = null;
            obj3 = null;
            obj4 = null;
            map2 = null;
            obj5 = null;
            r73 = 0;
            iVar = null;
            obj6 = null;
            str = null;
            obj7 = null;
            obj8 = null;
            obj9 = null;
            obj10 = null;
            obj11 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            z = false;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z2 = false;
            z3 = false;
            i13 = 0;
            z4 = false;
            z5 = false;
            i14 = 0;
        }
        if ((j6 & j3) != 0) {
            z6 = !(lVar != null ? lVar.U : false);
        } else {
            z6 = false;
        }
        if ((j6 & 524288) != 0) {
            z7 = !(r14 != 0 ? r14.isEmpty() : false);
        } else {
            z7 = false;
        }
        boolean z20 = (j6 & 131072) != 0 ? !z3 : false;
        long j20 = j6 & 3072;
        if (j20 != 0) {
            if (!z) {
                z6 = false;
            }
            if (!z2) {
                z7 = false;
            }
            boolean z21 = z7;
            z9 = z6;
            z8 = z21;
        } else {
            z8 = false;
            z9 = false;
        }
        long j21 = j6 & 3584;
        if (j21 != 0) {
            if (!z) {
                z20 = false;
            }
            z10 = z20;
        } else {
            z10 = false;
        }
        if (j20 != 0) {
            boolean z22 = z8;
            m.d(this.w, i11);
            ?? r0 = this.x;
            r0.getClass();
            if (z9) {
                i15 = i12;
                if (Intrinsics.e(r0.getTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_stubs_inflated), Boolean.TRUE) || r0.getTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable) != null) {
                    i16 = i3;
                } else {
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    i16 = i3;
                    in.swiggy.android.splashrevamped.helper.e eVar = new in.swiggy.android.splashrevamped.helper.e(14, (Object) r0, ref$ObjectRef);
                    ref$ObjectRef.f87429a = eVar;
                    r0.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable, eVar);
                    Object obj30 = ref$ObjectRef.f87429a;
                    if (obj30 == null) {
                        Intrinsics.l("preInflation");
                        throw null;
                    }
                    if (!r0.post((Runnable) obj30)) {
                        obj12 = null;
                        r0.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable, null);
                    }
                }
                obj12 = null;
            } else {
                Object tag = r0.getTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable);
                i15 = i12;
                ?? r13 = tag instanceof Runnable ? (Runnable) tag : map;
                if (r13 == 0) {
                    i16 = i3;
                    obj12 = map;
                } else {
                    r0.removeCallbacks(r13);
                    obj12 = map;
                    r0.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable, obj12);
                    i16 = i3;
                }
            }
            com.facebook.appevents.c.z0(this.z, z);
            v.F(this.A, i10);
            v.A(this.A, i2);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, map2, false, false, null, null, 0, 0, null, false, null);
            this.B.setDataModel(fVar);
            this.C.setBackgroundColor(i7);
            v.E(this.C, i5);
            v.F(this.C, i6);
            v.B(this.C, i9);
            v.A(this.C, i8);
            v.A(this.D.f10142e, i4);
            com.bumptech.glide.d.y0(this.E, r14);
            androidx.compose.foundation.text.contextmenu.internal.z.T(this.E, i16);
            in.swiggy.android.mvvm.bindingadapters.b.A0(this.E, i15);
            androidx.compose.foundation.text.contextmenu.internal.z.S(this.E, i13);
            com.facebook.appevents.c.z0(this.E, z22);
            com.facebook.appevents.c.e0(this.E, obj8);
            in.swiggy.android.commons.utils.c.X(this.E, obj7);
            n.a(this.E, obj10, obj9, obj6);
            com.facebook.appevents.c.z0(this.F, z);
            com.bumptech.glide.d.y0(this.J, str);
            this.K.setDataModel(iVar);
        } else {
            obj12 = map;
        }
        if ((j6 & 3330) != 0) {
            ?? r1 = this.x;
            r1.getClass();
            Object tag2 = r1.getTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_animation_binding);
            ?? r11 = tag2 instanceof in.swiggy.android.widget.stackedDiscovery.animation.b ? (in.swiggy.android.widget.stackedDiscovery.animation.b) tag2 : obj12;
            if (obj5 != null && obj4 != null) {
                ?? r12 = obj5;
                if ((r11 != 0 ? r11.f78562a : obj12) == r12) {
                    r11.d(obj4);
                } else {
                    ?? r15 = obj4;
                    c cVar3 = (c) androidx.databinding.h.c(r1);
                    if (cVar3 != null) {
                        if (r11 != 0) {
                            r11.a();
                        }
                        ?? bVar2 = new in.swiggy.android.widget.stackedDiscovery.animation.b(cVar3, r12);
                        r1.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_animation_binding, bVar2);
                        r1.addOnAttachStateChangeListener(bVar2);
                        bVar2.d(r15);
                    } else if (r11 != 0) {
                        r11.a();
                    }
                }
            } else if (r11 != 0) {
                r11.a();
            }
        }
        if ((j6 & j5) != 0) {
            if (!this.y.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z4);
            }
            if (this.y.m()) {
                ((z) this.y.b).N(225, obj3);
            }
        }
        if ((j6 & 3088) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, r73);
        }
        if ((j6 & j4) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.v0(this.A, obj2);
        }
        if (j21 != 0) {
            boolean z23 = z3;
            com.facebook.appevents.c.z0(this.A, z23);
            com.facebook.appevents.c.z0(this.D.f10142e, z23);
            if (!this.I.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.I.f6552a, z10);
            }
            CreativeImage creativeImage = this.K;
            creativeImage.getClass();
            creativeImage.post(new androidx.camera.camera2.interop.a(creativeImage, z23, 9));
        }
        if ((j6 & 3073) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.A, i14);
        }
        if ((j6 & 2048) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.A, false);
            com.facebook.appevents.c.n0(this.A, true);
            if (this.I.m()) {
                ((z) this.I.b).N(160, Float.valueOf(15.0f));
            }
        }
        if ((j6 & 3080) != 0) {
            w.u(this.A, obj11, z5);
        }
        if ((j6 & 3104) != 0) {
            this.D.Z(obj);
        }
        this.D.h();
        z zVar = (z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.I.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.M != 0) {
                    return true;
                }
                return this.D.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = 2048L;
        }
        this.D.t();
        C();
    }
}
