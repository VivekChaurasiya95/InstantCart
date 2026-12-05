package in.swiggy.android.imshoppinglist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.dls.icon.DlsIcon;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends z {
    public static final SparseIntArray I;
    public final DlsIcon A;
    public final AppCompatImageView B;
    public in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g C;
    public p D;
    public p E;
    public p F;
    public final com.google.android.material.snackbar.e G;
    public long H;
    public final SwiggyEditTextView w;
    public final CardView x;
    public final View y;
    public final DlsIcon z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.layout_search_query, 6);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.search_query_container, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, null, I);
        SwiggyEditTextView swiggyEditTextView = (SwiggyEditTextView) objArrX[1];
        CardView cardView = (CardView) objArrX[0];
        View view2 = (View) objArrX[4];
        DlsIcon dlsIcon = (DlsIcon) objArrX[5];
        DlsIcon dlsIcon2 = (DlsIcon) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        this.w = swiggyEditTextView;
        this.x = cardView;
        this.y = view2;
        this.z = dlsIcon;
        this.A = dlsIcon2;
        this.B = appCompatImageView;
        this.G = new com.google.android.material.snackbar.e(this, 23);
        this.H = -1L;
        swiggyEditTextView.setTag(null);
        cardView.setTag(null);
        view2.setTag(null);
        dlsIcon.setTag(null);
        dlsIcon2.setTag(null);
        appCompatImageView.setTag(null);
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 256;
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
        Z((in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g) obj);
        return true;
    }

    public final void Z(in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVar) {
        this.C = gVar;
        synchronized (this) {
            this.H |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x016d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0170  */
    /* JADX WARN: Code duplicated, block: B:106:0x0177  */
    /* JADX WARN: Code duplicated, block: B:107:0x017a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0183  */
    /* JADX WARN: Code duplicated, block: B:113:0x0188  */
    /* JADX WARN: Code duplicated, block: B:116:0x0190  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x010c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0111  */
    /* JADX WARN: Code duplicated, block: B:83:0x0119  */
    /* JADX WARN: Code duplicated, block: B:84:0x0120  */
    /* JADX WARN: Code duplicated, block: B:86:0x0123  */
    /* JADX WARN: Code duplicated, block: B:87:0x0128  */
    /* JADX WARN: Code duplicated, block: B:89:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x012d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0132  */
    /* JADX WARN: Code duplicated, block: B:95:0x0139  */
    /* JADX WARN: Code duplicated, block: B:96:0x0146  */
    /* JADX WARN: Code duplicated, block: B:98:0x015a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b bVar;
        p pVar;
        boolean z;
        Boolean bool;
        in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b bVar2;
        boolean z2;
        boolean z3;
        int i2;
        p pVar2;
        String str;
        View.OnFocusChangeListener onFocusChangeListener;
        p pVar3;
        in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b bVar3;
        boolean z4;
        boolean z5;
        String str2;
        boolean z6;
        boolean z7;
        p pVar4;
        View.OnFocusChangeListener onFocusChangeListener2;
        p pVar5;
        in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b bVar4;
        in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b bVar5;
        boolean z8;
        long j8;
        long j9;
        long j10;
        String str3;
        boolean z9;
        String str4;
        long j11;
        boolean z10;
        boolean z11;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        boolean zIsEmpty;
        SwiggyEditTextView swiggyEditTextView;
        String string;
        long j12;
        ObservableBoolean observableBoolean3;
        ObservableField observableField2;
        ObservableBoolean observableBoolean4;
        ObservableFloat observableFloat;
        ObservableBoolean observableBoolean5;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVar = this.C;
        long j13 = 2047 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j13 != 0) {
            j4 = 1664;
            if ((j2 & 1536) == 0 || gVar == null) {
                j5 = 1600;
                j6 = 1568;
                j7 = 1552;
                pVar4 = null;
                onFocusChangeListener2 = null;
                pVar5 = null;
                bVar4 = null;
                bVar = null;
                pVar = null;
                bVar5 = null;
            } else {
                pVar4 = this.D;
                if (pVar4 == null) {
                    pVar4 = new p(2);
                    this.D = pVar4;
                }
                pVar4.b = gVar;
                j5 = 1600;
                onFocusChangeListener2 = (View.OnFocusChangeListener) gVar.s.getF87262a();
                pVar5 = this.E;
                if (pVar5 == null) {
                    pVar5 = new p(0);
                    this.E = pVar5;
                }
                pVar5.b = gVar;
                j6 = 1568;
                bVar4 = gVar.u;
                bVar = gVar.x;
                j7 = 1552;
                pVar = this.F;
                if (pVar == null) {
                    pVar = new p(1);
                    this.F = pVar;
                }
                pVar.b = gVar;
                bVar5 = gVar.t;
            }
            if ((j2 & 1793) != 0) {
                if (gVar != null) {
                    observableBoolean5 = gVar.f53311k;
                    observableInt = gVar.f53312l;
                } else {
                    observableBoolean5 = null;
                    observableInt = null;
                }
                R(0, observableBoolean5);
                R(8, observableInt);
                z8 = observableBoolean5 != null ? observableBoolean5.b : false;
                int i3 = observableInt != null ? observableInt.b : 0;
                if ((j2 & 1538) != 0) {
                    if (gVar != null) {
                        observableFloat = gVar.f53313m;
                    } else {
                        observableFloat = null;
                    }
                    R(1, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                }
                if ((j2 & 1540) != 0) {
                    if (gVar != null) {
                        observableBoolean4 = gVar.f53307g;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(2, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z7 = observableBoolean4.b;
                    } else {
                        z7 = false;
                    }
                    z6 = !z7;
                } else {
                    z7 = false;
                    z6 = false;
                }
                if ((j2 & 1544) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.w;
                    } else {
                        observableField2 = null;
                    }
                    j8 = j2;
                    R(3, observableField2);
                    Boolean bool2 = observableField2 != null ? (Boolean) observableField2.e() : null;
                    if ((j8 & j7) == 0) {
                        z2 = false;
                    } else {
                        if (gVar != null) {
                            observableBoolean3 = gVar.f53310j;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(4, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z2 = observableBoolean3.b;
                        } else {
                            z2 = false;
                        }
                    }
                    j9 = j8 & j6;
                    Boolean bool3 = bool2;
                    if (j9 != 0) {
                        if (gVar != null) {
                            observableField = gVar.f53309i;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            zIsEmpty = str4.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if (j9 != 0) {
                            if (zIsEmpty) {
                                j12 = 20480;
                            } else {
                                j12 = 10240;
                            }
                            j8 |= j12;
                        }
                        swiggyEditTextView = this.w;
                        if (zIsEmpty) {
                            string = swiggyEditTextView.getResources().getString(in.swiggy.android.imshoppinglist.f.action_search);
                        } else {
                            string = swiggyEditTextView.getResources().getString(in.swiggy.android.imshoppinglist.f.action_edit);
                        }
                        str3 = string;
                        long j14 = j8;
                        z9 = zIsEmpty;
                        j10 = j14;
                    } else {
                        j10 = j8;
                        str3 = null;
                        z9 = false;
                        str4 = null;
                    }
                    j11 = j10;
                    if ((j10 & j5) == 0) {
                        z10 = false;
                    } else {
                        if (gVar != null) {
                            observableBoolean2 = gVar.f53306f;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(6, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z10 = observableBoolean2.b;
                        } else {
                            z10 = false;
                        }
                    }
                    if ((j11 & 1664) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.v;
                        } else {
                            observableBoolean = null;
                        }
                        z11 = z10;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z12 = observableBoolean.b;
                            float f4 = f3;
                            z4 = z12;
                            f2 = f4;
                        }
                        z3 = z8;
                        pVar3 = pVar5;
                        str2 = str3;
                        z = z11;
                        pVar2 = pVar4;
                        onFocusChangeListener = onFocusChangeListener2;
                        bVar2 = bVar5;
                        i2 = i3;
                        bVar3 = bVar4;
                        bool = bool3;
                        str = str4;
                        z5 = z9;
                        j3 = j11;
                    } else {
                        z11 = z10;
                    }
                    f2 = f3;
                    z4 = false;
                    z3 = z8;
                    pVar3 = pVar5;
                    str2 = str3;
                    z = z11;
                    pVar2 = pVar4;
                    onFocusChangeListener = onFocusChangeListener2;
                    bVar2 = bVar5;
                    i2 = i3;
                    bVar3 = bVar4;
                    bool = bool3;
                    str = str4;
                    z5 = z9;
                    j3 = j11;
                } else {
                    j8 = j2;
                }
                if ((j8 & j7) == 0) {
                    z2 = false;
                } else {
                    if (gVar != null) {
                        observableBoolean3 = gVar.f53310j;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(4, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z2 = observableBoolean3.b;
                    } else {
                        z2 = false;
                    }
                }
                j9 = j8 & j6;
                Boolean bool4 = bool2;
                if (j9 != 0) {
                    if (gVar != null) {
                        observableField = gVar.f53309i;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        zIsEmpty = str4.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if (j9 != 0) {
                        if (zIsEmpty) {
                            j12 = 20480;
                        } else {
                            j12 = 10240;
                        }
                        j8 |= j12;
                    }
                    swiggyEditTextView = this.w;
                    if (zIsEmpty) {
                        string = swiggyEditTextView.getResources().getString(in.swiggy.android.imshoppinglist.f.action_search);
                    } else {
                        string = swiggyEditTextView.getResources().getString(in.swiggy.android.imshoppinglist.f.action_edit);
                    }
                    str3 = string;
                    long j15 = j8;
                    z9 = zIsEmpty;
                    j10 = j15;
                } else {
                    j10 = j8;
                    str3 = null;
                    z9 = false;
                    str4 = null;
                }
                j11 = j10;
                if ((j10 & j5) == 0) {
                    z10 = false;
                } else {
                    if (gVar != null) {
                        observableBoolean2 = gVar.f53306f;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z10 = observableBoolean2.b;
                    } else {
                        z10 = false;
                    }
                }
                if ((j11 & 1664) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.v;
                    } else {
                        observableBoolean = null;
                    }
                    z11 = z10;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z13 = observableBoolean.b;
                        float f5 = f3;
                        z4 = z13;
                        f2 = f5;
                    }
                    z3 = z8;
                    pVar3 = pVar5;
                    str2 = str3;
                    z = z11;
                    pVar2 = pVar4;
                    onFocusChangeListener = onFocusChangeListener2;
                    bVar2 = bVar5;
                    i2 = i3;
                    bVar3 = bVar4;
                    bool = bool4;
                    str = str4;
                    z5 = z9;
                    j3 = j11;
                } else {
                    z11 = z10;
                }
                f2 = f3;
                z4 = false;
                z3 = z8;
                pVar3 = pVar5;
                str2 = str3;
                z = z11;
                pVar2 = pVar4;
                onFocusChangeListener = onFocusChangeListener2;
                bVar2 = bVar5;
                i2 = i3;
                bVar3 = bVar4;
                bool = bool4;
                str = str4;
                z5 = z9;
                j3 = j11;
            } else {
                z8 = false;
            }
            if ((j2 & 1538) != 0) {
                if (gVar != null) {
                    observableFloat = gVar.f53313m;
                } else {
                    observableFloat = null;
                }
                R(1, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
            }
            if ((j2 & 1540) != 0) {
                if (gVar != null) {
                    observableBoolean4 = gVar.f53307g;
                } else {
                    observableBoolean4 = null;
                }
                R(2, observableBoolean4);
                if (observableBoolean4 != null) {
                    z7 = observableBoolean4.b;
                } else {
                    z7 = false;
                }
                z6 = !z7;
            } else {
                z7 = false;
                z6 = false;
            }
            if ((j2 & 1544) != 0) {
                if (gVar != null) {
                    observableField2 = gVar.w;
                } else {
                    observableField2 = null;
                }
                j8 = j2;
                R(3, observableField2);
                if (observableField2 != null) {
                }
                if ((j8 & j7) == 0) {
                    z2 = false;
                } else {
                    if (gVar != null) {
                        observableBoolean3 = gVar.f53310j;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(4, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z2 = observableBoolean3.b;
                    } else {
                        z2 = false;
                    }
                }
                j9 = j8 & j6;
                Boolean bool5 = bool2;
                if (j9 != 0) {
                    if (gVar != null) {
                        observableField = gVar.f53309i;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        zIsEmpty = str4.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if (j9 != 0) {
                        if (zIsEmpty) {
                            j12 = 20480;
                        } else {
                            j12 = 10240;
                        }
                        j8 |= j12;
                    }
                    swiggyEditTextView = this.w;
                    if (zIsEmpty) {
                        string = swiggyEditTextView.getResources().getString(in.swiggy.android.imshoppinglist.f.action_search);
                    } else {
                        string = swiggyEditTextView.getResources().getString(in.swiggy.android.imshoppinglist.f.action_edit);
                    }
                    str3 = string;
                    long j16 = j8;
                    z9 = zIsEmpty;
                    j10 = j16;
                } else {
                    j10 = j8;
                    str3 = null;
                    z9 = false;
                    str4 = null;
                }
                j11 = j10;
                if ((j10 & j5) == 0) {
                    z10 = false;
                } else {
                    if (gVar != null) {
                        observableBoolean2 = gVar.f53306f;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z10 = observableBoolean2.b;
                    } else {
                        z10 = false;
                    }
                }
                if ((j11 & 1664) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.v;
                    } else {
                        observableBoolean = null;
                    }
                    z11 = z10;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z14 = observableBoolean.b;
                        float f6 = f3;
                        z4 = z14;
                        f2 = f6;
                    }
                    z3 = z8;
                    pVar3 = pVar5;
                    str2 = str3;
                    z = z11;
                    pVar2 = pVar4;
                    onFocusChangeListener = onFocusChangeListener2;
                    bVar2 = bVar5;
                    i2 = i3;
                    bVar3 = bVar4;
                    bool = bool5;
                    str = str4;
                    z5 = z9;
                    j3 = j11;
                } else {
                    z11 = z10;
                }
                f2 = f3;
                z4 = false;
                z3 = z8;
                pVar3 = pVar5;
                str2 = str3;
                z = z11;
                pVar2 = pVar4;
                onFocusChangeListener = onFocusChangeListener2;
                bVar2 = bVar5;
                i2 = i3;
                bVar3 = bVar4;
                bool = bool5;
                str = str4;
                z5 = z9;
                j3 = j11;
            } else {
                j8 = j2;
            }
            if ((j8 & j7) == 0) {
                z2 = false;
            } else {
                if (gVar != null) {
                    observableBoolean3 = gVar.f53310j;
                } else {
                    observableBoolean3 = null;
                }
                R(4, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                } else {
                    z2 = false;
                }
            }
            j9 = j8 & j6;
            Boolean bool6 = bool2;
            if (j9 != 0) {
                if (gVar != null) {
                    observableField = gVar.f53309i;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    zIsEmpty = str4.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if (j9 != 0) {
                    if (zIsEmpty) {
                        j12 = 20480;
                    } else {
                        j12 = 10240;
                    }
                    j8 |= j12;
                }
                swiggyEditTextView = this.w;
                if (zIsEmpty) {
                    string = swiggyEditTextView.getResources().getString(in.swiggy.android.imshoppinglist.f.action_search);
                } else {
                    string = swiggyEditTextView.getResources().getString(in.swiggy.android.imshoppinglist.f.action_edit);
                }
                str3 = string;
                long j17 = j8;
                z9 = zIsEmpty;
                j10 = j17;
            } else {
                j10 = j8;
                str3 = null;
                z9 = false;
                str4 = null;
            }
            j11 = j10;
            if ((j10 & j5) == 0) {
                z10 = false;
            } else {
                if (gVar != null) {
                    observableBoolean2 = gVar.f53306f;
                } else {
                    observableBoolean2 = null;
                }
                R(6, observableBoolean2);
                if (observableBoolean2 != null) {
                    z10 = observableBoolean2.b;
                } else {
                    z10 = false;
                }
            }
            if ((j11 & 1664) != 0) {
                if (gVar != null) {
                    observableBoolean = gVar.v;
                } else {
                    observableBoolean = null;
                }
                z11 = z10;
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    boolean z15 = observableBoolean.b;
                    float f7 = f3;
                    z4 = z15;
                    f2 = f7;
                }
                z3 = z8;
                pVar3 = pVar5;
                str2 = str3;
                z = z11;
                pVar2 = pVar4;
                onFocusChangeListener = onFocusChangeListener2;
                bVar2 = bVar5;
                i2 = i3;
                bVar3 = bVar4;
                bool = bool6;
                str = str4;
                z5 = z9;
                j3 = j11;
            } else {
                z11 = z10;
            }
            f2 = f3;
            z4 = false;
            z3 = z8;
            pVar3 = pVar5;
            str2 = str3;
            z = z11;
            pVar2 = pVar4;
            onFocusChangeListener = onFocusChangeListener2;
            bVar2 = bVar5;
            i2 = i3;
            bVar3 = bVar4;
            bool = bool6;
            str = str4;
            z5 = z9;
            j3 = j11;
        } else {
            j3 = j2;
            j4 = 1664;
            j5 = 1600;
            j6 = 1568;
            j7 = 1552;
            f2 = 0.0f;
            bVar = null;
            pVar = null;
            z = false;
            bool = null;
            bVar2 = null;
            z2 = false;
            z3 = false;
            i2 = 0;
            pVar2 = null;
            str = null;
            onFocusChangeListener = null;
            pVar3 = null;
            bVar3 = null;
            z4 = false;
            z5 = false;
            str2 = null;
            z6 = false;
            z7 = false;
        }
        String string2 = ((j3 & 8192) == 0 || gVar == null) ? null : (String) gVar.f53308h.b;
        long j18 = j3 & j6;
        if (j18 == 0) {
            string2 = null;
        } else if (z5) {
            string2 = this.w.getResources().getString(in.swiggy.android.imshoppinglist.f.search_bar_content_desc_new);
        }
        if (j18 != 0) {
            if (z.p >= 4) {
                this.w.setContentDescription(string2);
            }
            com.bumptech.glide.d.y0(this.w, str);
            com.facebook.appevents.c.W(this.w, str2, null, null, null, null);
        }
        if ((j3 & 1536) != 0) {
            com.facebook.appevents.c.o0(this.w, bVar3);
            SwiggyEditTextView swiggyEditTextView2 = this.w;
            swiggyEditTextView2.getClass();
            onFocusChangeListener.getClass();
            swiggyEditTextView2.setOnFocusChangeListener(onFocusChangeListener);
            androidx.compose.foundation.text.contextmenu.internal.z.V(this.w, bVar2);
            in.swiggy.android.widget.grid.rxcards.view.di.b.e0(this.w, pVar3, pVar2);
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.x, 0, 0);
            com.facebook.appevents.c.o0(this.z, pVar);
            com.facebook.appevents.c.o0(this.B, bVar);
        }
        if ((j3 & FileUtils.ONE_KB) != 0) {
            this.w.setHint("Search for items to add to list");
            in.swiggy.android.widget.grid.rxcards.view.di.b.b0(this.w);
            com.bumptech.glide.d.z0(this.w, null, this.G);
            DlsIcon dlsIcon = this.z;
            com.facebook.appevents.c.W(dlsIcon, dlsIcon.getResources().getString(in.swiggy.android.imshoppinglist.f.action_go_to_voice_search_content_description), this.z.getResources().getString(in.swiggy.android.imshoppinglist.f.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView = this.B;
            com.facebook.appevents.c.W(appCompatImageView, appCompatImageView.getResources().getString(in.swiggy.android.imshoppinglist.f.action_clear_edit_box), this.B.getResources().getString(in.swiggy.android.imshoppinglist.f.accessibility_role_button), null, null, null);
        }
        if ((j3 & j7) != 0) {
            in.swiggy.android.discovery.b.I(this.w, z2);
        }
        if ((j3 & j5) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.P(this.w, z);
        }
        if ((j3 & 1793) != 0) {
            in.swiggy.android.instamart_widgets_kit.bindingadapters.n.c(this.w, z3, i2);
        }
        if ((j3 & 1538) != 0) {
            this.x.setCardElevation(f2);
        }
        if ((j3 & 1544) != 0) {
            Boolean bool7 = bool;
            com.facebook.appevents.ml.g.p(this.y, bool7);
            com.facebook.appevents.ml.g.p(this.B, bool7);
        }
        if ((j3 & 1540) != 0) {
            boolean z16 = z7;
            com.facebook.appevents.c.z0(this.y, z16);
            com.facebook.appevents.c.z0(this.z, z16);
            com.facebook.appevents.c.z0(this.A, z6);
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.z0(this.B, z4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = FileUtils.ONE_KB;
        }
        C();
    }
}
