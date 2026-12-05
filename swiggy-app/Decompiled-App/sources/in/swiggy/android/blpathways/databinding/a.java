package in.swiggy.android.blpathways.databinding;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.compose.foundation.gestures.k0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.databinding.z;
import in.swiggy.android.blpathways.view.AdaptiveBlPathwaysTabRow;
import in.swiggy.android.blpathways.view.BlPathwaysFadeContainer;
import in.swiggy.android.blpathways.view.BlPathwaysIndicatorView;
import in.swiggy.android.blpathways.view.j;
import in.swiggy.android.blpathways.view.n;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends z {
    public static final /* synthetic */ int B = 0;
    public long A;
    public final View w;
    public final BlPathwaysIndicatorView x;
    public final AdaptiveBlPathwaysTabRow y;
    public in.swiggy.android.blpathways.viewmodel.f z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        View view2 = (View) objArrX[1];
        BlPathwaysIndicatorView blPathwaysIndicatorView = (BlPathwaysIndicatorView) objArrX[2];
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = (AdaptiveBlPathwaysTabRow) objArrX[3];
        this.w = view2;
        this.x = blPathwaysIndicatorView;
        this.y = adaptiveBlPathwaysTabRow;
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        ((BlPathwaysFadeContainer) objArrX[0]).setTag(null);
        this.y.setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.blpathways.viewmodel.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.blpathways.viewmodel.f fVar) {
        this.z = fVar;
        synchronized (this) {
            this.A |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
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
        int i2;
        boolean z;
        int i3;
        ColorDrawable colorDrawable;
        k0 k0Var;
        q qVar;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableFloat observableFloat;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.blpathways.viewmodel.f fVar = this.z;
        long j6 = 255 & j2;
        int i4 = 0;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            k0Var = ((j2 & 192) == 0 || fVar == null) ? null : fVar.y;
            if ((j2 & 193) != 0) {
                j4 = 224;
                ObservableInt observableInt2 = fVar != null ? fVar.A : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                }
                if ((j2 & 194) == 0) {
                    z = false;
                } else {
                    if (fVar != null) {
                        observableBoolean = fVar.w;
                    } else {
                        observableBoolean = null;
                    }
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & 196) != 0) {
                    j5 = 208;
                    if (fVar != null) {
                        qVar = fVar.v;
                    } else {
                        qVar = null;
                    }
                    T(2, qVar);
                } else {
                    j5 = 208;
                    qVar = null;
                }
                if ((j2 & 200) != 0) {
                    if (fVar != null) {
                        observableFloat = fVar.E;
                    } else {
                        observableFloat = null;
                    }
                    j3 = 200;
                    R(3, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    }
                } else {
                    j3 = 200;
                }
                if ((j2 & j5) == 0) {
                    i3 = 0;
                } else {
                    if (fVar != null) {
                        observableInt = fVar.z;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j2 & j4) == 0) {
                    colorDrawable = null;
                } else {
                    if (fVar != null) {
                        observableField = fVar.D;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        colorDrawable = (ColorDrawable) observableField.e();
                    } else {
                        colorDrawable = null;
                    }
                }
            } else {
                j4 = 224;
            }
            i2 = 0;
            if ((j2 & 194) == 0) {
                z = false;
            } else {
                if (fVar != null) {
                    observableBoolean = fVar.w;
                } else {
                    observableBoolean = null;
                }
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 196) != 0) {
                j5 = 208;
                if (fVar != null) {
                    qVar = fVar.v;
                } else {
                    qVar = null;
                }
                T(2, qVar);
            } else {
                j5 = 208;
                qVar = null;
            }
            if ((j2 & 200) != 0) {
                if (fVar != null) {
                    observableFloat = fVar.E;
                } else {
                    observableFloat = null;
                }
                j3 = 200;
                R(3, observableFloat);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                }
            } else {
                j3 = 200;
            }
            if ((j2 & j5) == 0) {
                i3 = 0;
            } else {
                if (fVar != null) {
                    observableInt = fVar.z;
                } else {
                    observableInt = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & j4) == 0) {
                colorDrawable = null;
            } else {
                if (fVar != null) {
                    observableField = fVar.D;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    colorDrawable = (ColorDrawable) observableField.e();
                } else {
                    colorDrawable = null;
                }
            }
        } else {
            j3 = 200;
            j4 = 224;
            j5 = 208;
            i2 = 0;
            z = false;
            i3 = 0;
            colorDrawable = null;
            k0Var = null;
            qVar = null;
        }
        float f3 = f2;
        if ((j2 & j4) != 0) {
            this.w.setBackground(colorDrawable);
        }
        if ((j2 & j3) != 0) {
            this.w.setAlpha(f3);
        }
        if ((j2 & 193) != 0) {
            BlPathwaysIndicatorView blPathwaysIndicatorView = this.x;
            blPathwaysIndicatorView.getClass();
            blPathwaysIndicatorView.setIndicatorColor(i2);
            blPathwaysIndicatorView.postInvalidateOnAnimation();
        }
        if ((j2 & j5) != 0) {
            BlPathwaysIndicatorView blPathwaysIndicatorView2 = this.x;
            AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = this.y;
            blPathwaysIndicatorView2.getClass();
            adaptiveBlPathwaysTabRow.getClass();
            n nVarA = in.swiggy.android.utils.toolargetool.d.A(blPathwaysIndicatorView2);
            adaptiveBlPathwaysTabRow.setIndicatorController$blpathways(nVarA);
            nVarA.b = adaptiveBlPathwaysTabRow;
            nVarA.f(adaptiveBlPathwaysTabRow, i3);
            Integer num = nVarA.f30717c;
            boolean z2 = (num == null || num.intValue() == i3) ? false : true;
            nVarA.f30717c = Integer.valueOf(i3);
            nVarA.f30721g = z2;
            nVarA.f30716a.post(new j(i3, z2, nVarA, i4));
        }
        if ((j2 & 194) != 0) {
            m.e(this.y, Boolean.valueOf(z));
        }
        if ((j2 & 192) != 0) {
            AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow2 = this.y;
            adaptiveBlPathwaysTabRow2.getClass();
            k0 k0Var2 = adaptiveBlPathwaysTabRow2.f30657i;
            if (k0Var2 != k0Var) {
                if (k0Var2 != null) {
                    WeakReference weakReference = (WeakReference) k0Var2.f3388c;
                    if ((weakReference != null ? (in.swiggy.android.blpathways.viewmodel.a) weakReference.get() : null) == adaptiveBlPathwaysTabRow2) {
                        k0Var2.f3388c = null;
                    }
                }
                adaptiveBlPathwaysTabRow2.f30657i = k0Var;
                if (adaptiveBlPathwaysTabRow2.isAttachedToWindow() && k0Var != null) {
                    k0Var.f3388c = new WeakReference(adaptiveBlPathwaysTabRow2);
                    adaptiveBlPathwaysTabRow2.setVerticalIconScrollOffset(k0Var.b);
                }
            }
        }
        if ((j2 & 196) != 0) {
            AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow3 = this.y;
            adaptiveBlPathwaysTabRow3.getClass();
            adaptiveBlPathwaysTabRow3.setItems(qVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 128L;
        }
        C();
    }
}
