package in.swiggy.android.foodcart.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dish.j;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.foodcart.i;
import in.swiggy.android.foodcartcommons.d;
import in.swiggy.android.foodcartcommons.f;
import in.swiggy.android.view.SwiggyButton;
import java.util.HashMap;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final androidx.work.impl.model.z P;
    public static final SparseIntArray Q;
    public final SwiggyButton A;
    public final CardView B;
    public final View C;
    public final View D;
    public final CardView E;
    public final CardView F;
    public final View G;
    public final DlsTextView H;
    public final RecyclerView I;
    public final DlsTextView J;
    public final DlsTextView K;
    public in.swiggy.android.foodcart.viewmodels.b L;
    public final ShapeableImageView M;
    public final ShapeableImageView N;
    public long O;
    public final ConstraintLayout w;
    public final View x;
    public final in.swiggy.android.foodcartcommons.databinding.a y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(20);
        P = zVar;
        zVar.Q(2, new String[]{"food_cart_crouton_wrapper"}, new int[]{16}, new int[]{d.food_cart_crouton_wrapper});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(i.restaurant_rating, 17);
        sparseIntArray.put(i.dot_view, 18);
        sparseIntArray.put(i.divider, 19);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(14, view, gVar);
        Object[] objArrX = z.x(gVar, view, 20, P, Q);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        View view2 = (View) objArrX[19];
        in.swiggy.android.foodcartcommons.databinding.a aVar = (in.swiggy.android.foodcartcommons.databinding.a) objArrX[16];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        SwiggyButton swiggyButton = (SwiggyButton) objArrX[14];
        CardView cardView = (CardView) objArrX[1];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        View view3 = (View) objArrX[5];
        View view4 = (View) objArrX[3];
        CardView cardView2 = (CardView) objArrX[10];
        CardView cardView3 = (CardView) objArrX[12];
        View view5 = (View) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        RecyclerView recyclerView = (RecyclerView) objArrX[15];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[9];
        this.w = constraintLayout;
        this.x = view2;
        this.y = aVar;
        this.z = dlsTextView;
        this.A = swiggyButton;
        this.B = cardView;
        this.C = view3;
        this.D = view4;
        this.E = cardView2;
        this.F = cardView3;
        this.G = view5;
        this.H = dlsTextView2;
        this.I = recyclerView;
        this.J = dlsTextView3;
        this.K = dlsTextView4;
        this.O = -1L;
        constraintLayout.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[11];
        this.M = shapeableImageView;
        shapeableImageView.setTag(null);
        ShapeableImageView shapeableImageView2 = (ShapeableImageView) objArrX[13];
        this.N = shapeableImageView2;
        shapeableImageView2.setTag(null);
        swiggyButton.setTag(null);
        cardView.setTag(null);
        coordinatorLayout.setTag(null);
        view3.setTag(null);
        view4.setTag(null);
        cardView2.setTag(null);
        cardView3.setTag(null);
        view5.setTag(null);
        dlsTextView2.setTag(null);
        recyclerView.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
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
                    this.O |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8192;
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
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.foodcart.viewmodels.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.foodcart.viewmodels.b bVar) {
        R(0, bVar);
        this.L = bVar;
        synchronized (this) {
            this.O |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0158  */
    /* JADX WARN: Code duplicated, block: B:108:0x015b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0161  */
    /* JADX WARN: Code duplicated, block: B:112:0x0164  */
    /* JADX WARN: Code duplicated, block: B:115:0x016c  */
    /* JADX WARN: Code duplicated, block: B:116:0x016f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0173  */
    /* JADX WARN: Code duplicated, block: B:121:0x017f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0183  */
    /* JADX WARN: Code duplicated, block: B:125:0x0188  */
    /* JADX WARN: Code duplicated, block: B:128:0x0192  */
    /* JADX WARN: Code duplicated, block: B:129:0x0199  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:156:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:165:0x0202  */
    /* JADX WARN: Code duplicated, block: B:169:0x020c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0217 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0219  */
    /* JADX WARN: Code duplicated, block: B:176:0x021e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0228  */
    /* JADX WARN: Code duplicated, block: B:181:0x024c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7 A[PHI: r2
  0x00d7: PHI (r2v18 long) = (r2v17 long), (r2v58 long) binds: [B:44:0x00b0, B:57:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0110  */
    /* JADX WARN: Code duplicated, block: B:85:0x0113  */
    /* JADX WARN: Code duplicated, block: B:88:0x011b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:92:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x012c  */
    /* JADX WARN: Code duplicated, block: B:94:0x012f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0138  */
    /* JADX WARN: Code duplicated, block: B:98:0x013f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        String str;
        String str2;
        com.google.android.material.shape.i iVar;
        Drawable drawable;
        k0 k0Var;
        Drawable drawable2;
        TextColor textColor;
        String str3;
        String str4;
        q qVar;
        String str5;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        int iIntValue;
        int i5;
        int i6;
        boolean z3;
        boolean z4;
        com.google.android.material.shape.i iVar2;
        com.google.android.material.shape.i iVar3;
        String str6;
        q qVar2;
        long j9;
        long j10;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        boolean z5;
        long j11;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableBoolean observableBoolean2;
        ObservableField observableField4;
        ObservableField observableField5;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        in.swiggy.android.foodcart.viewmodels.b bVar = this.L;
        if ((32751 & j2) != 0) {
            if ((j2 & 16385) == 0 || bVar == null) {
                j3 = 24577;
                drawable2 = null;
                textColor = null;
                iIntValue = 0;
            } else {
                drawable2 = (Drawable) bVar.X.getF87262a();
                j3 = 24577;
                iIntValue = ((Number) bVar.Y.getF87262a()).intValue();
                textColor = (TextColor) bVar.Z.getF87262a();
            }
            long j12 = j2 & 16387;
            i2 = 4;
            j4 = 20481;
            if (j12 != 0) {
                ObservableBoolean observableBoolean3 = bVar != null ? bVar.G : null;
                R(1, observableBoolean3);
                boolean z6 = observableBoolean3 != null ? observableBoolean3.b : false;
                if (j12 != 0) {
                    j2 |= z6 ? 16842752L : 8421376L;
                }
                i6 = z6 ? 4 : 0;
                i5 = z6 ? 0 : 4;
            } else {
                i5 = 0;
                i6 = 0;
            }
            j5 = 18433;
            if ((j2 & 16389) == 0) {
                str4 = null;
            } else {
                ObservableField observableField6 = bVar != null ? bVar.K : null;
                R(2, observableField6);
                if (observableField6 != null) {
                    str4 = (String) observableField6.e();
                } else {
                    str4 = null;
                }
            }
            long j13 = j2 & 16417;
            j6 = 17409;
            if (j13 == 0) {
                i3 = 0;
            } else {
                ObservableBoolean observableBoolean4 = bVar != null ? bVar.I : null;
                R(5, observableBoolean4);
                boolean z7 = observableBoolean4 != null ? observableBoolean4.b : false;
                if (j13 != 0) {
                    j2 |= z7 ? FileUtils.ONE_MB : 524288L;
                }
                if (z7) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
            }
            long j14 = j2 & 16449;
            if (j14 != 0) {
                ObservableBoolean observableBoolean5 = bVar != null ? bVar.T : null;
                j7 = 16897;
                R(6, observableBoolean5);
                boolean z8 = observableBoolean5 != null ? observableBoolean5.b : false;
                if (j14 != 0) {
                    j2 |= z8 ? 4194304L : 2097152L;
                }
                if (!z8) {
                    i4 = 4;
                }
                if ((j2 & 16513) == 0) {
                    str = null;
                } else {
                    if (bVar != null) {
                        observableField5 = bVar.R;
                    } else {
                        observableField5 = null;
                    }
                    R(7, observableField5);
                    if (observableField5 != null) {
                        str = (String) observableField5.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & 16641) == 0) {
                    str3 = null;
                } else {
                    if (bVar != null) {
                        observableField4 = bVar.M;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        str3 = (String) observableField4.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 17537) != 0 || bVar == null) {
                    drawable = null;
                } else {
                    drawable = bVar.O;
                }
                if ((j2 & 16393) != 0) {
                    if (bVar != null) {
                        k0Var = bVar.P;
                    } else {
                        k0Var = null;
                    }
                    if (k0Var != null) {
                        observableBoolean2 = k0Var.k2;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z3 = observableBoolean2.b;
                    } else {
                        z3 = false;
                    }
                    z4 = !z3;
                } else {
                    k0Var = null;
                    z3 = false;
                    z4 = false;
                }
                if ((j2 & j7) != 0) {
                    z = z3;
                    if (bVar != null) {
                        observableField3 = bVar.U;
                    } else {
                        observableField3 = null;
                    }
                    z2 = z4;
                    R(9, observableField3);
                    if (observableField3 != null) {
                        iVar2 = (com.google.android.material.shape.i) observableField3.e();
                    }
                    if ((j2 & 17409) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.Q;
                        } else {
                            observableField2 = null;
                        }
                        iVar3 = iVar2;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        }
                        if ((j2 & 18433) != 0) {
                            if (bVar != null) {
                                qVar2 = bVar.J;
                            } else {
                                qVar2 = null;
                            }
                            T(11, qVar2);
                        } else {
                            qVar2 = null;
                        }
                        j9 = j2 & 20481;
                        if (j9 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.S;
                            } else {
                                observableBoolean = null;
                            }
                            qVar = qVar2;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                            if (j9 != 0) {
                                if (z5) {
                                    j11 = 262144;
                                } else {
                                    j11 = 131072;
                                }
                                j2 |= j11;
                            }
                            if (z5) {
                            }
                            j10 = j2;
                            if ((j10 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.L;
                                } else {
                                    observableField = null;
                                }
                                j8 = j10;
                                R(13, observableField);
                                if (observableField != null) {
                                    com.google.android.material.shape.i iVar4 = iVar3;
                                    str5 = (String) observableField.e();
                                    iVar = iVar4;
                                }
                                str2 = str6;
                            } else {
                                j8 = j10;
                            }
                            iVar = iVar3;
                            str5 = null;
                            str2 = str6;
                        } else {
                            qVar = qVar2;
                        }
                        i2 = 0;
                        j10 = j2;
                        if ((j10 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.L;
                            } else {
                                observableField = null;
                            }
                            j8 = j10;
                            R(13, observableField);
                            if (observableField != null) {
                                com.google.android.material.shape.i iVar5 = iVar3;
                                str5 = (String) observableField.e();
                                iVar = iVar5;
                            }
                            str2 = str6;
                        } else {
                            j8 = j10;
                        }
                        iVar = iVar3;
                        str5 = null;
                        str2 = str6;
                    } else {
                        iVar3 = iVar2;
                    }
                    str6 = null;
                    if ((j2 & 18433) != 0) {
                        if (bVar != null) {
                            qVar2 = bVar.J;
                        } else {
                            qVar2 = null;
                        }
                        T(11, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    j9 = j2 & 20481;
                    if (j9 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.S;
                        } else {
                            observableBoolean = null;
                        }
                        qVar = qVar2;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                        if (j9 != 0) {
                            if (z5) {
                                j11 = 262144;
                            } else {
                                j11 = 131072;
                            }
                            j2 |= j11;
                        }
                        if (z5) {
                        }
                        j10 = j2;
                        if ((j10 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.L;
                            } else {
                                observableField = null;
                            }
                            j8 = j10;
                            R(13, observableField);
                            if (observableField != null) {
                                com.google.android.material.shape.i iVar6 = iVar3;
                                str5 = (String) observableField.e();
                                iVar = iVar6;
                            }
                            str2 = str6;
                        } else {
                            j8 = j10;
                        }
                        iVar = iVar3;
                        str5 = null;
                        str2 = str6;
                    } else {
                        qVar = qVar2;
                    }
                    i2 = 0;
                    j10 = j2;
                    if ((j10 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.L;
                        } else {
                            observableField = null;
                        }
                        j8 = j10;
                        R(13, observableField);
                        if (observableField != null) {
                            com.google.android.material.shape.i iVar7 = iVar3;
                            str5 = (String) observableField.e();
                            iVar = iVar7;
                        }
                        str2 = str6;
                    } else {
                        j8 = j10;
                    }
                    iVar = iVar3;
                    str5 = null;
                    str2 = str6;
                } else {
                    z = z3;
                    z2 = z4;
                }
                iVar2 = null;
                if ((j2 & 17409) != 0) {
                    if (bVar != null) {
                        observableField2 = bVar.Q;
                    } else {
                        observableField2 = null;
                    }
                    iVar3 = iVar2;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    }
                    if ((j2 & 18433) != 0) {
                        if (bVar != null) {
                            qVar2 = bVar.J;
                        } else {
                            qVar2 = null;
                        }
                        T(11, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    j9 = j2 & 20481;
                    if (j9 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.S;
                        } else {
                            observableBoolean = null;
                        }
                        qVar = qVar2;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                        if (j9 != 0) {
                            if (z5) {
                                j11 = 262144;
                            } else {
                                j11 = 131072;
                            }
                            j2 |= j11;
                        }
                        if (z5) {
                        }
                        j10 = j2;
                        if ((j10 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.L;
                            } else {
                                observableField = null;
                            }
                            j8 = j10;
                            R(13, observableField);
                            if (observableField != null) {
                                com.google.android.material.shape.i iVar8 = iVar3;
                                str5 = (String) observableField.e();
                                iVar = iVar8;
                            }
                            str2 = str6;
                        } else {
                            j8 = j10;
                        }
                        iVar = iVar3;
                        str5 = null;
                        str2 = str6;
                    } else {
                        qVar = qVar2;
                    }
                    i2 = 0;
                    j10 = j2;
                    if ((j10 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.L;
                        } else {
                            observableField = null;
                        }
                        j8 = j10;
                        R(13, observableField);
                        if (observableField != null) {
                            com.google.android.material.shape.i iVar9 = iVar3;
                            str5 = (String) observableField.e();
                            iVar = iVar9;
                        }
                        str2 = str6;
                    } else {
                        j8 = j10;
                    }
                    iVar = iVar3;
                    str5 = null;
                    str2 = str6;
                } else {
                    iVar3 = iVar2;
                }
                str6 = null;
                if ((j2 & 18433) != 0) {
                    if (bVar != null) {
                        qVar2 = bVar.J;
                    } else {
                        qVar2 = null;
                    }
                    T(11, qVar2);
                } else {
                    qVar2 = null;
                }
                j9 = j2 & 20481;
                if (j9 != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.S;
                    } else {
                        observableBoolean = null;
                    }
                    qVar = qVar2;
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                    if (j9 != 0) {
                        if (z5) {
                            j11 = 262144;
                        } else {
                            j11 = 131072;
                        }
                        j2 |= j11;
                    }
                    if (z5) {
                    }
                    j10 = j2;
                    if ((j10 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.L;
                        } else {
                            observableField = null;
                        }
                        j8 = j10;
                        R(13, observableField);
                        if (observableField != null) {
                            com.google.android.material.shape.i iVar10 = iVar3;
                            str5 = (String) observableField.e();
                            iVar = iVar10;
                        }
                        str2 = str6;
                    } else {
                        j8 = j10;
                    }
                    iVar = iVar3;
                    str5 = null;
                    str2 = str6;
                } else {
                    qVar = qVar2;
                }
                i2 = 0;
                j10 = j2;
                if ((j10 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.L;
                    } else {
                        observableField = null;
                    }
                    j8 = j10;
                    R(13, observableField);
                    if (observableField != null) {
                        com.google.android.material.shape.i iVar11 = iVar3;
                        str5 = (String) observableField.e();
                        iVar = iVar11;
                    }
                    str2 = str6;
                } else {
                    j8 = j10;
                }
                iVar = iVar3;
                str5 = null;
                str2 = str6;
            } else {
                j7 = 16897;
            }
            i4 = 0;
            if ((j2 & 16513) == 0) {
                str = null;
            } else {
                if (bVar != null) {
                    observableField5 = bVar.R;
                } else {
                    observableField5 = null;
                }
                R(7, observableField5);
                if (observableField5 != null) {
                    str = (String) observableField5.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 16641) == 0) {
                str3 = null;
            } else {
                if (bVar != null) {
                    observableField4 = bVar.M;
                } else {
                    observableField4 = null;
                }
                R(8, observableField4);
                if (observableField4 != null) {
                    str3 = (String) observableField4.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 17537) != 0) {
                drawable = null;
            } else {
                drawable = null;
            }
            if ((j2 & 16393) != 0) {
                if (bVar != null) {
                    k0Var = bVar.P;
                } else {
                    k0Var = null;
                }
                if (k0Var != null) {
                    observableBoolean2 = k0Var.k2;
                } else {
                    observableBoolean2 = null;
                }
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
                z4 = !z3;
            } else {
                k0Var = null;
                z3 = false;
                z4 = false;
            }
            if ((j2 & j7) != 0) {
                z = z3;
                if (bVar != null) {
                    observableField3 = bVar.U;
                } else {
                    observableField3 = null;
                }
                z2 = z4;
                R(9, observableField3);
                if (observableField3 != null) {
                    iVar2 = (com.google.android.material.shape.i) observableField3.e();
                }
                if ((j2 & 17409) != 0) {
                    if (bVar != null) {
                        observableField2 = bVar.Q;
                    } else {
                        observableField2 = null;
                    }
                    iVar3 = iVar2;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    }
                    if ((j2 & 18433) != 0) {
                        if (bVar != null) {
                            qVar2 = bVar.J;
                        } else {
                            qVar2 = null;
                        }
                        T(11, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    j9 = j2 & 20481;
                    if (j9 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.S;
                        } else {
                            observableBoolean = null;
                        }
                        qVar = qVar2;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                        if (j9 != 0) {
                            if (z5) {
                                j11 = 262144;
                            } else {
                                j11 = 131072;
                            }
                            j2 |= j11;
                        }
                        if (z5) {
                        }
                        j10 = j2;
                        if ((j10 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.L;
                            } else {
                                observableField = null;
                            }
                            j8 = j10;
                            R(13, observableField);
                            if (observableField != null) {
                                com.google.android.material.shape.i iVar12 = iVar3;
                                str5 = (String) observableField.e();
                                iVar = iVar12;
                            }
                            str2 = str6;
                        } else {
                            j8 = j10;
                        }
                        iVar = iVar3;
                        str5 = null;
                        str2 = str6;
                    } else {
                        qVar = qVar2;
                    }
                    i2 = 0;
                    j10 = j2;
                    if ((j10 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.L;
                        } else {
                            observableField = null;
                        }
                        j8 = j10;
                        R(13, observableField);
                        if (observableField != null) {
                            com.google.android.material.shape.i iVar13 = iVar3;
                            str5 = (String) observableField.e();
                            iVar = iVar13;
                        }
                        str2 = str6;
                    } else {
                        j8 = j10;
                    }
                    iVar = iVar3;
                    str5 = null;
                    str2 = str6;
                } else {
                    iVar3 = iVar2;
                }
                str6 = null;
                if ((j2 & 18433) != 0) {
                    if (bVar != null) {
                        qVar2 = bVar.J;
                    } else {
                        qVar2 = null;
                    }
                    T(11, qVar2);
                } else {
                    qVar2 = null;
                }
                j9 = j2 & 20481;
                if (j9 != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.S;
                    } else {
                        observableBoolean = null;
                    }
                    qVar = qVar2;
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                    if (j9 != 0) {
                        if (z5) {
                            j11 = 262144;
                        } else {
                            j11 = 131072;
                        }
                        j2 |= j11;
                    }
                    if (z5) {
                    }
                    j10 = j2;
                    if ((j10 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.L;
                        } else {
                            observableField = null;
                        }
                        j8 = j10;
                        R(13, observableField);
                        if (observableField != null) {
                            com.google.android.material.shape.i iVar14 = iVar3;
                            str5 = (String) observableField.e();
                            iVar = iVar14;
                        }
                        str2 = str6;
                    } else {
                        j8 = j10;
                    }
                    iVar = iVar3;
                    str5 = null;
                    str2 = str6;
                } else {
                    qVar = qVar2;
                }
                i2 = 0;
                j10 = j2;
                if ((j10 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.L;
                    } else {
                        observableField = null;
                    }
                    j8 = j10;
                    R(13, observableField);
                    if (observableField != null) {
                        com.google.android.material.shape.i iVar15 = iVar3;
                        str5 = (String) observableField.e();
                        iVar = iVar15;
                    }
                    str2 = str6;
                } else {
                    j8 = j10;
                }
                iVar = iVar3;
                str5 = null;
                str2 = str6;
            } else {
                z = z3;
                z2 = z4;
            }
            iVar2 = null;
            if ((j2 & 17409) != 0) {
                if (bVar != null) {
                    observableField2 = bVar.Q;
                } else {
                    observableField2 = null;
                }
                iVar3 = iVar2;
                R(10, observableField2);
                if (observableField2 != null) {
                    str6 = (String) observableField2.e();
                }
                if ((j2 & 18433) != 0) {
                    if (bVar != null) {
                        qVar2 = bVar.J;
                    } else {
                        qVar2 = null;
                    }
                    T(11, qVar2);
                } else {
                    qVar2 = null;
                }
                j9 = j2 & 20481;
                if (j9 != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.S;
                    } else {
                        observableBoolean = null;
                    }
                    qVar = qVar2;
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                    if (j9 != 0) {
                        if (z5) {
                            j11 = 262144;
                        } else {
                            j11 = 131072;
                        }
                        j2 |= j11;
                    }
                    if (z5) {
                    }
                    j10 = j2;
                    if ((j10 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.L;
                        } else {
                            observableField = null;
                        }
                        j8 = j10;
                        R(13, observableField);
                        if (observableField != null) {
                            com.google.android.material.shape.i iVar16 = iVar3;
                            str5 = (String) observableField.e();
                            iVar = iVar16;
                        }
                        str2 = str6;
                    } else {
                        j8 = j10;
                    }
                    iVar = iVar3;
                    str5 = null;
                    str2 = str6;
                } else {
                    qVar = qVar2;
                }
                i2 = 0;
                j10 = j2;
                if ((j10 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.L;
                    } else {
                        observableField = null;
                    }
                    j8 = j10;
                    R(13, observableField);
                    if (observableField != null) {
                        com.google.android.material.shape.i iVar17 = iVar3;
                        str5 = (String) observableField.e();
                        iVar = iVar17;
                    }
                    str2 = str6;
                } else {
                    j8 = j10;
                }
                iVar = iVar3;
                str5 = null;
                str2 = str6;
            } else {
                iVar3 = iVar2;
            }
            str6 = null;
            if ((j2 & 18433) != 0) {
                if (bVar != null) {
                    qVar2 = bVar.J;
                } else {
                    qVar2 = null;
                }
                T(11, qVar2);
            } else {
                qVar2 = null;
            }
            j9 = j2 & 20481;
            if (j9 != 0) {
                if (bVar != null) {
                    observableBoolean = bVar.S;
                } else {
                    observableBoolean = null;
                }
                qVar = qVar2;
                R(12, observableBoolean);
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                } else {
                    z5 = false;
                }
                if (j9 != 0) {
                    if (z5) {
                        j11 = 262144;
                    } else {
                        j11 = 131072;
                    }
                    j2 |= j11;
                }
                if (z5) {
                }
                j10 = j2;
                if ((j10 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.L;
                    } else {
                        observableField = null;
                    }
                    j8 = j10;
                    R(13, observableField);
                    if (observableField != null) {
                        com.google.android.material.shape.i iVar18 = iVar3;
                        str5 = (String) observableField.e();
                        iVar = iVar18;
                    }
                    str2 = str6;
                } else {
                    j8 = j10;
                }
                iVar = iVar3;
                str5 = null;
                str2 = str6;
            } else {
                qVar = qVar2;
            }
            i2 = 0;
            j10 = j2;
            if ((j10 & j3) != 0) {
                if (bVar != null) {
                    observableField = bVar.L;
                } else {
                    observableField = null;
                }
                j8 = j10;
                R(13, observableField);
                if (observableField != null) {
                    com.google.android.material.shape.i iVar19 = iVar3;
                    str5 = (String) observableField.e();
                    iVar = iVar19;
                }
                str2 = str6;
            } else {
                j8 = j10;
            }
            iVar = iVar3;
            str5 = null;
            str2 = str6;
        } else {
            j3 = 24577;
            j4 = 20481;
            j5 = 18433;
            j6 = 17409;
            j7 = 16897;
            j8 = j2;
            str = null;
            str2 = null;
            iVar = null;
            drawable = null;
            k0Var = null;
            drawable2 = null;
            textColor = null;
            str3 = null;
            str4 = null;
            qVar = null;
            str5 = null;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            i4 = 0;
            iIntValue = 0;
            i5 = 0;
            i6 = 0;
        }
        long j15 = j8 & 16384;
        HashMap map = j15 != 0 ? (HashMap) in.swiggy.android.foodcart.g.f51151a.getF87262a() : null;
        if (j15 != 0) {
            u.h(this.w, false, true, false);
            SwiggyButton swiggyButton = this.A;
            com.facebook.appevents.c.W(swiggyButton, swiggyButton.getResources().getString(f.action_go_to_menu_content_description), null, null, null, null);
            View view = this.C;
            com.facebook.appevents.c.W(view, view.getResources().getString(f.expand), this.C.getResources().getString(j.accessibility_role_button), null, null, null);
            View view2 = this.D;
            com.facebook.appevents.c.W(view2, view2.getResources().getString(f.minimize), this.D.getResources().getString(j.accessibility_role_button), null, null, null);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.I, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j8 & 16393) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z);
            com.facebook.appevents.c.z0(this.A, z2);
        }
        if ((j8 & 16385) != 0) {
            this.y.Z(k0Var);
            this.z.setTextColor(textColor);
            this.A.setBackground(drawable2);
            this.A.setTextColor(iIntValue);
        }
        if ((j8 & 16513) != 0) {
            l.J(this.M, str, drawable, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
        if ((j8 & j6) != 0) {
            l.J(this.N, str2, drawable, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
        if ((j8 & j7) != 0) {
            this.B.setBackground(iVar);
        }
        if ((j8 & 16387) != 0) {
            m.d(this.C, i6);
            m.d(this.D, i5);
        }
        if ((j8 & 16449) != 0) {
            m.d(this.E, i4);
        }
        if ((j8 & j4) != 0) {
            m.d(this.F, i2);
        }
        if ((j8 & 16417) != 0) {
            m.d(this.G, i3);
        }
        if ((j8 & j3) != 0) {
            com.bumptech.glide.d.y0(this.H, str5);
        }
        if ((j8 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.I, qVar);
        }
        if ((j8 & 16389) != 0) {
            com.bumptech.glide.d.y0(this.J, str4);
        }
        if ((j8 & 16641) != 0) {
            com.bumptech.glide.d.y0(this.K, str3);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.O != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 16384L;
        }
        this.y.t();
        C();
    }
}
