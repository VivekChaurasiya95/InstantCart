package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z A;
    public final j1 w;
    public final f0 x;
    public in.swiggy.android.mxn.grid.viewmodels.a y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        A = zVar;
        zVar.Q(0, new String[]{"grid_image_item", "item_native_ad_view"}, new int[]{1, 2}, new int[]{in.swiggy.android.mxn.l.grid_image_item, in.swiggy.android.mxn.l.item_native_ad_view});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, A, null);
        j1 j1Var = (j1) objArrX[2];
        f0 f0Var = (f0) objArrX[1];
        this.w = j1Var;
        this.x = f0Var;
        this.z = -1L;
        if (j1Var != null) {
            j1Var.f10148k = this;
        }
        ((FrameLayout) objArrX[0]).setTag(null);
        if (f0Var != null) {
            f0Var.f10148k = this;
        }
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 16;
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
            this.z |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.mxn.grid.viewmodels.a) obj;
        synchronized (this) {
            this.z |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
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
        in.swiggy.android.mxn.grid.viewmodels.k kVar;
        int i2;
        int i3;
        in.swiggy.android.mxn.grid.viewmodels.d dVar;
        long j5;
        long j6;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        boolean z;
        long j7;
        ObservableBoolean observableBoolean2;
        boolean z2;
        long j8;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.a aVar = this.y;
        in.swiggy.android.mxn.grid.viewmodels.d dVar2 = null;
        kVar = null;
        in.swiggy.android.mxn.grid.viewmodels.k kVar2 = null;
        int i4 = 0;
        if ((252 & j2) != 0) {
            if ((j2 & 196) != 0) {
                ObservableField observableField2 = aVar != null ? aVar.r : null;
                j3 = 0;
                R(2, observableField2);
                if (observableField2 != null) {
                    dVar = (in.swiggy.android.mxn.grid.viewmodels.d) observableField2.e();
                }
                j5 = j2 & 200;
                if (j5 != j3) {
                    if (aVar != null) {
                        observableBoolean2 = aVar.p;
                    } else {
                        observableBoolean2 = null;
                    }
                    j4 = 224;
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                    if (j5 != j3) {
                        if (z2) {
                            j8 = 512;
                        } else {
                            j8 = 256;
                        }
                        j2 |= j8;
                    }
                    if (z2) {
                        i3 = 8;
                    }
                    j6 = j2 & 208;
                    if (j6 != j3) {
                        if (aVar != null) {
                            observableBoolean = aVar.o;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                        if (j6 != j3) {
                            if (z) {
                                j7 = 2048;
                            } else {
                                j7 = FileUtils.ONE_KB;
                            }
                            j2 |= j7;
                        }
                        if (!z) {
                            i4 = 8;
                        }
                    }
                    if ((j2 & j4) != j3) {
                        if (aVar != null) {
                            observableField = aVar.q;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            kVar2 = (in.swiggy.android.mxn.grid.viewmodels.k) observableField.e();
                        }
                    }
                    kVar = kVar2;
                    dVar2 = dVar;
                    i2 = i4;
                } else {
                    j4 = 224;
                }
                i3 = 0;
                j6 = j2 & 208;
                if (j6 != j3) {
                    if (aVar != null) {
                        observableBoolean = aVar.o;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j6 != j3) {
                        if (z) {
                            j7 = 2048;
                        } else {
                            j7 = FileUtils.ONE_KB;
                        }
                        j2 |= j7;
                    }
                    if (!z) {
                        i4 = 8;
                    }
                }
                if ((j2 & j4) != j3) {
                    if (aVar != null) {
                        observableField = aVar.q;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        kVar2 = (in.swiggy.android.mxn.grid.viewmodels.k) observableField.e();
                    }
                }
                kVar = kVar2;
                dVar2 = dVar;
                i2 = i4;
            } else {
                j3 = 0;
            }
            dVar = null;
            j5 = j2 & 200;
            if (j5 != j3) {
                if (aVar != null) {
                    observableBoolean2 = aVar.p;
                } else {
                    observableBoolean2 = null;
                }
                j4 = 224;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
                if (j5 != j3) {
                    if (z2) {
                        j8 = 512;
                    } else {
                        j8 = 256;
                    }
                    j2 |= j8;
                }
                if (z2) {
                    i3 = 8;
                }
                j6 = j2 & 208;
                if (j6 != j3) {
                    if (aVar != null) {
                        observableBoolean = aVar.o;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j6 != j3) {
                        if (z) {
                            j7 = 2048;
                        } else {
                            j7 = FileUtils.ONE_KB;
                        }
                        j2 |= j7;
                    }
                    if (!z) {
                        i4 = 8;
                    }
                }
                if ((j2 & j4) != j3) {
                    if (aVar != null) {
                        observableField = aVar.q;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        kVar2 = (in.swiggy.android.mxn.grid.viewmodels.k) observableField.e();
                    }
                }
                kVar = kVar2;
                dVar2 = dVar;
                i2 = i4;
            } else {
                j4 = 224;
            }
            i3 = 0;
            j6 = j2 & 208;
            if (j6 != j3) {
                if (aVar != null) {
                    observableBoolean = aVar.o;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j6 != j3) {
                    if (z) {
                        j7 = 2048;
                    } else {
                        j7 = FileUtils.ONE_KB;
                    }
                    j2 |= j7;
                }
                if (!z) {
                    i4 = 8;
                }
            }
            if ((j2 & j4) != j3) {
                if (aVar != null) {
                    observableField = aVar.q;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    kVar2 = (in.swiggy.android.mxn.grid.viewmodels.k) observableField.e();
                }
            }
            kVar = kVar2;
            dVar2 = dVar;
            i2 = i4;
        } else {
            j3 = 0;
            j4 = 224;
            kVar = null;
            i2 = 0;
            i3 = 0;
        }
        if ((j2 & 196) != j3) {
            this.w.Z(dVar2);
        }
        if ((j2 & 200) != j3) {
            kotlin.jvm.internal.m.d(this.w.f10142e, i3);
        }
        if ((j2 & j4) != j3) {
            this.x.Z(kVar);
        }
        if ((j2 & 208) != j3) {
            kotlin.jvm.internal.m.d(this.x.f10142e, i2);
        }
        this.x.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.x.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 128L;
        }
        this.x.t();
        this.w.t();
        C();
    }
}
