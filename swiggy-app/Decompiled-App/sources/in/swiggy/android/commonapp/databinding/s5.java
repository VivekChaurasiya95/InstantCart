package in.swiggy.android.commonapp.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;

/* JADX INFO: loaded from: classes4.dex */
public final class s5 extends androidx.databinding.z {
    public long A;
    public final /* synthetic */ int w;
    public final CroutonView x;
    public in.swiggy.android.mvvm.viewmodels.a0 y;
    public final FrameLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(androidx.databinding.g gVar, View view, int i2) {
        super(2, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
                CroutonView croutonView = (CroutonView) objArrX[1];
                super(2, view, gVar);
                this.x = croutonView;
                this.A = -1L;
                FrameLayout frameLayout = (FrameLayout) objArrX[0];
                this.z = frameLayout;
                frameLayout.setTag(null);
                croutonView.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 2, null, null);
                CroutonView croutonView2 = (CroutonView) objArrX2[1];
                this.x = croutonView2;
                this.A = -1L;
                FrameLayout frameLayout2 = (FrameLayout) objArrX2[0];
                this.z = frameLayout2;
                frameLayout2.setTag(null);
                croutonView2.setTag(null);
                K(view);
                t();
                break;
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.A |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.A |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.A |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.A |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.mvvm.viewmodels.a0) obj;
                synchronized (this) {
                    this.A |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.mvvm.viewmodels.a0) obj;
                synchronized (this) {
                    this.A |= 4;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6  */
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
        in.swiggy.dls.componentkit.basecrouton.models.i iVar;
        long j3;
        int i2;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar2;
        Drawable drawableQ = null;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar3 = null;
        drawableQ = null;
        boolean z = false;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.A;
                    this.A = 0L;
                    break;
                }
                in.swiggy.android.mvvm.viewmodels.a0 a0Var = this.y;
                if ((15 & j2) != 0) {
                    if ((j2 & 13) == 0) {
                        iVar = null;
                    } else {
                        ObservableField observableField = a0Var != null ? a0Var.t : null;
                        R(0, observableField);
                        if (observableField != null) {
                            iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField.e();
                        } else {
                            iVar = null;
                        }
                    }
                    long j4 = j2 & 14;
                    if (j4 != 0) {
                        ObservableBoolean observableBoolean = a0Var != null ? a0Var.o : null;
                        R(1, observableBoolean);
                        z = observableBoolean != null ? observableBoolean.b : false;
                        if (j4 != 0) {
                            j2 |= z ? 32L : 16L;
                        }
                        drawableQ = com.bumptech.glide.e.q(this.z.getContext(), z ? in.swiggy.dls.componentkit.f.dls_ck_gourmet_crouton_container_bg : in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg);
                    }
                } else {
                    iVar = null;
                }
                if ((14 & j2) != 0) {
                    in.swiggy.android.utils.m.k(this.z, drawableQ);
                }
                if ((j2 & 8) != 0) {
                    in.swiggy.android.utils.m.j(this.x);
                    CroutonView croutonView = this.x;
                    com.facebook.appevents.c.W(croutonView, croutonView.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_payment_options_page), null, null, null, null);
                }
                if ((j2 & 13) != 0) {
                    this.x.setDataModel(iVar);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j3 = this.A;
                    this.A = 0L;
                    break;
                }
                in.swiggy.android.mvvm.viewmodels.a0 a0Var2 = this.y;
                if ((15 & j3) != 0) {
                    if ((j3 & 13) == 0) {
                        iVar2 = null;
                    } else {
                        ObservableField observableField2 = a0Var2 != null ? a0Var2.s : null;
                        R(0, observableField2);
                        if (observableField2 != null) {
                            iVar2 = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField2.e();
                        } else {
                            iVar2 = null;
                        }
                    }
                    if ((j3 & 14) != 0) {
                        ObservableBoolean observableBoolean2 = a0Var2 != null ? a0Var2.o : null;
                        R(1, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z = observableBoolean2.b;
                        }
                    }
                    iVar3 = iVar2;
                }
                if ((j3 & 14) != 0) {
                    FrameLayout frameLayout = this.z;
                    frameLayout.getClass();
                    Context context = frameLayout.getContext();
                    context.getClass();
                    if (com.facebook.appevents.c.E(context)) {
                        i2 = in.swiggy.dls.componentkit.f.transparent_drawable;
                    } else {
                        i2 = z ? in.swiggy.dls.componentkit.f.dls_ck_gourmet_crouton_container_bg : in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg;
                    }
                    frameLayout.setBackgroundResource(i2);
                }
                if ((j3 & 8) != 0) {
                    in.swiggy.android.utils.m.j(this.x);
                    CroutonView croutonView2 = this.x;
                    com.facebook.appevents.c.W(croutonView2, croutonView2.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_refund__tracking_page), null, null, null, null);
                }
                if ((j3 & 13) != 0) {
                    this.x.setDataModel(iVar3);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.A != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.A != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.A = 8L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.A = 8L;
                    break;
                }
                C();
                return;
        }
    }
}
