package in.swiggy.android.food.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.CommonImageView;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mxn.bindingadapters.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends z {
    public static final SparseIntArray D;
    public final DlsTextView A;
    public in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.c B;
    public long C;
    public final View w;
    public final CommonImageView x;
    public final SwiggyCommonRecyclerView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.food.d.icon_cross, 4);
        sparseIntArray.put(in.swiggy.android.food.d.divider, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, D);
        View view2 = (View) objArrX[5];
        CommonImageView commonImageView = (CommonImageView) objArrX[4];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = view2;
        this.x = commonImageView;
        this.y = swiggyCommonRecyclerView;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.C = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2048;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.c) obj;
        synchronized (this) {
            this.C |= 4096;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0149  */
    /* JADX WARN: Code duplicated, block: B:103:0x0151  */
    /* JADX WARN: Code duplicated, block: B:104:0x0158  */
    /* JADX WARN: Code duplicated, block: B:108:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0163  */
    /* JADX WARN: Code duplicated, block: B:111:0x0168  */
    /* JADX WARN: Code duplicated, block: B:114:0x0171  */
    /* JADX WARN: Code duplicated, block: B:115:0x0178  */
    /* JADX WARN: Code duplicated, block: B:119:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0183  */
    /* JADX WARN: Code duplicated, block: B:122:0x0188  */
    /* JADX WARN: Code duplicated, block: B:125:0x0191  */
    /* JADX WARN: Code duplicated, block: B:126:0x0198  */
    /* JADX WARN: Code duplicated, block: B:128:0x019b  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:137:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x01db  */
    /* JADX WARN: Code duplicated, block: B:148:0x01de  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:153:0x0208  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00df  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0101  */
    /* JADX WARN: Code duplicated, block: B:78:0x0104  */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0112  */
    /* JADX WARN: Code duplicated, block: B:85:0x0117  */
    /* JADX WARN: Code duplicated, block: B:88:0x011f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0126  */
    /* JADX WARN: Code duplicated, block: B:91:0x0129  */
    /* JADX WARN: Code duplicated, block: B:93:0x0135  */
    /* JADX WARN: Code duplicated, block: B:97:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0144  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        float fD;
        float f3;
        float f4;
        boolean z;
        TextColor textColor;
        int i2;
        ObservableArrayList observableArrayList;
        TextStyleV2 textStyleV2;
        String str;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar;
        in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.a aVar;
        int i3;
        HashMap map;
        boolean z2;
        String str2;
        TextStyleV2 textStyleV3;
        TextColor textColor2;
        GridLayoutOrientation gridLayoutOrientation;
        int size;
        float f5;
        TextStyleV2 textStyleV4;
        String str3;
        ObservableField observableField;
        ObservableField observableField2;
        Float f6;
        ObservableField observableField3;
        boolean zIsEmpty;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        in.swiggy.dls.common_component_kit.model.l lVar2;
        ObservableInt observableInt;
        ObservableField observableField7;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.c cVar = this.B;
        long j8 = 16383 & j2;
        float fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 12289) != 0) {
                ObservableField observableField8 = cVar != null ? cVar.n : null;
                R(0, observableField8);
                str2 = observableField8 != null ? (String) observableField8.e() : null;
                z2 = !(str2 != null ? str2.isEmpty() : false);
            } else {
                z2 = false;
                str2 = null;
            }
            if ((j2 & 12290) != 0) {
                ObservableField observableField9 = cVar != null ? cVar.v : null;
                R(1, observableField9);
                fD = z.D(observableField9 != null ? (Float) observableField9.e() : null);
            } else {
                fD = 0.0f;
            }
            gridLayoutOrientation = ((j2 & 12288) == 0 || cVar == null) ? null : cVar.t;
            if ((j2 & 12292) != 0) {
                j3 = 14336;
                ObservableField observableField10 = cVar != null ? cVar.p : null;
                R(2, observableField10);
                textColor2 = observableField10 != null ? (TextColor) observableField10.e() : null;
                if ((j2 & 12352) != 0) {
                    if (cVar != null) {
                        lVar = cVar.E;
                        j4 = 13312;
                        observableArrayList = cVar.f50815l;
                    } else {
                        j4 = 13312;
                        lVar = null;
                        observableArrayList = null;
                    }
                    T(6, observableArrayList);
                    size = observableArrayList != null ? observableArrayList.size() : 0;
                    if ((j2 & 12296) != 0) {
                        j5 = 12800;
                        if (cVar != null) {
                            observableField7 = cVar.x;
                        } else {
                            observableField7 = null;
                        }
                        R(3, observableField7);
                        aVar = observableField7 != null ? (in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.a) observableField7.e() : null;
                        if ((j2 & 12304) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.u;
                                j6 = 12544;
                                map = (HashMap) cVar.y.getF87262a();
                            } else {
                                j6 = 12544;
                                observableInt = null;
                                map = null;
                            }
                            R(4, observableInt);
                            if (observableInt != null) {
                                i3 = observableInt.b;
                            } else {
                                i3 = 0;
                            }
                        } else {
                            j6 = 12544;
                            i3 = 0;
                            map = null;
                        }
                        if ((j2 & 12320) != 0) {
                            if (cVar != null) {
                                observableField6 = cVar.f50816m;
                            } else {
                                observableField6 = null;
                            }
                            j7 = 12416;
                            R(5, observableField6);
                            if (observableField6 != null) {
                                lVar2 = (in.swiggy.dls.common_component_kit.model.l) observableField6.e();
                            } else {
                                lVar2 = null;
                            }
                            if (lVar2 != null) {
                                f2 = lVar2.f79671a;
                                f5 = lVar2.f79673d;
                                f3 = lVar2.f79672c;
                            }
                            if ((j2 & j7) != 0) {
                                if (cVar != null) {
                                    observableField5 = cVar.o;
                                } else {
                                    observableField5 = null;
                                }
                                f4 = f5;
                                R(7, observableField5);
                                textStyleV4 = observableField5 != null ? (TextStyleV2) observableField5.e() : null;
                                if ((j2 & j6) != 0) {
                                    if (cVar != null) {
                                        observableField4 = cVar.r;
                                    } else {
                                        observableField4 = null;
                                    }
                                    textStyleV3 = textStyleV4;
                                    R(8, observableField4);
                                    TextStyleV2 textStyleV5 = observableField4 != null ? (TextStyleV2) observableField4.e() : null;
                                    if ((j2 & j5) != 0) {
                                        if (cVar != null) {
                                            observableField3 = cVar.q;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(9, observableField3);
                                        if (observableField3 != null) {
                                            str3 = (String) observableField3.e();
                                        } else {
                                            str3 = null;
                                        }
                                        if (str3 != null) {
                                            zIsEmpty = str3.isEmpty();
                                        } else {
                                            zIsEmpty = false;
                                        }
                                        z = !zIsEmpty;
                                    } else {
                                        str3 = null;
                                        z = false;
                                    }
                                    if ((j2 & j4) == 0) {
                                        if (cVar != null) {
                                            observableField2 = cVar.w;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(10, observableField2);
                                        if (observableField2 != null) {
                                            f6 = (Float) observableField2.e();
                                        } else {
                                            f6 = null;
                                        }
                                        fD2 = z.D(f6);
                                    }
                                    if ((j2 & j3) == 0) {
                                        i2 = size;
                                        textColor = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.s;
                                        } else {
                                            observableField = null;
                                        }
                                        R(11, observableField);
                                        if (observableField != null) {
                                            i2 = size;
                                            textColor = (TextColor) observableField.e();
                                        } else {
                                            i2 = size;
                                            textColor = null;
                                        }
                                    }
                                    str = str3;
                                    textStyleV2 = textStyleV5;
                                } else {
                                    textStyleV3 = textStyleV4;
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.q;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        str3 = (String) observableField3.e();
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 != null) {
                                        zIsEmpty = str3.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    z = !zIsEmpty;
                                } else {
                                    str3 = null;
                                    z = false;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.w;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(10, observableField2);
                                    if (observableField2 != null) {
                                        f6 = (Float) observableField2.e();
                                    } else {
                                        f6 = null;
                                    }
                                    fD2 = z.D(f6);
                                }
                                if ((j2 & j3) == 0) {
                                    i2 = size;
                                    textColor = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    R(11, observableField);
                                    if (observableField != null) {
                                        i2 = size;
                                        textColor = (TextColor) observableField.e();
                                    } else {
                                        i2 = size;
                                        textColor = null;
                                    }
                                }
                                str = str3;
                                textStyleV2 = textStyleV5;
                            } else {
                                f4 = f5;
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.r;
                                } else {
                                    observableField4 = null;
                                }
                                textStyleV3 = textStyleV4;
                                R(8, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.q;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        str3 = (String) observableField3.e();
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 != null) {
                                        zIsEmpty = str3.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    z = !zIsEmpty;
                                } else {
                                    str3 = null;
                                    z = false;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.w;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(10, observableField2);
                                    if (observableField2 != null) {
                                        f6 = (Float) observableField2.e();
                                    } else {
                                        f6 = null;
                                    }
                                    fD2 = z.D(f6);
                                }
                                if ((j2 & j3) == 0) {
                                    i2 = size;
                                    textColor = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    R(11, observableField);
                                    if (observableField != null) {
                                        i2 = size;
                                        textColor = (TextColor) observableField.e();
                                    } else {
                                        i2 = size;
                                        textColor = null;
                                    }
                                }
                                str = str3;
                                textStyleV2 = textStyleV5;
                            } else {
                                textStyleV3 = textStyleV4;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            j7 = 12416;
                        }
                        f5 = 0.0f;
                        f3 = 0.0f;
                        f2 = 0.0f;
                        if ((j2 & j7) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.o;
                            } else {
                                observableField5 = null;
                            }
                            f4 = f5;
                            R(7, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.r;
                                } else {
                                    observableField4 = null;
                                }
                                textStyleV3 = textStyleV4;
                                R(8, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.q;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        str3 = (String) observableField3.e();
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 != null) {
                                        zIsEmpty = str3.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    z = !zIsEmpty;
                                } else {
                                    str3 = null;
                                    z = false;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.w;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(10, observableField2);
                                    if (observableField2 != null) {
                                        f6 = (Float) observableField2.e();
                                    } else {
                                        f6 = null;
                                    }
                                    fD2 = z.D(f6);
                                }
                                if ((j2 & j3) == 0) {
                                    i2 = size;
                                    textColor = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    R(11, observableField);
                                    if (observableField != null) {
                                        i2 = size;
                                        textColor = (TextColor) observableField.e();
                                    } else {
                                        i2 = size;
                                        textColor = null;
                                    }
                                }
                                str = str3;
                                textStyleV2 = textStyleV5;
                            } else {
                                textStyleV3 = textStyleV4;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            f4 = f5;
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        j5 = 12800;
                    }
                    if ((j2 & 12304) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.u;
                            j6 = 12544;
                            map = (HashMap) cVar.y.getF87262a();
                        } else {
                            j6 = 12544;
                            observableInt = null;
                            map = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            i3 = observableInt.b;
                        } else {
                            i3 = 0;
                        }
                    } else {
                        j6 = 12544;
                        i3 = 0;
                        map = null;
                    }
                    if ((j2 & 12320) != 0) {
                        if (cVar != null) {
                            observableField6 = cVar.f50816m;
                        } else {
                            observableField6 = null;
                        }
                        j7 = 12416;
                        R(5, observableField6);
                        if (observableField6 != null) {
                            lVar2 = (in.swiggy.dls.common_component_kit.model.l) observableField6.e();
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            f2 = lVar2.f79671a;
                            f5 = lVar2.f79673d;
                            f3 = lVar2.f79672c;
                        }
                        if ((j2 & j7) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.o;
                            } else {
                                observableField5 = null;
                            }
                            f4 = f5;
                            R(7, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.r;
                                } else {
                                    observableField4 = null;
                                }
                                textStyleV3 = textStyleV4;
                                R(8, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.q;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        str3 = (String) observableField3.e();
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 != null) {
                                        zIsEmpty = str3.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    z = !zIsEmpty;
                                } else {
                                    str3 = null;
                                    z = false;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.w;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(10, observableField2);
                                    if (observableField2 != null) {
                                        f6 = (Float) observableField2.e();
                                    } else {
                                        f6 = null;
                                    }
                                    fD2 = z.D(f6);
                                }
                                if ((j2 & j3) == 0) {
                                    i2 = size;
                                    textColor = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    R(11, observableField);
                                    if (observableField != null) {
                                        i2 = size;
                                        textColor = (TextColor) observableField.e();
                                    } else {
                                        i2 = size;
                                        textColor = null;
                                    }
                                }
                                str = str3;
                                textStyleV2 = textStyleV5;
                            } else {
                                textStyleV3 = textStyleV4;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            f4 = f5;
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        j7 = 12416;
                    }
                    f5 = 0.0f;
                    f3 = 0.0f;
                    f2 = 0.0f;
                    if ((j2 & j7) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.o;
                        } else {
                            observableField5 = null;
                        }
                        f4 = f5;
                        R(7, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        f4 = f5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    j4 = 13312;
                    lVar = null;
                    observableArrayList = null;
                }
                if ((j2 & 12296) != 0) {
                    j5 = 12800;
                    if (cVar != null) {
                        observableField7 = cVar.x;
                    } else {
                        observableField7 = null;
                    }
                    R(3, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 12304) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.u;
                            j6 = 12544;
                            map = (HashMap) cVar.y.getF87262a();
                        } else {
                            j6 = 12544;
                            observableInt = null;
                            map = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            i3 = observableInt.b;
                        } else {
                            i3 = 0;
                        }
                    } else {
                        j6 = 12544;
                        i3 = 0;
                        map = null;
                    }
                    if ((j2 & 12320) != 0) {
                        if (cVar != null) {
                            observableField6 = cVar.f50816m;
                        } else {
                            observableField6 = null;
                        }
                        j7 = 12416;
                        R(5, observableField6);
                        if (observableField6 != null) {
                            lVar2 = (in.swiggy.dls.common_component_kit.model.l) observableField6.e();
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            f2 = lVar2.f79671a;
                            f5 = lVar2.f79673d;
                            f3 = lVar2.f79672c;
                        }
                        if ((j2 & j7) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.o;
                            } else {
                                observableField5 = null;
                            }
                            f4 = f5;
                            R(7, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.r;
                                } else {
                                    observableField4 = null;
                                }
                                textStyleV3 = textStyleV4;
                                R(8, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.q;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        str3 = (String) observableField3.e();
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 != null) {
                                        zIsEmpty = str3.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    z = !zIsEmpty;
                                } else {
                                    str3 = null;
                                    z = false;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.w;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(10, observableField2);
                                    if (observableField2 != null) {
                                        f6 = (Float) observableField2.e();
                                    } else {
                                        f6 = null;
                                    }
                                    fD2 = z.D(f6);
                                }
                                if ((j2 & j3) == 0) {
                                    i2 = size;
                                    textColor = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    R(11, observableField);
                                    if (observableField != null) {
                                        i2 = size;
                                        textColor = (TextColor) observableField.e();
                                    } else {
                                        i2 = size;
                                        textColor = null;
                                    }
                                }
                                str = str3;
                                textStyleV2 = textStyleV5;
                            } else {
                                textStyleV3 = textStyleV4;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            f4 = f5;
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        j7 = 12416;
                    }
                    f5 = 0.0f;
                    f3 = 0.0f;
                    f2 = 0.0f;
                    if ((j2 & j7) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.o;
                        } else {
                            observableField5 = null;
                        }
                        f4 = f5;
                        R(7, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        f4 = f5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    j5 = 12800;
                }
                if ((j2 & 12304) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.u;
                        j6 = 12544;
                        map = (HashMap) cVar.y.getF87262a();
                    } else {
                        j6 = 12544;
                        observableInt = null;
                        map = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                } else {
                    j6 = 12544;
                    i3 = 0;
                    map = null;
                }
                if ((j2 & 12320) != 0) {
                    if (cVar != null) {
                        observableField6 = cVar.f50816m;
                    } else {
                        observableField6 = null;
                    }
                    j7 = 12416;
                    R(5, observableField6);
                    if (observableField6 != null) {
                        lVar2 = (in.swiggy.dls.common_component_kit.model.l) observableField6.e();
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        f2 = lVar2.f79671a;
                        f5 = lVar2.f79673d;
                        f3 = lVar2.f79672c;
                    }
                    if ((j2 & j7) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.o;
                        } else {
                            observableField5 = null;
                        }
                        f4 = f5;
                        R(7, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        f4 = f5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    j7 = 12416;
                }
                f5 = 0.0f;
                f3 = 0.0f;
                f2 = 0.0f;
                if ((j2 & j7) != 0) {
                    if (cVar != null) {
                        observableField5 = cVar.o;
                    } else {
                        observableField5 = null;
                    }
                    f4 = f5;
                    R(7, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    f4 = f5;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.r;
                    } else {
                        observableField4 = null;
                    }
                    textStyleV3 = textStyleV4;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    textStyleV3 = textStyleV4;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField3 = cVar.q;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        zIsEmpty = str3.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z = !zIsEmpty;
                } else {
                    str3 = null;
                    z = false;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField2 = cVar.w;
                    } else {
                        observableField2 = null;
                    }
                    R(10, observableField2);
                    if (observableField2 != null) {
                        f6 = (Float) observableField2.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = z.D(f6);
                }
                if ((j2 & j3) == 0) {
                    i2 = size;
                    textColor = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.s;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        i2 = size;
                        textColor = (TextColor) observableField.e();
                    } else {
                        i2 = size;
                        textColor = null;
                    }
                }
                str = str3;
                textStyleV2 = textStyleV5;
            } else {
                j3 = 14336;
            }
            if ((j2 & 12352) != 0) {
                if (cVar != null) {
                    lVar = cVar.E;
                    j4 = 13312;
                    observableArrayList = cVar.f50815l;
                } else {
                    j4 = 13312;
                    lVar = null;
                    observableArrayList = null;
                }
                T(6, observableArrayList);
                if (observableArrayList != null) {
                }
                if ((j2 & 12296) != 0) {
                    j5 = 12800;
                    if (cVar != null) {
                        observableField7 = cVar.x;
                    } else {
                        observableField7 = null;
                    }
                    R(3, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 12304) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.u;
                            j6 = 12544;
                            map = (HashMap) cVar.y.getF87262a();
                        } else {
                            j6 = 12544;
                            observableInt = null;
                            map = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            i3 = observableInt.b;
                        } else {
                            i3 = 0;
                        }
                    } else {
                        j6 = 12544;
                        i3 = 0;
                        map = null;
                    }
                    if ((j2 & 12320) != 0) {
                        if (cVar != null) {
                            observableField6 = cVar.f50816m;
                        } else {
                            observableField6 = null;
                        }
                        j7 = 12416;
                        R(5, observableField6);
                        if (observableField6 != null) {
                            lVar2 = (in.swiggy.dls.common_component_kit.model.l) observableField6.e();
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            f2 = lVar2.f79671a;
                            f5 = lVar2.f79673d;
                            f3 = lVar2.f79672c;
                        }
                        if ((j2 & j7) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.o;
                            } else {
                                observableField5 = null;
                            }
                            f4 = f5;
                            R(7, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.r;
                                } else {
                                    observableField4 = null;
                                }
                                textStyleV3 = textStyleV4;
                                R(8, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.q;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        str3 = (String) observableField3.e();
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 != null) {
                                        zIsEmpty = str3.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    z = !zIsEmpty;
                                } else {
                                    str3 = null;
                                    z = false;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.w;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(10, observableField2);
                                    if (observableField2 != null) {
                                        f6 = (Float) observableField2.e();
                                    } else {
                                        f6 = null;
                                    }
                                    fD2 = z.D(f6);
                                }
                                if ((j2 & j3) == 0) {
                                    i2 = size;
                                    textColor = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    R(11, observableField);
                                    if (observableField != null) {
                                        i2 = size;
                                        textColor = (TextColor) observableField.e();
                                    } else {
                                        i2 = size;
                                        textColor = null;
                                    }
                                }
                                str = str3;
                                textStyleV2 = textStyleV5;
                            } else {
                                textStyleV3 = textStyleV4;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            f4 = f5;
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        j7 = 12416;
                    }
                    f5 = 0.0f;
                    f3 = 0.0f;
                    f2 = 0.0f;
                    if ((j2 & j7) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.o;
                        } else {
                            observableField5 = null;
                        }
                        f4 = f5;
                        R(7, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        f4 = f5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    j5 = 12800;
                }
                if ((j2 & 12304) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.u;
                        j6 = 12544;
                        map = (HashMap) cVar.y.getF87262a();
                    } else {
                        j6 = 12544;
                        observableInt = null;
                        map = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                } else {
                    j6 = 12544;
                    i3 = 0;
                    map = null;
                }
                if ((j2 & 12320) != 0) {
                    if (cVar != null) {
                        observableField6 = cVar.f50816m;
                    } else {
                        observableField6 = null;
                    }
                    j7 = 12416;
                    R(5, observableField6);
                    if (observableField6 != null) {
                        lVar2 = (in.swiggy.dls.common_component_kit.model.l) observableField6.e();
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        f2 = lVar2.f79671a;
                        f5 = lVar2.f79673d;
                        f3 = lVar2.f79672c;
                    }
                    if ((j2 & j7) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.o;
                        } else {
                            observableField5 = null;
                        }
                        f4 = f5;
                        R(7, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        f4 = f5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    j7 = 12416;
                }
                f5 = 0.0f;
                f3 = 0.0f;
                f2 = 0.0f;
                if ((j2 & j7) != 0) {
                    if (cVar != null) {
                        observableField5 = cVar.o;
                    } else {
                        observableField5 = null;
                    }
                    f4 = f5;
                    R(7, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    f4 = f5;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.r;
                    } else {
                        observableField4 = null;
                    }
                    textStyleV3 = textStyleV4;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    textStyleV3 = textStyleV4;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField3 = cVar.q;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        zIsEmpty = str3.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z = !zIsEmpty;
                } else {
                    str3 = null;
                    z = false;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField2 = cVar.w;
                    } else {
                        observableField2 = null;
                    }
                    R(10, observableField2);
                    if (observableField2 != null) {
                        f6 = (Float) observableField2.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = z.D(f6);
                }
                if ((j2 & j3) == 0) {
                    i2 = size;
                    textColor = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.s;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        i2 = size;
                        textColor = (TextColor) observableField.e();
                    } else {
                        i2 = size;
                        textColor = null;
                    }
                }
                str = str3;
                textStyleV2 = textStyleV5;
            } else {
                j4 = 13312;
                lVar = null;
                observableArrayList = null;
            }
            if ((j2 & 12296) != 0) {
                j5 = 12800;
                if (cVar != null) {
                    observableField7 = cVar.x;
                } else {
                    observableField7 = null;
                }
                R(3, observableField7);
                if (observableField7 != null) {
                }
                if ((j2 & 12304) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.u;
                        j6 = 12544;
                        map = (HashMap) cVar.y.getF87262a();
                    } else {
                        j6 = 12544;
                        observableInt = null;
                        map = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                } else {
                    j6 = 12544;
                    i3 = 0;
                    map = null;
                }
                if ((j2 & 12320) != 0) {
                    if (cVar != null) {
                        observableField6 = cVar.f50816m;
                    } else {
                        observableField6 = null;
                    }
                    j7 = 12416;
                    R(5, observableField6);
                    if (observableField6 != null) {
                        lVar2 = (in.swiggy.dls.common_component_kit.model.l) observableField6.e();
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        f2 = lVar2.f79671a;
                        f5 = lVar2.f79673d;
                        f3 = lVar2.f79672c;
                    }
                    if ((j2 & j7) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.o;
                        } else {
                            observableField5 = null;
                        }
                        f4 = f5;
                        R(7, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.r;
                            } else {
                                observableField4 = null;
                            }
                            textStyleV3 = textStyleV4;
                            R(8, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.q;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str3 = (String) observableField3.e();
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    zIsEmpty = str3.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z = !zIsEmpty;
                            } else {
                                str3 = null;
                                z = false;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.w;
                                } else {
                                    observableField2 = null;
                                }
                                R(10, observableField2);
                                if (observableField2 != null) {
                                    f6 = (Float) observableField2.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = z.D(f6);
                            }
                            if ((j2 & j3) == 0) {
                                i2 = size;
                                textColor = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    i2 = size;
                                    textColor = (TextColor) observableField.e();
                                } else {
                                    i2 = size;
                                    textColor = null;
                                }
                            }
                            str = str3;
                            textStyleV2 = textStyleV5;
                        } else {
                            textStyleV3 = textStyleV4;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        f4 = f5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    j7 = 12416;
                }
                f5 = 0.0f;
                f3 = 0.0f;
                f2 = 0.0f;
                if ((j2 & j7) != 0) {
                    if (cVar != null) {
                        observableField5 = cVar.o;
                    } else {
                        observableField5 = null;
                    }
                    f4 = f5;
                    R(7, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    f4 = f5;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.r;
                    } else {
                        observableField4 = null;
                    }
                    textStyleV3 = textStyleV4;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    textStyleV3 = textStyleV4;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField3 = cVar.q;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        zIsEmpty = str3.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z = !zIsEmpty;
                } else {
                    str3 = null;
                    z = false;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField2 = cVar.w;
                    } else {
                        observableField2 = null;
                    }
                    R(10, observableField2);
                    if (observableField2 != null) {
                        f6 = (Float) observableField2.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = z.D(f6);
                }
                if ((j2 & j3) == 0) {
                    i2 = size;
                    textColor = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.s;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        i2 = size;
                        textColor = (TextColor) observableField.e();
                    } else {
                        i2 = size;
                        textColor = null;
                    }
                }
                str = str3;
                textStyleV2 = textStyleV5;
            } else {
                j5 = 12800;
            }
            if ((j2 & 12304) != 0) {
                if (cVar != null) {
                    observableInt = cVar.u;
                    j6 = 12544;
                    map = (HashMap) cVar.y.getF87262a();
                } else {
                    j6 = 12544;
                    observableInt = null;
                    map = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            } else {
                j6 = 12544;
                i3 = 0;
                map = null;
            }
            if ((j2 & 12320) != 0) {
                if (cVar != null) {
                    observableField6 = cVar.f50816m;
                } else {
                    observableField6 = null;
                }
                j7 = 12416;
                R(5, observableField6);
                if (observableField6 != null) {
                    lVar2 = (in.swiggy.dls.common_component_kit.model.l) observableField6.e();
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    f2 = lVar2.f79671a;
                    f5 = lVar2.f79673d;
                    f3 = lVar2.f79672c;
                }
                if ((j2 & j7) != 0) {
                    if (cVar != null) {
                        observableField5 = cVar.o;
                    } else {
                        observableField5 = null;
                    }
                    f4 = f5;
                    R(7, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.r;
                        } else {
                            observableField4 = null;
                        }
                        textStyleV3 = textStyleV4;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField3 = cVar.q;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str3 = (String) observableField3.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                zIsEmpty = str3.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z = !zIsEmpty;
                        } else {
                            str3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField2 = cVar.w;
                            } else {
                                observableField2 = null;
                            }
                            R(10, observableField2);
                            if (observableField2 != null) {
                                f6 = (Float) observableField2.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = z.D(f6);
                        }
                        if ((j2 & j3) == 0) {
                            i2 = size;
                            textColor = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.s;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                i2 = size;
                                textColor = (TextColor) observableField.e();
                            } else {
                                i2 = size;
                                textColor = null;
                            }
                        }
                        str = str3;
                        textStyleV2 = textStyleV5;
                    } else {
                        textStyleV3 = textStyleV4;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    f4 = f5;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.r;
                    } else {
                        observableField4 = null;
                    }
                    textStyleV3 = textStyleV4;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    textStyleV3 = textStyleV4;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField3 = cVar.q;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        zIsEmpty = str3.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z = !zIsEmpty;
                } else {
                    str3 = null;
                    z = false;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField2 = cVar.w;
                    } else {
                        observableField2 = null;
                    }
                    R(10, observableField2);
                    if (observableField2 != null) {
                        f6 = (Float) observableField2.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = z.D(f6);
                }
                if ((j2 & j3) == 0) {
                    i2 = size;
                    textColor = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.s;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        i2 = size;
                        textColor = (TextColor) observableField.e();
                    } else {
                        i2 = size;
                        textColor = null;
                    }
                }
                str = str3;
                textStyleV2 = textStyleV5;
            } else {
                j7 = 12416;
            }
            f5 = 0.0f;
            f3 = 0.0f;
            f2 = 0.0f;
            if ((j2 & j7) != 0) {
                if (cVar != null) {
                    observableField5 = cVar.o;
                } else {
                    observableField5 = null;
                }
                f4 = f5;
                R(7, observableField5);
                if (observableField5 != null) {
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.r;
                    } else {
                        observableField4 = null;
                    }
                    textStyleV3 = textStyleV4;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.q;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z = !zIsEmpty;
                    } else {
                        str3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField2 = cVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(10, observableField2);
                        if (observableField2 != null) {
                            f6 = (Float) observableField2.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = z.D(f6);
                    }
                    if ((j2 & j3) == 0) {
                        i2 = size;
                        textColor = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.s;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            i2 = size;
                            textColor = (TextColor) observableField.e();
                        } else {
                            i2 = size;
                            textColor = null;
                        }
                    }
                    str = str3;
                    textStyleV2 = textStyleV5;
                } else {
                    textStyleV3 = textStyleV4;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField3 = cVar.q;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        zIsEmpty = str3.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z = !zIsEmpty;
                } else {
                    str3 = null;
                    z = false;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField2 = cVar.w;
                    } else {
                        observableField2 = null;
                    }
                    R(10, observableField2);
                    if (observableField2 != null) {
                        f6 = (Float) observableField2.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = z.D(f6);
                }
                if ((j2 & j3) == 0) {
                    i2 = size;
                    textColor = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.s;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        i2 = size;
                        textColor = (TextColor) observableField.e();
                    } else {
                        i2 = size;
                        textColor = null;
                    }
                }
                str = str3;
                textStyleV2 = textStyleV5;
            } else {
                f4 = f5;
            }
            if ((j2 & j6) != 0) {
                if (cVar != null) {
                    observableField4 = cVar.r;
                } else {
                    observableField4 = null;
                }
                textStyleV3 = textStyleV4;
                R(8, observableField4);
                if (observableField4 != null) {
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField3 = cVar.q;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        zIsEmpty = str3.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z = !zIsEmpty;
                } else {
                    str3 = null;
                    z = false;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField2 = cVar.w;
                    } else {
                        observableField2 = null;
                    }
                    R(10, observableField2);
                    if (observableField2 != null) {
                        f6 = (Float) observableField2.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = z.D(f6);
                }
                if ((j2 & j3) == 0) {
                    i2 = size;
                    textColor = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.s;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        i2 = size;
                        textColor = (TextColor) observableField.e();
                    } else {
                        i2 = size;
                        textColor = null;
                    }
                }
                str = str3;
                textStyleV2 = textStyleV5;
            } else {
                textStyleV3 = textStyleV4;
            }
            if ((j2 & j5) != 0) {
                if (cVar != null) {
                    observableField3 = cVar.q;
                } else {
                    observableField3 = null;
                }
                R(9, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.e();
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    zIsEmpty = str3.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z = !zIsEmpty;
            } else {
                str3 = null;
                z = false;
            }
            if ((j2 & j4) == 0) {
                if (cVar != null) {
                    observableField2 = cVar.w;
                } else {
                    observableField2 = null;
                }
                R(10, observableField2);
                if (observableField2 != null) {
                    f6 = (Float) observableField2.e();
                } else {
                    f6 = null;
                }
                fD2 = z.D(f6);
            }
            if ((j2 & j3) == 0) {
                i2 = size;
                textColor = null;
            } else {
                if (cVar != null) {
                    observableField = cVar.s;
                } else {
                    observableField = null;
                }
                R(11, observableField);
                if (observableField != null) {
                    i2 = size;
                    textColor = (TextColor) observableField.e();
                } else {
                    i2 = size;
                    textColor = null;
                }
            }
            str = str3;
            textStyleV2 = textStyleV5;
        } else {
            j2 = j2;
            j3 = 14336;
            j4 = 13312;
            j5 = 12800;
            j6 = 12544;
            j7 = 12416;
            f2 = 0.0f;
            fD2 = 0.0f;
            fD = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            z = false;
            textColor = null;
            i2 = 0;
            observableArrayList = null;
            textStyleV2 = null;
            str = null;
            lVar = null;
            aVar = null;
            i3 = 0;
            map = null;
            z2 = false;
            str2 = null;
            textStyleV3 = null;
            textColor2 = null;
            gridLayoutOrientation = null;
        }
        if ((j2 & 12320) != 0) {
            v.A(this.y, f4);
            kotlin.jvm.internal.m.i0(this.y, f2);
            kotlin.jvm.internal.m.f0(this.y, f3);
        }
        if ((j2 & 12352) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, observableArrayList);
            in.swiggy.android.commonsui.bindingadapters.g.p0(i2, this.y, lVar);
        }
        if ((j2 & 12296) != 0) {
            w.t(this.y, aVar);
        }
        if ((j2 & 12304) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.w0(this.y, map, i3);
        }
        if ((j2 & 12288) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.L0(this.y, null, 0, false, false, gridLayoutOrientation, null, false, null, null);
        }
        if ((j2 & 12290) != 0) {
            DlsTextView dlsTextView = this.z;
            dlsTextView.getClass();
            ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
            if (layoutParams instanceof androidx.constraintlayout.widget.e) {
                ((androidx.constraintlayout.widget.e) layoutParams).w = (int) fD;
                dlsTextView.setLayoutParams(layoutParams);
            }
            kotlin.jvm.internal.m.i0(this.A, fD);
        }
        if ((j2 & j4) != 0) {
            DlsTextView dlsTextView2 = this.z;
            dlsTextView2.getClass();
            ViewGroup.LayoutParams layoutParams2 = dlsTextView2.getLayoutParams();
            if (layoutParams2 instanceof androidx.constraintlayout.widget.e) {
                ((androidx.constraintlayout.widget.e) layoutParams2).x = (int) fD2;
                dlsTextView2.setLayoutParams(layoutParams2);
            }
            kotlin.jvm.internal.m.j0(this.A, fD2);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.e0(this.z, textColor);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.U(this.z, textStyleV2);
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0(this.z, str);
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j2 & 12292) != 0) {
            com.facebook.appevents.c.e0(this.A, textColor2);
        }
        if ((j2 & j7) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.U(this.A, textStyleV3);
        }
        if ((j2 & 12289) != 0) {
            com.bumptech.glide.d.y0(this.A, str2);
            com.facebook.appevents.c.z0(this.A, z2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 8192L;
        }
        C();
    }
}
