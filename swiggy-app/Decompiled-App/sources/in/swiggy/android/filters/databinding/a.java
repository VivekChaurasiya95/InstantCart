package in.swiggy.android.filters.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.utils.k;
import in.swiggy.android.view.SwiggyImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray O;
    public final TextButton A;
    public final ConstraintLayout B;
    public final LinearLayout C;
    public final DlsTextView D;
    public final EditText E;
    public final RecyclerView F;
    public final ImageView G;
    public final ConstraintLayout H;
    public final DlsTextView I;
    public in.swiggy.android.feature.offers.newsortfilter.viewmodel.c J;
    public final ImageView K;
    public in.swiggy.android.commonapp.databinding.d L;
    public w0 M;
    public long N;
    public final SwiggyImageView w;
    public final View x;
    public final LinearLayout y;
    public final NormalButton z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.filters.f.searchIcon, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 14, null, O);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[2];
        View view2 = (View) objArrX[9];
        LinearLayout linearLayout = (LinearLayout) objArrX[10];
        NormalButton normalButton = (NormalButton) objArrX[11];
        TextButton textButton = (TextButton) objArrX[12];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        EditText editText = (EditText) objArrX[4];
        RecyclerView recyclerView = (RecyclerView) objArrX[5];
        ImageView imageView = (ImageView) objArrX[13];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = swiggyImageView;
        this.x = view2;
        this.y = linearLayout;
        this.z = normalButton;
        this.A = textButton;
        this.B = constraintLayout;
        this.C = linearLayout2;
        this.D = dlsTextView;
        this.E = editText;
        this.F = recyclerView;
        this.G = imageView;
        this.H = constraintLayout2;
        this.I = dlsTextView2;
        this.N = -1L;
        swiggyImageView.setTag(null);
        view2.setTag(null);
        linearLayout.setTag(null);
        normalButton.setTag(null);
        textButton.setTag(null);
        constraintLayout.setTag(null);
        linearLayout2.setTag(null);
        dlsTextView.setTag(null);
        editText.setTag(null);
        recyclerView.setTag(null);
        ImageView imageView2 = (ImageView) objArrX[8];
        this.K = imageView2;
        imageView2.setTag(null);
        constraintLayout2.setTag(null);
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
                    this.N |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 256;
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
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar = (in.swiggy.android.feature.offers.newsortfilter.viewmodel.c) obj;
        R(0, cVar);
        this.J = cVar;
        synchronized (this) {
            this.N |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:33:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0112  */
    /* JADX WARN: Code duplicated, block: B:39:0x0119  */
    /* JADX WARN: Code duplicated, block: B:40:0x0120  */
    /* JADX WARN: Code duplicated, block: B:44:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x012b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0131  */
    /* JADX WARN: Code duplicated, block: B:50:0x0138  */
    /* JADX WARN: Code duplicated, block: B:51:0x013b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0154  */
    /* JADX WARN: Code duplicated, block: B:62:0x015b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:69:0x016b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173  */
    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0182  */
    /* JADX WARN: Code duplicated, block: B:80:0x0187  */
    /* JADX WARN: Code duplicated, block: B:83:0x018f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x019e  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01bb  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        int i5;
        boolean z4;
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.a aVar;
        in.swiggy.android.docamerapaybill.fragments.g gVar;
        ArrayList arrayList;
        String str;
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.a aVar2;
        in.swiggy.android.commonapp.databinding.d dVar;
        w0 w0Var;
        ThemeType themeType;
        ThemeType themeType2;
        TextColor textColor;
        String str2;
        in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType3;
        BusinessLine businessLine;
        String str3;
        q qVar;
        String str4;
        ThemeCategories themeCategories;
        String str5;
        int i6;
        int i7;
        int i8;
        in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType4;
        ArrayList arrayList2;
        String str6;
        in.swiggy.android.commonapp.databinding.d dVar2;
        ThemeCategories themeCategories2;
        boolean z5;
        String str7;
        boolean z6;
        TextColor textColor2;
        boolean z7;
        boolean z8;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.N;
            this.N = 0L;
        }
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar = this.J;
        boolean z9 = false;
        if ((1023 & j2) != 0) {
            j3 = 641;
            if ((j2 & 513) == 0 || cVar == null) {
                j4 = 577;
                j5 = 545;
                j6 = 529;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i8 = 0;
                themeType4 = null;
                arrayList2 = null;
                str = null;
                str6 = null;
                gVar = null;
                w0Var = null;
                themeType = null;
                themeType2 = null;
                businessLine = null;
                aVar2 = null;
                dVar2 = null;
                themeCategories2 = null;
                aVar = null;
            } else {
                int i9 = cVar.c1;
                themeType = cVar.p1;
                j4 = 577;
                BusinessLine businessLine2 = cVar.Y;
                in.swiggy.android.feature.offers.newsortfilter.viewmodel.a aVar3 = cVar.e1;
                j5 = 545;
                int i10 = cVar.A0;
                in.swiggy.android.commonapp.databinding.d dVar3 = this.L;
                if (dVar3 == null) {
                    dVar3 = new in.swiggy.android.commonapp.databinding.d(3);
                    this.L = dVar3;
                }
                dVar3.b = cVar;
                j6 = 529;
                ThemeCategories themeCategories3 = cVar.c0;
                in.swiggy.android.docamerapaybill.fragments.g gVar2 = cVar.x1;
                String str8 = cVar.P;
                w0Var = this.M;
                if (w0Var == null) {
                    w0Var = new w0(13);
                    this.M = w0Var;
                }
                w0Var.b = cVar;
                int i11 = cVar.C0;
                i6 = cVar.p0;
                in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType5 = cVar.Z;
                aVar = cVar.g1;
                i8 = i11;
                ArrayList arrayListL = a0.l(new in.swiggy.android.utils.b(cVar.f4().getString(in.swiggy.android.filters.h.sort_filter_clear_filters), cVar.e1), new in.swiggy.android.utils.b(cVar.f4().getString(in.swiggy.android.filters.h.sort_filter_apply_filter), cVar.g1), new in.swiggy.android.utils.b(cVar.f4().getString(in.swiggy.android.filters.h.sort_filter_dismiss), new in.swiggy.android.feature.offers.newsortfilter.viewmodel.a(cVar, 2)));
                str = cVar.Q;
                str6 = str8;
                i5 = i9;
                gVar = gVar2;
                arrayList2 = arrayListL;
                themeType4 = themeType5;
                themeCategories2 = themeCategories3;
                dVar2 = dVar3;
                i7 = i10;
                aVar2 = aVar3;
                businessLine = businessLine2;
                themeType2 = themeType;
            }
            if ((j2 & 515) != 0) {
                themeType3 = themeType4;
                ObservableBoolean observableBoolean4 = cVar != null ? cVar.L : null;
                arrayList = arrayList2;
                R(1, observableBoolean4);
                if (observableBoolean4 != null) {
                    z5 = observableBoolean4.b;
                }
                if ((j2 & 517) != 0) {
                    if (cVar != null) {
                        observableField3 = cVar.X;
                    } else {
                        observableField3 = null;
                    }
                    z4 = z5;
                    R(2, observableField3);
                    str7 = observableField3 != null ? (String) observableField3.e() : null;
                    if ((j2 & 521) != 0) {
                        if (cVar != null) {
                            observableBoolean3 = cVar.M;
                        } else {
                            observableBoolean3 = null;
                        }
                        str3 = str7;
                        R(3, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z6 = observableBoolean3.b;
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.W;
                            } else {
                                observableField2 = null;
                            }
                            z3 = z6;
                            R(4, observableField2);
                            textColor2 = observableField2 != null ? (TextColor) observableField2.e() : null;
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableBoolean2 = cVar.V;
                                } else {
                                    observableBoolean2 = null;
                                }
                                textColor = textColor2;
                                R(5, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z7 = observableBoolean2.b;
                                }
                                if ((j2 & j4) != 0) {
                                    if (cVar != null) {
                                        observableBoolean = cVar.U;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z8 = z7;
                                    R(6, observableBoolean);
                                    if (observableBoolean != null) {
                                        z9 = observableBoolean.b;
                                    }
                                } else {
                                    z8 = z7;
                                }
                                if ((j2 & 641) != 0) {
                                    if (cVar != null) {
                                        qVar = cVar.O;
                                    } else {
                                        qVar = null;
                                    }
                                    T(7, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & 769) == 0) {
                                    themeCategories = themeCategories2;
                                    i3 = i8;
                                    str4 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.N;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        int i12 = i8;
                                        str4 = (String) observableField.e();
                                        i3 = i12;
                                        themeCategories = themeCategories2;
                                    } else {
                                        themeCategories = themeCategories2;
                                        i3 = i8;
                                        str4 = null;
                                    }
                                }
                                i4 = i6;
                                dVar = dVar2;
                                z2 = z9;
                                str2 = str6;
                                i2 = i7;
                                z = z8;
                            } else {
                                textColor = textColor2;
                            }
                            z7 = false;
                            if ((j2 & j4) != 0) {
                                if (cVar != null) {
                                    observableBoolean = cVar.U;
                                } else {
                                    observableBoolean = null;
                                }
                                z8 = z7;
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    z9 = observableBoolean.b;
                                }
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & 641) != 0) {
                                if (cVar != null) {
                                    qVar = cVar.O;
                                } else {
                                    qVar = null;
                                }
                                T(7, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & 769) == 0) {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.N;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    int i13 = i8;
                                    str4 = (String) observableField.e();
                                    i3 = i13;
                                    themeCategories = themeCategories2;
                                } else {
                                    themeCategories = themeCategories2;
                                    i3 = i8;
                                    str4 = null;
                                }
                            }
                            i4 = i6;
                            dVar = dVar2;
                            z2 = z9;
                            str2 = str6;
                            i2 = i7;
                            z = z8;
                        } else {
                            z3 = z6;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableBoolean2 = cVar.V;
                            } else {
                                observableBoolean2 = null;
                            }
                            textColor = textColor2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            }
                            if ((j2 & j4) != 0) {
                                if (cVar != null) {
                                    observableBoolean = cVar.U;
                                } else {
                                    observableBoolean = null;
                                }
                                z8 = z7;
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    z9 = observableBoolean.b;
                                }
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & 641) != 0) {
                                if (cVar != null) {
                                    qVar = cVar.O;
                                } else {
                                    qVar = null;
                                }
                                T(7, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & 769) == 0) {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.N;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    int i14 = i8;
                                    str4 = (String) observableField.e();
                                    i3 = i14;
                                    themeCategories = themeCategories2;
                                } else {
                                    themeCategories = themeCategories2;
                                    i3 = i8;
                                    str4 = null;
                                }
                            }
                            i4 = i6;
                            dVar = dVar2;
                            z2 = z9;
                            str2 = str6;
                            i2 = i7;
                            z = z8;
                        } else {
                            textColor = textColor2;
                        }
                        z7 = false;
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i15 = i8;
                                str4 = (String) observableField.e();
                                i3 = i15;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        str3 = str7;
                    }
                    z6 = false;
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.W;
                        } else {
                            observableField2 = null;
                        }
                        z3 = z6;
                        R(4, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableBoolean2 = cVar.V;
                            } else {
                                observableBoolean2 = null;
                            }
                            textColor = textColor2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            }
                            if ((j2 & j4) != 0) {
                                if (cVar != null) {
                                    observableBoolean = cVar.U;
                                } else {
                                    observableBoolean = null;
                                }
                                z8 = z7;
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    z9 = observableBoolean.b;
                                }
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & 641) != 0) {
                                if (cVar != null) {
                                    qVar = cVar.O;
                                } else {
                                    qVar = null;
                                }
                                T(7, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & 769) == 0) {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.N;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    int i16 = i8;
                                    str4 = (String) observableField.e();
                                    i3 = i16;
                                    themeCategories = themeCategories2;
                                } else {
                                    themeCategories = themeCategories2;
                                    i3 = i8;
                                    str4 = null;
                                }
                            }
                            i4 = i6;
                            dVar = dVar2;
                            z2 = z9;
                            str2 = str6;
                            i2 = i7;
                            z = z8;
                        } else {
                            textColor = textColor2;
                        }
                        z7 = false;
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i17 = i8;
                                str4 = (String) observableField.e();
                                i3 = i17;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        z3 = z6;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableBoolean2 = cVar.V;
                        } else {
                            observableBoolean2 = null;
                        }
                        textColor = textColor2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        }
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i18 = i8;
                                str4 = (String) observableField.e();
                                i3 = i18;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        textColor = textColor2;
                    }
                    z7 = false;
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i19 = i8;
                            str4 = (String) observableField.e();
                            i3 = i19;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    z4 = z5;
                }
                if ((j2 & 521) != 0) {
                    if (cVar != null) {
                        observableBoolean3 = cVar.M;
                    } else {
                        observableBoolean3 = null;
                    }
                    str3 = str7;
                    R(3, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z6 = observableBoolean3.b;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.W;
                        } else {
                            observableField2 = null;
                        }
                        z3 = z6;
                        R(4, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableBoolean2 = cVar.V;
                            } else {
                                observableBoolean2 = null;
                            }
                            textColor = textColor2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            }
                            if ((j2 & j4) != 0) {
                                if (cVar != null) {
                                    observableBoolean = cVar.U;
                                } else {
                                    observableBoolean = null;
                                }
                                z8 = z7;
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    z9 = observableBoolean.b;
                                }
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & 641) != 0) {
                                if (cVar != null) {
                                    qVar = cVar.O;
                                } else {
                                    qVar = null;
                                }
                                T(7, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & 769) == 0) {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.N;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    int i110 = i8;
                                    str4 = (String) observableField.e();
                                    i3 = i110;
                                    themeCategories = themeCategories2;
                                } else {
                                    themeCategories = themeCategories2;
                                    i3 = i8;
                                    str4 = null;
                                }
                            }
                            i4 = i6;
                            dVar = dVar2;
                            z2 = z9;
                            str2 = str6;
                            i2 = i7;
                            z = z8;
                        } else {
                            textColor = textColor2;
                        }
                        z7 = false;
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i111 = i8;
                                str4 = (String) observableField.e();
                                i3 = i111;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        z3 = z6;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableBoolean2 = cVar.V;
                        } else {
                            observableBoolean2 = null;
                        }
                        textColor = textColor2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        }
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i112 = i8;
                                str4 = (String) observableField.e();
                                i3 = i112;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        textColor = textColor2;
                    }
                    z7 = false;
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i113 = i8;
                            str4 = (String) observableField.e();
                            i3 = i113;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    str3 = str7;
                }
                z6 = false;
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.W;
                    } else {
                        observableField2 = null;
                    }
                    z3 = z6;
                    R(4, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableBoolean2 = cVar.V;
                        } else {
                            observableBoolean2 = null;
                        }
                        textColor = textColor2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        }
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i114 = i8;
                                str4 = (String) observableField.e();
                                i3 = i114;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        textColor = textColor2;
                    }
                    z7 = false;
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i115 = i8;
                            str4 = (String) observableField.e();
                            i3 = i115;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    z3 = z6;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableBoolean2 = cVar.V;
                    } else {
                        observableBoolean2 = null;
                    }
                    textColor = textColor2;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    }
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i116 = i8;
                            str4 = (String) observableField.e();
                            i3 = i116;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    textColor = textColor2;
                }
                z7 = false;
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableBoolean = cVar.U;
                    } else {
                        observableBoolean = null;
                    }
                    z8 = z7;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z9 = observableBoolean.b;
                    }
                } else {
                    z8 = z7;
                }
                if ((j2 & 641) != 0) {
                    if (cVar != null) {
                        qVar = cVar.O;
                    } else {
                        qVar = null;
                    }
                    T(7, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & 769) == 0) {
                    themeCategories = themeCategories2;
                    i3 = i8;
                    str4 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.N;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        int i117 = i8;
                        str4 = (String) observableField.e();
                        i3 = i117;
                        themeCategories = themeCategories2;
                    } else {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    }
                }
                i4 = i6;
                dVar = dVar2;
                z2 = z9;
                str2 = str6;
                i2 = i7;
                z = z8;
            } else {
                themeType3 = themeType4;
                arrayList = arrayList2;
            }
            z5 = false;
            if ((j2 & 517) != 0) {
                if (cVar != null) {
                    observableField3 = cVar.X;
                } else {
                    observableField3 = null;
                }
                z4 = z5;
                R(2, observableField3);
                if (observableField3 != null) {
                }
                if ((j2 & 521) != 0) {
                    if (cVar != null) {
                        observableBoolean3 = cVar.M;
                    } else {
                        observableBoolean3 = null;
                    }
                    str3 = str7;
                    R(3, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z6 = observableBoolean3.b;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.W;
                        } else {
                            observableField2 = null;
                        }
                        z3 = z6;
                        R(4, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableBoolean2 = cVar.V;
                            } else {
                                observableBoolean2 = null;
                            }
                            textColor = textColor2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            }
                            if ((j2 & j4) != 0) {
                                if (cVar != null) {
                                    observableBoolean = cVar.U;
                                } else {
                                    observableBoolean = null;
                                }
                                z8 = z7;
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    z9 = observableBoolean.b;
                                }
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & 641) != 0) {
                                if (cVar != null) {
                                    qVar = cVar.O;
                                } else {
                                    qVar = null;
                                }
                                T(7, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & 769) == 0) {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.N;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    int i118 = i8;
                                    str4 = (String) observableField.e();
                                    i3 = i118;
                                    themeCategories = themeCategories2;
                                } else {
                                    themeCategories = themeCategories2;
                                    i3 = i8;
                                    str4 = null;
                                }
                            }
                            i4 = i6;
                            dVar = dVar2;
                            z2 = z9;
                            str2 = str6;
                            i2 = i7;
                            z = z8;
                        } else {
                            textColor = textColor2;
                        }
                        z7 = false;
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i119 = i8;
                                str4 = (String) observableField.e();
                                i3 = i119;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        z3 = z6;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableBoolean2 = cVar.V;
                        } else {
                            observableBoolean2 = null;
                        }
                        textColor = textColor2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        }
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i1110 = i8;
                                str4 = (String) observableField.e();
                                i3 = i1110;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        textColor = textColor2;
                    }
                    z7 = false;
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i1111 = i8;
                            str4 = (String) observableField.e();
                            i3 = i1111;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    str3 = str7;
                }
                z6 = false;
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.W;
                    } else {
                        observableField2 = null;
                    }
                    z3 = z6;
                    R(4, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableBoolean2 = cVar.V;
                        } else {
                            observableBoolean2 = null;
                        }
                        textColor = textColor2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        }
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i1112 = i8;
                                str4 = (String) observableField.e();
                                i3 = i1112;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        textColor = textColor2;
                    }
                    z7 = false;
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i1113 = i8;
                            str4 = (String) observableField.e();
                            i3 = i1113;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    z3 = z6;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableBoolean2 = cVar.V;
                    } else {
                        observableBoolean2 = null;
                    }
                    textColor = textColor2;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    }
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i1114 = i8;
                            str4 = (String) observableField.e();
                            i3 = i1114;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    textColor = textColor2;
                }
                z7 = false;
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableBoolean = cVar.U;
                    } else {
                        observableBoolean = null;
                    }
                    z8 = z7;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z9 = observableBoolean.b;
                    }
                } else {
                    z8 = z7;
                }
                if ((j2 & 641) != 0) {
                    if (cVar != null) {
                        qVar = cVar.O;
                    } else {
                        qVar = null;
                    }
                    T(7, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & 769) == 0) {
                    themeCategories = themeCategories2;
                    i3 = i8;
                    str4 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.N;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        int i1115 = i8;
                        str4 = (String) observableField.e();
                        i3 = i1115;
                        themeCategories = themeCategories2;
                    } else {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    }
                }
                i4 = i6;
                dVar = dVar2;
                z2 = z9;
                str2 = str6;
                i2 = i7;
                z = z8;
            } else {
                z4 = z5;
            }
            if ((j2 & 521) != 0) {
                if (cVar != null) {
                    observableBoolean3 = cVar.M;
                } else {
                    observableBoolean3 = null;
                }
                str3 = str7;
                R(3, observableBoolean3);
                if (observableBoolean3 != null) {
                    z6 = observableBoolean3.b;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.W;
                    } else {
                        observableField2 = null;
                    }
                    z3 = z6;
                    R(4, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableBoolean2 = cVar.V;
                        } else {
                            observableBoolean2 = null;
                        }
                        textColor = textColor2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        }
                        if ((j2 & j4) != 0) {
                            if (cVar != null) {
                                observableBoolean = cVar.U;
                            } else {
                                observableBoolean = null;
                            }
                            z8 = z7;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            }
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & 641) != 0) {
                            if (cVar != null) {
                                qVar = cVar.O;
                            } else {
                                qVar = null;
                            }
                            T(7, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & 769) == 0) {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.N;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                int i1116 = i8;
                                str4 = (String) observableField.e();
                                i3 = i1116;
                                themeCategories = themeCategories2;
                            } else {
                                themeCategories = themeCategories2;
                                i3 = i8;
                                str4 = null;
                            }
                        }
                        i4 = i6;
                        dVar = dVar2;
                        z2 = z9;
                        str2 = str6;
                        i2 = i7;
                        z = z8;
                    } else {
                        textColor = textColor2;
                    }
                    z7 = false;
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i1117 = i8;
                            str4 = (String) observableField.e();
                            i3 = i1117;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    z3 = z6;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableBoolean2 = cVar.V;
                    } else {
                        observableBoolean2 = null;
                    }
                    textColor = textColor2;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    }
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i1118 = i8;
                            str4 = (String) observableField.e();
                            i3 = i1118;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    textColor = textColor2;
                }
                z7 = false;
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableBoolean = cVar.U;
                    } else {
                        observableBoolean = null;
                    }
                    z8 = z7;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z9 = observableBoolean.b;
                    }
                } else {
                    z8 = z7;
                }
                if ((j2 & 641) != 0) {
                    if (cVar != null) {
                        qVar = cVar.O;
                    } else {
                        qVar = null;
                    }
                    T(7, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & 769) == 0) {
                    themeCategories = themeCategories2;
                    i3 = i8;
                    str4 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.N;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        int i1119 = i8;
                        str4 = (String) observableField.e();
                        i3 = i1119;
                        themeCategories = themeCategories2;
                    } else {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    }
                }
                i4 = i6;
                dVar = dVar2;
                z2 = z9;
                str2 = str6;
                i2 = i7;
                z = z8;
            } else {
                str3 = str7;
            }
            z6 = false;
            if ((j2 & j6) != 0) {
                if (cVar != null) {
                    observableField2 = cVar.W;
                } else {
                    observableField2 = null;
                }
                z3 = z6;
                R(4, observableField2);
                if (observableField2 != null) {
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableBoolean2 = cVar.V;
                    } else {
                        observableBoolean2 = null;
                    }
                    textColor = textColor2;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    }
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableBoolean = cVar.U;
                        } else {
                            observableBoolean = null;
                        }
                        z8 = z7;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        }
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & 641) != 0) {
                        if (cVar != null) {
                            qVar = cVar.O;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & 769) == 0) {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.N;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            int i11110 = i8;
                            str4 = (String) observableField.e();
                            i3 = i11110;
                            themeCategories = themeCategories2;
                        } else {
                            themeCategories = themeCategories2;
                            i3 = i8;
                            str4 = null;
                        }
                    }
                    i4 = i6;
                    dVar = dVar2;
                    z2 = z9;
                    str2 = str6;
                    i2 = i7;
                    z = z8;
                } else {
                    textColor = textColor2;
                }
                z7 = false;
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableBoolean = cVar.U;
                    } else {
                        observableBoolean = null;
                    }
                    z8 = z7;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z9 = observableBoolean.b;
                    }
                } else {
                    z8 = z7;
                }
                if ((j2 & 641) != 0) {
                    if (cVar != null) {
                        qVar = cVar.O;
                    } else {
                        qVar = null;
                    }
                    T(7, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & 769) == 0) {
                    themeCategories = themeCategories2;
                    i3 = i8;
                    str4 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.N;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        int i11111 = i8;
                        str4 = (String) observableField.e();
                        i3 = i11111;
                        themeCategories = themeCategories2;
                    } else {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    }
                }
                i4 = i6;
                dVar = dVar2;
                z2 = z9;
                str2 = str6;
                i2 = i7;
                z = z8;
            } else {
                z3 = z6;
            }
            if ((j2 & j5) != 0) {
                if (cVar != null) {
                    observableBoolean2 = cVar.V;
                } else {
                    observableBoolean2 = null;
                }
                textColor = textColor2;
                R(5, observableBoolean2);
                if (observableBoolean2 != null) {
                    z7 = observableBoolean2.b;
                }
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableBoolean = cVar.U;
                    } else {
                        observableBoolean = null;
                    }
                    z8 = z7;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z9 = observableBoolean.b;
                    }
                } else {
                    z8 = z7;
                }
                if ((j2 & 641) != 0) {
                    if (cVar != null) {
                        qVar = cVar.O;
                    } else {
                        qVar = null;
                    }
                    T(7, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & 769) == 0) {
                    themeCategories = themeCategories2;
                    i3 = i8;
                    str4 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.N;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        int i11112 = i8;
                        str4 = (String) observableField.e();
                        i3 = i11112;
                        themeCategories = themeCategories2;
                    } else {
                        themeCategories = themeCategories2;
                        i3 = i8;
                        str4 = null;
                    }
                }
                i4 = i6;
                dVar = dVar2;
                z2 = z9;
                str2 = str6;
                i2 = i7;
                z = z8;
            } else {
                textColor = textColor2;
            }
            z7 = false;
            if ((j2 & j4) != 0) {
                if (cVar != null) {
                    observableBoolean = cVar.U;
                } else {
                    observableBoolean = null;
                }
                z8 = z7;
                R(6, observableBoolean);
                if (observableBoolean != null) {
                    z9 = observableBoolean.b;
                }
            } else {
                z8 = z7;
            }
            if ((j2 & 641) != 0) {
                if (cVar != null) {
                    qVar = cVar.O;
                } else {
                    qVar = null;
                }
                T(7, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & 769) == 0) {
                themeCategories = themeCategories2;
                i3 = i8;
                str4 = null;
            } else {
                if (cVar != null) {
                    observableField = cVar.N;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    int i11113 = i8;
                    str4 = (String) observableField.e();
                    i3 = i11113;
                    themeCategories = themeCategories2;
                } else {
                    themeCategories = themeCategories2;
                    i3 = i8;
                    str4 = null;
                }
            }
            i4 = i6;
            dVar = dVar2;
            z2 = z9;
            str2 = str6;
            i2 = i7;
            z = z8;
        } else {
            j2 = j2;
            j3 = 641;
            j4 = 577;
            j5 = 545;
            j6 = 529;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z = false;
            z2 = false;
            z3 = false;
            i5 = 0;
            z4 = false;
            aVar = null;
            gVar = null;
            arrayList = null;
            str = null;
            aVar2 = null;
            dVar = null;
            w0Var = null;
            themeType = null;
            themeType2 = null;
            textColor = null;
            str2 = null;
            themeType3 = null;
            businessLine = null;
            str3 = null;
            qVar = null;
            str4 = null;
            themeCategories = null;
        }
        long j7 = j2 & 513;
        HashMap map = j7 != 0 ? (HashMap) in.swiggy.android.filtergroup.c.f50701c.getF87262a() : null;
        if ((j2 & 512) != 0) {
            if (z.p >= 4) {
                SwiggyImageView swiggyImageView = this.w;
                swiggyImageView.setContentDescription(swiggyImageView.getResources().getString(in.swiggy.android.filters.h.sort_filter_close));
            }
            SwiggyImageView swiggyImageView2 = this.w;
            com.facebook.appevents.c.W(swiggyImageView2, swiggyImageView2.getResources().getString(in.swiggy.android.filters.h.sort_filter_close), null, null, null, null);
            com.facebook.appevents.c.n0(this.F, true);
        } else {
            z2 = z2;
        }
        if (j7 != 0) {
            this.w.setImageResource(i3);
            com.facebook.appevents.c.o0(this.w, w0Var);
            u.k(this.x, i4);
            u.k(this.y, i4);
            com.facebook.appevents.c.o0(this.z, aVar);
            com.bumptech.glide.e.S(this.z, themeType);
            com.facebook.appevents.c.o0(this.A, aVar2);
            this.A.setTheme(themeType2);
            com.facebook.appevents.c.Z(this.B, i2);
            k.l(this.B, arrayList);
            this.E.setHint(str);
            EditText editText = this.E;
            WeakHashMap weakHashMap = in.swiggy.android.g.f51602a;
            editText.getClass();
            editText.setOnFocusChangeListener(gVar);
            com.bumptech.glide.d.z0(this.E, dVar, null);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.F, map, true, false, null, themeType3, 0, 0, businessLine, false, themeCategories);
            com.facebook.appevents.c.Z(this.H, i5);
            com.bumptech.glide.d.y0(this.I, str2);
        }
        if ((j2 & j4) != 0) {
            this.z.setEnabled(z2);
        }
        if ((j2 & j5) != 0) {
            this.A.setEnabled(z);
        }
        if ((j2 & j6) != 0) {
            this.A.setThemedTextColor(textColor);
        }
        if ((j2 & 521) != 0) {
            com.facebook.appevents.c.z0(this.C, z3);
        }
        if ((j2 & 769) != 0) {
            if (z.p >= 4) {
                str5 = str4;
                this.D.setContentDescription(str5);
            } else {
                str5 = str4;
            }
            com.bumptech.glide.d.y0(this.D, str5);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.F, qVar);
        }
        if ((j2 & 517) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.K, str3);
        }
        if ((j2 & 515) != 0) {
            com.facebook.appevents.c.z0(this.H, z4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.N = 512L;
        }
        C();
    }
}
