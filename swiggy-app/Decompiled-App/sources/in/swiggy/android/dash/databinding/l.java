package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.maps.MapView;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends androidx.databinding.z {
    public static final androidx.work.impl.model.z J;
    public static final SparseIntArray K;
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.dash.tracking.f C;
    public final ImageView D;
    public final ImageView E;
    public final DlsTextView F;
    public k G;
    public k H;
    public long I;
    public final FrameLayout w;
    public final j0 x;
    public final MapView y;
    public final IconTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        J = zVar;
        zVar.Q(0, new String[]{"layout_timeline_header"}, new int[]{8}, new int[]{in.swiggy.android.dash.i.layout_timeline_header});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.toolbar, 9);
        sparseIntArray.put(in.swiggy.android.dash.h.map, 10);
        sparseIntArray.put(in.swiggy.android.dash.h.blurred_background_image_view, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, J, K);
        FrameLayout frameLayout = (FrameLayout) objArrX[5];
        j0 j0Var = (j0) objArrX[8];
        MapView mapView = (MapView) objArrX[10];
        IconTextView iconTextView = (IconTextView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = frameLayout;
        this.x = j0Var;
        this.y = mapView;
        this.z = iconTextView;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.I = -1L;
        frameLayout.setTag(null);
        if (j0Var != null) {
            j0Var.f10148k = this;
        }
        ImageView imageView = (ImageView) objArrX[3];
        this.D = imageView;
        imageView.setTag(null);
        ImageView imageView2 = (ImageView) objArrX[4];
        this.E = imageView2;
        imageView2.setTag(null);
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        this.F = dlsTextView3;
        dlsTextView3.setTag(null);
        iconTextView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.dash.tracking.f) obj;
        synchronized (this) {
            this.I |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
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
        boolean z;
        k kVar;
        k kVar2;
        String str;
        in.swiggy.android.dash.timeline.header.a aVar;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.I;
            j3 = 0;
            this.I = 0L;
        }
        in.swiggy.android.dash.tracking.f fVar = this.C;
        in.swiggy.android.dash.timeline.header.a aVar2 = null;
        if ((30 & j2) != 0) {
            if ((j2 & 24) == 0 || fVar == null) {
                kVar = null;
                aVar = null;
                kVar2 = null;
            } else {
                kVar2 = this.G;
                if (kVar2 == null) {
                    kVar2 = new k(1);
                    this.G = kVar2;
                }
                kVar2.b = fVar;
                kVar = this.H;
                if (kVar == null) {
                    kVar = new k(0);
                    this.H = kVar;
                }
                kVar.b = fVar;
                aVar = fVar.P;
            }
            if ((j2 & 26) != j3) {
                j4 = 28;
                ObservableField observableField = fVar != null ? fVar.E : null;
                R(1, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                }
                if ((j2 & j4) == j3) {
                    aVar2 = aVar;
                    z = false;
                } else {
                    observableBoolean = fVar != null ? fVar.F : null;
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                        aVar2 = aVar;
                    } else {
                        aVar2 = aVar;
                        z = false;
                    }
                }
            } else {
                j4 = 28;
            }
            str = null;
            if ((j2 & j4) == j3) {
                aVar2 = aVar;
                z = false;
            } else {
                if (fVar != null) {
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                    aVar2 = aVar;
                } else {
                    aVar2 = aVar;
                    z = false;
                }
            }
        } else {
            j3 = 0;
            j4 = 28;
            z = false;
            kVar = null;
            kVar2 = null;
            str = null;
        }
        if ((j2 & 16) != j3) {
            FrameLayout frameLayout = this.w;
            frameLayout.getClass();
            frameLayout.setOnTouchListener(new in.swiggy.android.a(5));
            androidx.camera.core.impl.utils.executor.i.f0(this.F);
        }
        if ((j2 & 24) != j3) {
            this.x.Z(aVar2);
            com.facebook.appevents.c.o0(this.D, kVar2);
            com.facebook.appevents.c.o0(this.E, kVar);
            com.facebook.appevents.c.o0(this.z, kVar2);
        }
        if ((j2 & j4) != j3) {
            ImageView imageView = this.E;
            imageView.getClass();
            if (z) {
                imageView.setVisibility(0);
                imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).setListener(new in.swiggy.android.dash.binding.b(1)).start();
            } else {
                imageView.animate().scaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).scaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(imageView, 6)).start();
            }
        }
        if ((j2 & 26) != j3) {
            com.bumptech.glide.d.y0(this.A, str);
            com.bumptech.glide.d.y0(this.B, str);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 16L;
        }
        this.x.t();
        C();
    }
}
