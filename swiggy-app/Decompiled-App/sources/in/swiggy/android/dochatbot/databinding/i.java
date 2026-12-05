package in.swiggy.android.dochatbot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dochatbot.viewmodels.r;
import in.swiggy.android.dochatbot.viewmodels.x;
import in.swiggy.android.network.interceptors.v;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends z {
    public static final androidx.work.impl.model.z L;
    public static final SparseIntArray M;
    public final AppCompatImageView A;
    public final DLSLottieAnimationView B;
    public final LinearLayout C;
    public final RecyclerView D;
    public final RecyclerView E;
    public final RecyclerView F;
    public final View G;
    public final View H;
    public final DlsTextView I;
    public x J;
    public long K;
    public final d w;
    public final ConstraintLayout x;
    public final AppCompatImageView y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(15);
        L = zVar;
        zVar.Q(0, new String[]{"ai_text_field"}, new int[]{9}, new int[]{in.swiggy.android.dochatbot.e.ai_text_field});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dochatbot.d.shimmer_bot, 8);
        sparseIntArray.put(in.swiggy.android.dochatbot.d.iv_background, 10);
        sparseIntArray.put(in.swiggy.android.dochatbot.d.rv_chats_parent, 11);
        sparseIntArray.put(in.swiggy.android.dochatbot.d.ll_bot_greeting, 12);
        sparseIntArray.put(in.swiggy.android.dochatbot.d.rv_prompt_suggestions, 13);
        sparseIntArray.put(in.swiggy.android.dochatbot.d.rv_prompt_suggestions_v2, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(11, view, gVar);
        Object[] objArrX = z.x(gVar, view, 15, L, M);
        d dVar = (d) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[6];
        LinearLayout linearLayout = (LinearLayout) objArrX[12];
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[13];
        RecyclerView recyclerView3 = (RecyclerView) objArrX[14];
        View view2 = (View) objArrX[8];
        View view3 = (View) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        this.w = dVar;
        this.x = constraintLayout;
        this.y = appCompatImageView;
        this.z = constraintLayout2;
        this.A = appCompatImageView2;
        this.B = dLSLottieAnimationView;
        this.C = linearLayout;
        this.D = recyclerView;
        this.E = recyclerView2;
        this.F = recyclerView3;
        this.G = view2;
        this.H = view3;
        this.I = dlsTextView;
        this.K = -1L;
        if (dVar != null) {
            dVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        constraintLayout2.setTag(null);
        appCompatImageView2.setTag(null);
        dLSLottieAnimationView.setTag(null);
        recyclerView.setTag(null);
        view3.setTag(null);
        dlsTextView.setTag(null);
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
                    this.K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= FileUtils.ONE_KB;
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
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.J = (x) obj;
        synchronized (this) {
            this.K |= 2048;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0142  */
    /* JADX WARN: Code duplicated, block: B:105:0x014c  */
    /* JADX WARN: Code duplicated, block: B:106:0x014f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x015a  */
    /* JADX WARN: Code duplicated, block: B:113:0x015f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0169  */
    /* JADX WARN: Code duplicated, block: B:118:0x0183  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00de  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x010a  */
    /* JADX WARN: Code duplicated, block: B:84:0x010d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0115  */
    /* JADX WARN: Code duplicated, block: B:88:0x0118  */
    /* JADX WARN: Code duplicated, block: B:91:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0121  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:96:0x0131  */
    /* JADX WARN: Code duplicated, block: B:99:0x013b A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        q qVarV3;
        r rVar;
        in.swiggy.android.listingkit.f fVar;
        r rVar2;
        HashMap map;
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        in.swiggy.android.listingkit.f fVar2;
        r rVar3;
        long j9;
        int i11;
        int i12;
        int i13;
        int i14;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableBoolean observableBoolean;
        long j10;
        ObservableInt observableInt5;
        ObservableInt observableInt6;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        x xVar = this.J;
        int i15 = 1;
        if ((8187 & j2) != 0) {
            if ((j2 & 6144) == 0 || xVar == null) {
                j3 = 7168;
                j4 = 6656;
                i7 = 0;
                rVar = null;
                fVar2 = null;
                map = null;
                rVar3 = null;
            } else {
                rVar = new r(xVar, i15);
                j3 = 7168;
                fVar2 = xVar.T;
                if (fVar2 == null) {
                    Intrinsics.l("analyticsImpressionHandler");
                    throw null;
                }
                map = (HashMap) xVar.B.getF87262a();
                j4 = 6656;
                rVar3 = new r(xVar, 2);
                i7 = xVar.q;
            }
            if ((j2 & 6273) != 0) {
                j5 = 6400;
                if (xVar != null) {
                    observableInt5 = xVar.P;
                    observableInt6 = xVar.O;
                } else {
                    observableInt5 = null;
                    observableInt6 = null;
                }
                R(0, observableInt5);
                j6 = 6208;
                R(7, observableInt6);
                i8 = observableInt5 != null ? observableInt5.b : 0;
                i9 = observableInt6 != null ? observableInt6.b : 0;
            } else {
                j5 = 6400;
                j6 = 6208;
                i8 = 0;
                i9 = 0;
            }
            if ((j2 & 6146) == 0) {
                i10 = 0;
            } else {
                ObservableInt observableInt7 = xVar != null ? xVar.M : null;
                R(1, observableInt7);
                if (observableInt7 != null) {
                    i10 = observableInt7.b;
                } else {
                    i10 = 0;
                }
            }
            if ((j2 & 6152) != 0) {
                ObservableField observableField = xVar != null ? xVar.g1 : null;
                j7 = 6176;
                R(3, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                }
                j9 = j2 & 6160;
                if (j9 != 0) {
                    if (xVar != null) {
                        observableBoolean = xVar.G;
                    } else {
                        observableBoolean = null;
                    }
                    i2 = 4;
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j9 != 0) {
                        if (z) {
                            j10 = 16384;
                        } else {
                            j10 = 8192;
                        }
                        j2 |= j10;
                    }
                    if (!z) {
                    }
                    if ((j2 & j7) != 0) {
                        if (xVar != null) {
                            observableInt4 = xVar.N;
                        } else {
                            observableInt4 = null;
                        }
                        j8 = j2;
                        R(5, observableInt4);
                        i4 = observableInt4 != null ? observableInt4.b : 0;
                        if ((j8 & j6) == 0) {
                            i11 = 0;
                        } else {
                            if (xVar != null) {
                                observableInt3 = xVar.w;
                            } else {
                                observableInt3 = null;
                            }
                            R(6, observableInt3);
                            if (observableInt3 != null) {
                                i11 = observableInt3.b;
                            } else {
                                i11 = 0;
                            }
                        }
                        if ((j8 & j5) != 0) {
                            if (xVar != null) {
                                qVarV3 = xVar.V3();
                            } else {
                                qVarV3 = null;
                            }
                            T(8, qVarV3);
                        } else {
                            qVarV3 = null;
                        }
                        if ((j8 & j4) != 0) {
                            if (xVar != null) {
                                observableInt2 = xVar.x;
                            } else {
                                observableInt2 = null;
                            }
                            i12 = i11;
                            R(9, observableInt2);
                            i13 = observableInt2 != null ? observableInt2.b : 0;
                            if ((j8 & j3) != 0) {
                                if (xVar != null) {
                                    observableInt = xVar.L;
                                } else {
                                    observableInt = null;
                                }
                                i14 = i13;
                                R(10, observableInt);
                                if (observableInt != null) {
                                    i5 = observableInt.b;
                                    i3 = i14;
                                }
                                rVar2 = rVar3;
                                fVar = fVar2;
                                i6 = i12;
                            } else {
                                i14 = i13;
                            }
                            i3 = i14;
                            i5 = 0;
                            rVar2 = rVar3;
                            fVar = fVar2;
                            i6 = i12;
                        } else {
                            i12 = i11;
                        }
                        if ((j8 & j3) != 0) {
                            if (xVar != null) {
                                observableInt = xVar.L;
                            } else {
                                observableInt = null;
                            }
                            i14 = i13;
                            R(10, observableInt);
                            if (observableInt != null) {
                                i5 = observableInt.b;
                                i3 = i14;
                            }
                            rVar2 = rVar3;
                            fVar = fVar2;
                            i6 = i12;
                        } else {
                            i14 = i13;
                        }
                        i3 = i14;
                        i5 = 0;
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        j8 = j2;
                    }
                    if ((j8 & j6) == 0) {
                        i11 = 0;
                    } else {
                        if (xVar != null) {
                            observableInt3 = xVar.w;
                        } else {
                            observableInt3 = null;
                        }
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                            i11 = observableInt3.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j8 & j5) != 0) {
                        if (xVar != null) {
                            qVarV3 = xVar.V3();
                        } else {
                            qVarV3 = null;
                        }
                        T(8, qVarV3);
                    } else {
                        qVarV3 = null;
                    }
                    if ((j8 & j4) != 0) {
                        if (xVar != null) {
                            observableInt2 = xVar.x;
                        } else {
                            observableInt2 = null;
                        }
                        i12 = i11;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            if (xVar != null) {
                                observableInt = xVar.L;
                            } else {
                                observableInt = null;
                            }
                            i14 = i13;
                            R(10, observableInt);
                            if (observableInt != null) {
                                i5 = observableInt.b;
                                i3 = i14;
                            }
                            rVar2 = rVar3;
                            fVar = fVar2;
                            i6 = i12;
                        } else {
                            i14 = i13;
                        }
                        i3 = i14;
                        i5 = 0;
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        i12 = i11;
                    }
                    if ((j8 & j3) != 0) {
                        if (xVar != null) {
                            observableInt = xVar.L;
                        } else {
                            observableInt = null;
                        }
                        i14 = i13;
                        R(10, observableInt);
                        if (observableInt != null) {
                            i5 = observableInt.b;
                            i3 = i14;
                        }
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        i14 = i13;
                    }
                    i3 = i14;
                    i5 = 0;
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    z = false;
                }
                i2 = 0;
                if ((j2 & j7) != 0) {
                    if (xVar != null) {
                        observableInt4 = xVar.N;
                    } else {
                        observableInt4 = null;
                    }
                    j8 = j2;
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j8 & j6) == 0) {
                        i11 = 0;
                    } else {
                        if (xVar != null) {
                            observableInt3 = xVar.w;
                        } else {
                            observableInt3 = null;
                        }
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                            i11 = observableInt3.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j8 & j5) != 0) {
                        if (xVar != null) {
                            qVarV3 = xVar.V3();
                        } else {
                            qVarV3 = null;
                        }
                        T(8, qVarV3);
                    } else {
                        qVarV3 = null;
                    }
                    if ((j8 & j4) != 0) {
                        if (xVar != null) {
                            observableInt2 = xVar.x;
                        } else {
                            observableInt2 = null;
                        }
                        i12 = i11;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            if (xVar != null) {
                                observableInt = xVar.L;
                            } else {
                                observableInt = null;
                            }
                            i14 = i13;
                            R(10, observableInt);
                            if (observableInt != null) {
                                i5 = observableInt.b;
                                i3 = i14;
                            }
                            rVar2 = rVar3;
                            fVar = fVar2;
                            i6 = i12;
                        } else {
                            i14 = i13;
                        }
                        i3 = i14;
                        i5 = 0;
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        i12 = i11;
                    }
                    if ((j8 & j3) != 0) {
                        if (xVar != null) {
                            observableInt = xVar.L;
                        } else {
                            observableInt = null;
                        }
                        i14 = i13;
                        R(10, observableInt);
                        if (observableInt != null) {
                            i5 = observableInt.b;
                            i3 = i14;
                        }
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        i14 = i13;
                    }
                    i3 = i14;
                    i5 = 0;
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    j8 = j2;
                }
                if ((j8 & j6) == 0) {
                    i11 = 0;
                } else {
                    if (xVar != null) {
                        observableInt3 = xVar.w;
                    } else {
                        observableInt3 = null;
                    }
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                        i11 = observableInt3.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j8 & j5) != 0) {
                    if (xVar != null) {
                        qVarV3 = xVar.V3();
                    } else {
                        qVarV3 = null;
                    }
                    T(8, qVarV3);
                } else {
                    qVarV3 = null;
                }
                if ((j8 & j4) != 0) {
                    if (xVar != null) {
                        observableInt2 = xVar.x;
                    } else {
                        observableInt2 = null;
                    }
                    i12 = i11;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j8 & j3) != 0) {
                        if (xVar != null) {
                            observableInt = xVar.L;
                        } else {
                            observableInt = null;
                        }
                        i14 = i13;
                        R(10, observableInt);
                        if (observableInt != null) {
                            i5 = observableInt.b;
                            i3 = i14;
                        }
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        i14 = i13;
                    }
                    i3 = i14;
                    i5 = 0;
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    i12 = i11;
                }
                if ((j8 & j3) != 0) {
                    if (xVar != null) {
                        observableInt = xVar.L;
                    } else {
                        observableInt = null;
                    }
                    i14 = i13;
                    R(10, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                        i3 = i14;
                    }
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    i14 = i13;
                }
                i3 = i14;
                i5 = 0;
                rVar2 = rVar3;
                fVar = fVar2;
                i6 = i12;
            } else {
                j7 = 6176;
            }
            str = null;
            j9 = j2 & 6160;
            if (j9 != 0) {
                if (xVar != null) {
                    observableBoolean = xVar.G;
                } else {
                    observableBoolean = null;
                }
                i2 = 4;
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j9 != 0) {
                    if (z) {
                        j10 = 16384;
                    } else {
                        j10 = 8192;
                    }
                    j2 |= j10;
                }
                if (!z) {
                }
                if ((j2 & j7) != 0) {
                    if (xVar != null) {
                        observableInt4 = xVar.N;
                    } else {
                        observableInt4 = null;
                    }
                    j8 = j2;
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j8 & j6) == 0) {
                        i11 = 0;
                    } else {
                        if (xVar != null) {
                            observableInt3 = xVar.w;
                        } else {
                            observableInt3 = null;
                        }
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                            i11 = observableInt3.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j8 & j5) != 0) {
                        if (xVar != null) {
                            qVarV3 = xVar.V3();
                        } else {
                            qVarV3 = null;
                        }
                        T(8, qVarV3);
                    } else {
                        qVarV3 = null;
                    }
                    if ((j8 & j4) != 0) {
                        if (xVar != null) {
                            observableInt2 = xVar.x;
                        } else {
                            observableInt2 = null;
                        }
                        i12 = i11;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            if (xVar != null) {
                                observableInt = xVar.L;
                            } else {
                                observableInt = null;
                            }
                            i14 = i13;
                            R(10, observableInt);
                            if (observableInt != null) {
                                i5 = observableInt.b;
                                i3 = i14;
                            }
                            rVar2 = rVar3;
                            fVar = fVar2;
                            i6 = i12;
                        } else {
                            i14 = i13;
                        }
                        i3 = i14;
                        i5 = 0;
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        i12 = i11;
                    }
                    if ((j8 & j3) != 0) {
                        if (xVar != null) {
                            observableInt = xVar.L;
                        } else {
                            observableInt = null;
                        }
                        i14 = i13;
                        R(10, observableInt);
                        if (observableInt != null) {
                            i5 = observableInt.b;
                            i3 = i14;
                        }
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        i14 = i13;
                    }
                    i3 = i14;
                    i5 = 0;
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    j8 = j2;
                }
                if ((j8 & j6) == 0) {
                    i11 = 0;
                } else {
                    if (xVar != null) {
                        observableInt3 = xVar.w;
                    } else {
                        observableInt3 = null;
                    }
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                        i11 = observableInt3.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j8 & j5) != 0) {
                    if (xVar != null) {
                        qVarV3 = xVar.V3();
                    } else {
                        qVarV3 = null;
                    }
                    T(8, qVarV3);
                } else {
                    qVarV3 = null;
                }
                if ((j8 & j4) != 0) {
                    if (xVar != null) {
                        observableInt2 = xVar.x;
                    } else {
                        observableInt2 = null;
                    }
                    i12 = i11;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j8 & j3) != 0) {
                        if (xVar != null) {
                            observableInt = xVar.L;
                        } else {
                            observableInt = null;
                        }
                        i14 = i13;
                        R(10, observableInt);
                        if (observableInt != null) {
                            i5 = observableInt.b;
                            i3 = i14;
                        }
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        i14 = i13;
                    }
                    i3 = i14;
                    i5 = 0;
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    i12 = i11;
                }
                if ((j8 & j3) != 0) {
                    if (xVar != null) {
                        observableInt = xVar.L;
                    } else {
                        observableInt = null;
                    }
                    i14 = i13;
                    R(10, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                        i3 = i14;
                    }
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    i14 = i13;
                }
                i3 = i14;
                i5 = 0;
                rVar2 = rVar3;
                fVar = fVar2;
                i6 = i12;
            } else {
                z = false;
            }
            i2 = 0;
            if ((j2 & j7) != 0) {
                if (xVar != null) {
                    observableInt4 = xVar.N;
                } else {
                    observableInt4 = null;
                }
                j8 = j2;
                R(5, observableInt4);
                if (observableInt4 != null) {
                }
                if ((j8 & j6) == 0) {
                    i11 = 0;
                } else {
                    if (xVar != null) {
                        observableInt3 = xVar.w;
                    } else {
                        observableInt3 = null;
                    }
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                        i11 = observableInt3.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j8 & j5) != 0) {
                    if (xVar != null) {
                        qVarV3 = xVar.V3();
                    } else {
                        qVarV3 = null;
                    }
                    T(8, qVarV3);
                } else {
                    qVarV3 = null;
                }
                if ((j8 & j4) != 0) {
                    if (xVar != null) {
                        observableInt2 = xVar.x;
                    } else {
                        observableInt2 = null;
                    }
                    i12 = i11;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j8 & j3) != 0) {
                        if (xVar != null) {
                            observableInt = xVar.L;
                        } else {
                            observableInt = null;
                        }
                        i14 = i13;
                        R(10, observableInt);
                        if (observableInt != null) {
                            i5 = observableInt.b;
                            i3 = i14;
                        }
                        rVar2 = rVar3;
                        fVar = fVar2;
                        i6 = i12;
                    } else {
                        i14 = i13;
                    }
                    i3 = i14;
                    i5 = 0;
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    i12 = i11;
                }
                if ((j8 & j3) != 0) {
                    if (xVar != null) {
                        observableInt = xVar.L;
                    } else {
                        observableInt = null;
                    }
                    i14 = i13;
                    R(10, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                        i3 = i14;
                    }
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    i14 = i13;
                }
                i3 = i14;
                i5 = 0;
                rVar2 = rVar3;
                fVar = fVar2;
                i6 = i12;
            } else {
                j8 = j2;
            }
            if ((j8 & j6) == 0) {
                i11 = 0;
            } else {
                if (xVar != null) {
                    observableInt3 = xVar.w;
                } else {
                    observableInt3 = null;
                }
                R(6, observableInt3);
                if (observableInt3 != null) {
                    i11 = observableInt3.b;
                } else {
                    i11 = 0;
                }
            }
            if ((j8 & j5) != 0) {
                if (xVar != null) {
                    qVarV3 = xVar.V3();
                } else {
                    qVarV3 = null;
                }
                T(8, qVarV3);
            } else {
                qVarV3 = null;
            }
            if ((j8 & j4) != 0) {
                if (xVar != null) {
                    observableInt2 = xVar.x;
                } else {
                    observableInt2 = null;
                }
                i12 = i11;
                R(9, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j8 & j3) != 0) {
                    if (xVar != null) {
                        observableInt = xVar.L;
                    } else {
                        observableInt = null;
                    }
                    i14 = i13;
                    R(10, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                        i3 = i14;
                    }
                    rVar2 = rVar3;
                    fVar = fVar2;
                    i6 = i12;
                } else {
                    i14 = i13;
                }
                i3 = i14;
                i5 = 0;
                rVar2 = rVar3;
                fVar = fVar2;
                i6 = i12;
            } else {
                i12 = i11;
            }
            if ((j8 & j3) != 0) {
                if (xVar != null) {
                    observableInt = xVar.L;
                } else {
                    observableInt = null;
                }
                i14 = i13;
                R(10, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                    i3 = i14;
                }
                rVar2 = rVar3;
                fVar = fVar2;
                i6 = i12;
            } else {
                i14 = i13;
            }
            i3 = i14;
            i5 = 0;
            rVar2 = rVar3;
            fVar = fVar2;
            i6 = i12;
        } else {
            j3 = 7168;
            j4 = 6656;
            j5 = 6400;
            j6 = 6208;
            j7 = 6176;
            j8 = j2;
            qVarV3 = null;
            rVar = null;
            fVar = null;
            rVar2 = null;
            map = null;
            str = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            z = false;
        }
        if ((j8 & 6160) != 0) {
            m.d(this.w.f10142e, i2);
            com.facebook.appevents.c.z0(this.G, z);
        }
        if ((j8 & 6144) != 0) {
            this.w.Z(xVar);
            com.facebook.appevents.c.o0(this.y, rVar);
            com.facebook.appevents.c.o0(this.A, rVar2);
            DLSLottieAnimationView dLSLottieAnimationView = this.B;
            dLSLottieAnimationView.getClass();
            if (i7 > 0) {
                dLSLottieAnimationView.setAnimation(i7);
            }
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.D, fVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.D, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j8 & 4096) != 0) {
            com.bumptech.glide.d.u(this.x, true, false);
        }
        if ((j8 & j4) != 0) {
            m.d(this.A, i3);
        }
        if ((j8 & 6146) != 0) {
            v.F(this.D, i10);
        }
        if ((j8 & j6) != 0) {
            RecyclerView recyclerView = this.D;
            recyclerView.getClass();
            if (i6 >= 0) {
                recyclerView.post(new in.swiggy.android.dochatbot.viewmodels.m(recyclerView, i6, 0));
            }
        }
        if ((j8 & j7) != 0) {
            RecyclerView recyclerView2 = this.D;
            recyclerView2.getClass();
            if (i4 >= 0) {
                recyclerView2.post(new in.swiggy.android.dochatbot.viewmodels.m(recyclerView2, i4, 1));
            }
        }
        if ((j8 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.D, qVarV3);
        }
        if ((j8 & 6273) != 0) {
            RecyclerView recyclerView3 = this.D;
            recyclerView3.getClass();
            if (i9 != -1) {
                d1 layoutManager = recyclerView3.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.t1(i9, i8);
                }
            }
        }
        if ((j8 & j3) != 0) {
            com.facebook.appevents.c.k0(this.H, i5);
        }
        if ((j8 & 6152) != 0) {
            DlsTextView dlsTextView = this.I;
            dlsTextView.getClass();
            if (str == null || str.length() == 0) {
                dlsTextView.setText(str);
            } else {
                String str2 = str;
                dlsTextView.setText(str2);
                dlsTextView.post(new in.swiggy.android.commonsui.bindingadapters.b(14, dlsTextView, str2));
            }
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 4096L;
        }
        this.w.t();
        C();
    }
}
