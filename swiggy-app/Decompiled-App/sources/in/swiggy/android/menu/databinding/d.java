package in.swiggy.android.menu.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableLong;
import in.swiggy.android.commonsui.view.storyView.BrandPagesView;
import in.swiggy.android.commonsui.view.storyView.model.BrandPagesState;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends androidx.databinding.z {
    public static final /* synthetic */ int C = 0;
    public in.swiggy.android.menu.header.g A;
    public long B;
    public final ImageView w;
    public final BrandPagesView x;
    public final View y;
    public final View z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(16, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        ImageView imageView = (ImageView) objArrX[3];
        BrandPagesView brandPagesView = (BrandPagesView) objArrX[1];
        View view2 = (View) objArrX[4];
        View view3 = (View) objArrX[2];
        this.w = imageView;
        this.x = brandPagesView;
        this.y = view2;
        this.z = view3;
        this.B = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        this.z.setTag(null);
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
                    this.B |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 32768;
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
        Z((in.swiggy.android.menu.header.g) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.g gVar) {
        this.A = gVar;
        synchronized (this) {
            this.B |= 65536;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0170  */
    /* JADX WARN: Code duplicated, block: B:104:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x017b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0180  */
    /* JADX WARN: Code duplicated, block: B:110:0x0189  */
    /* JADX WARN: Code duplicated, block: B:111:0x018c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0197  */
    /* JADX WARN: Code duplicated, block: B:118:0x019c  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:145:0x020a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x0101  */
    /* JADX WARN: Code duplicated, block: B:74:0x010a  */
    /* JADX WARN: Code duplicated, block: B:77:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x011c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0125  */
    /* JADX WARN: Code duplicated, block: B:82:0x013a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0141  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144  */
    /* JADX WARN: Code duplicated, block: B:86:0x0147  */
    /* JADX WARN: Code duplicated, block: B:88:0x014a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:90:0x0153  */
    /* JADX WARN: Code duplicated, block: B:93:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0160  */
    /* JADX WARN: Code duplicated, block: B:96:0x0165  */
    /* JADX WARN: Code duplicated, block: B:99:0x016d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        float f2;
        int i2;
        boolean z;
        Function0 function0;
        ArrayList arrayList;
        int i3;
        boolean z2;
        in.swiggy.android.menu.header.f fVar;
        BrandPagesState brandPagesState;
        boolean z3;
        boolean z4;
        Float f3;
        ArrayList arrayList2;
        boolean z5;
        Float f4;
        float fD;
        boolean z6;
        long j9;
        long j10;
        ArrayList arrayList3;
        Float f5;
        boolean z7;
        boolean z8;
        int i4;
        ObservableInt observableInt;
        ObservableField observableField;
        Float f6;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean2;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableBoolean observableBoolean3;
        ObservableField observableField4;
        ObservableLong observableLong;
        ObservableLong observableLong2;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableBoolean observableBoolean4;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.menu.header.g gVar = this.A;
        long j11 = 262143 & j2;
        float fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j11 != 0) {
            if ((j2 & 196609) != 0) {
                ObservableField observableField7 = gVar != null ? gVar.r : null;
                R(0, observableField7);
                fD = androidx.databinding.z.D(observableField7 != null ? (Float) observableField7.e() : null);
            } else {
                fD = 0.0f;
            }
            function0 = ((j2 & 196608) == 0 || gVar == null) ? null : gVar.f55864d;
            if ((j2 & 196610) != 0) {
                j4 = 197120;
                ObservableBoolean observableBoolean5 = gVar != null ? gVar.f55866f : null;
                R(1, observableBoolean5);
                if (observableBoolean5 != null) {
                    z3 = observableBoolean5.b;
                }
                if ((j2 & 196616) != 0) {
                    if (gVar != null) {
                        fVar = gVar.A;
                        j5 = 196864;
                        observableBoolean4 = gVar.f55871k;
                    } else {
                        j5 = 196864;
                        fVar = null;
                        observableBoolean4 = null;
                    }
                    R(3, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z6 = observableBoolean4.b;
                    } else {
                        z6 = false;
                    }
                } else {
                    j5 = 196864;
                    z6 = false;
                    fVar = null;
                }
                if ((j2 & 196612) == 0) {
                    brandPagesState = null;
                } else {
                    if (gVar != null) {
                        observableField6 = gVar.f55870j;
                    } else {
                        observableField6 = null;
                    }
                    R(2, observableField6);
                    if (observableField6 != null) {
                        brandPagesState = (BrandPagesState) observableField6.e();
                    } else {
                        brandPagesState = null;
                    }
                }
                if ((j2 & 205968) != 0) {
                    j6 = 196672;
                    if (gVar != null) {
                        observableField5 = gVar.f55869i;
                        observableLong2 = gVar.p;
                        observableLong = gVar.q;
                        observableField4 = gVar.f55868h;
                    } else {
                        observableField4 = null;
                        observableLong = null;
                        observableLong2 = null;
                        observableField5 = null;
                    }
                    R(4, observableField5);
                    R(7, observableLong2);
                    R(10, observableLong);
                    R(13, observableField4);
                    if (observableField5 != null) {
                        arrayList3 = (ArrayList) observableField5.e();
                    } else {
                        arrayList3 = null;
                    }
                    if (observableLong2 != null) {
                        j10 = observableLong2.b;
                    } else {
                        j10 = 0;
                    }
                    j3 = j2;
                    if (observableLong != null) {
                        j9 = observableLong.b;
                    } else {
                        j9 = 0;
                    }
                    ArrayList arrayList4 = observableField4 != null ? (ArrayList) observableField4.e() : null;
                    if ((j3 & 233504) != 0) {
                        if (gVar != null) {
                            observableField3 = gVar.f55873m;
                            observableBoolean3 = gVar.o;
                            observableField2 = gVar.n;
                        } else {
                            observableField2 = null;
                            observableField3 = null;
                            observableBoolean3 = null;
                        }
                        R(5, observableField3);
                        R(12, observableBoolean3);
                        R(15, observableField2);
                        if (observableField3 != null) {
                            f3 = (Float) observableField3.e();
                        } else {
                            f3 = null;
                        }
                        if (observableBoolean3 != null) {
                            z7 = observableBoolean3.b;
                        } else {
                            z7 = false;
                        }
                        if (observableField2 != null) {
                            f5 = (Float) observableField2.e();
                        } else {
                            f5 = null;
                        }
                    } else {
                        j9 = j9;
                        f5 = null;
                        f3 = null;
                        z7 = false;
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableBoolean2 = gVar.t;
                        } else {
                            observableBoolean2 = null;
                        }
                        f4 = f5;
                        R(6, observableBoolean2);
                        z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableInt2 = gVar.s;
                            } else {
                                observableInt2 = null;
                            }
                            z2 = z8;
                            R(8, observableInt2);
                            i4 = observableInt2 != null ? observableInt2.b : 0;
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.z;
                                } else {
                                    observableBoolean = null;
                                }
                                i3 = i4;
                                R(9, observableBoolean);
                                z = observableBoolean != null ? observableBoolean.b : false;
                                if ((j3 & 198656) == 0) {
                                    if (gVar != null) {
                                        observableField = gVar.f55872l;
                                    } else {
                                        observableField = null;
                                    }
                                    R(11, observableField);
                                    if (observableField != null) {
                                        f6 = (Float) observableField.e();
                                    } else {
                                        f6 = null;
                                    }
                                    fD2 = androidx.databinding.z.D(f6);
                                }
                                if ((j3 & 212992) == 0) {
                                    z4 = z6;
                                    i2 = 0;
                                } else {
                                    if (gVar != null) {
                                        observableInt = (ObservableInt) gVar.x.getF87262a();
                                    } else {
                                        observableInt = null;
                                    }
                                    R(14, observableInt);
                                    if (observableInt != null) {
                                        i2 = observableInt.b;
                                        z4 = z6;
                                    } else {
                                        z4 = z6;
                                        i2 = 0;
                                    }
                                }
                                arrayList = arrayList3;
                                f2 = fD;
                                long j12 = j9;
                                arrayList2 = arrayList4;
                                z5 = z7;
                                j7 = j10;
                                j8 = j12;
                            } else {
                                i3 = i4;
                            }
                            if ((j3 & 198656) == 0) {
                                if (gVar != null) {
                                    observableField = gVar.f55872l;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    f6 = (Float) observableField.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = androidx.databinding.z.D(f6);
                            }
                            if ((j3 & 212992) == 0) {
                                z4 = z6;
                                i2 = 0;
                            } else {
                                if (gVar != null) {
                                    observableInt = (ObservableInt) gVar.x.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                R(14, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                    z4 = z6;
                                } else {
                                    z4 = z6;
                                    i2 = 0;
                                }
                            }
                            arrayList = arrayList3;
                            f2 = fD;
                            long j13 = j9;
                            arrayList2 = arrayList4;
                            z5 = z7;
                            j7 = j10;
                            j8 = j13;
                        } else {
                            z2 = z8;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.z;
                            } else {
                                observableBoolean = null;
                            }
                            i3 = i4;
                            R(9, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & 198656) == 0) {
                                if (gVar != null) {
                                    observableField = gVar.f55872l;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    f6 = (Float) observableField.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = androidx.databinding.z.D(f6);
                            }
                            if ((j3 & 212992) == 0) {
                                z4 = z6;
                                i2 = 0;
                            } else {
                                if (gVar != null) {
                                    observableInt = (ObservableInt) gVar.x.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                R(14, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                    z4 = z6;
                                } else {
                                    z4 = z6;
                                    i2 = 0;
                                }
                            }
                            arrayList = arrayList3;
                            f2 = fD;
                            long j14 = j9;
                            arrayList2 = arrayList4;
                            z5 = z7;
                            j7 = j10;
                            j8 = j14;
                        } else {
                            i3 = i4;
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j15 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j15;
                    } else {
                        f4 = f5;
                    }
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableInt2 = gVar.s;
                        } else {
                            observableInt2 = null;
                        }
                        z2 = z8;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.z;
                            } else {
                                observableBoolean = null;
                            }
                            i3 = i4;
                            R(9, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & 198656) == 0) {
                                if (gVar != null) {
                                    observableField = gVar.f55872l;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    f6 = (Float) observableField.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = androidx.databinding.z.D(f6);
                            }
                            if ((j3 & 212992) == 0) {
                                z4 = z6;
                                i2 = 0;
                            } else {
                                if (gVar != null) {
                                    observableInt = (ObservableInt) gVar.x.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                R(14, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                    z4 = z6;
                                } else {
                                    z4 = z6;
                                    i2 = 0;
                                }
                            }
                            arrayList = arrayList3;
                            f2 = fD;
                            long j16 = j9;
                            arrayList2 = arrayList4;
                            z5 = z7;
                            j7 = j10;
                            j8 = j16;
                        } else {
                            i3 = i4;
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j17 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j17;
                    } else {
                        z2 = z8;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.z;
                        } else {
                            observableBoolean = null;
                        }
                        i3 = i4;
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j18 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j18;
                    } else {
                        i3 = i4;
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j19 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j19;
                } else {
                    j3 = j2;
                    j6 = 196672;
                    j9 = 0;
                    j10 = 0;
                    arrayList3 = null;
                }
                if ((j3 & 233504) != 0) {
                    if (gVar != null) {
                        observableField3 = gVar.f55873m;
                        observableBoolean3 = gVar.o;
                        observableField2 = gVar.n;
                    } else {
                        observableField2 = null;
                        observableField3 = null;
                        observableBoolean3 = null;
                    }
                    R(5, observableField3);
                    R(12, observableBoolean3);
                    R(15, observableField2);
                    if (observableField3 != null) {
                        f3 = (Float) observableField3.e();
                    } else {
                        f3 = null;
                    }
                    if (observableBoolean3 != null) {
                        z7 = observableBoolean3.b;
                    } else {
                        z7 = false;
                    }
                    if (observableField2 != null) {
                        f5 = (Float) observableField2.e();
                    } else {
                        f5 = null;
                    }
                } else {
                    j9 = j9;
                    f5 = null;
                    f3 = null;
                    z7 = false;
                }
                if ((j3 & j6) != 0) {
                    if (gVar != null) {
                        observableBoolean2 = gVar.t;
                    } else {
                        observableBoolean2 = null;
                    }
                    f4 = f5;
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableInt2 = gVar.s;
                        } else {
                            observableInt2 = null;
                        }
                        z2 = z8;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.z;
                            } else {
                                observableBoolean = null;
                            }
                            i3 = i4;
                            R(9, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & 198656) == 0) {
                                if (gVar != null) {
                                    observableField = gVar.f55872l;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    f6 = (Float) observableField.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = androidx.databinding.z.D(f6);
                            }
                            if ((j3 & 212992) == 0) {
                                z4 = z6;
                                i2 = 0;
                            } else {
                                if (gVar != null) {
                                    observableInt = (ObservableInt) gVar.x.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                R(14, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                    z4 = z6;
                                } else {
                                    z4 = z6;
                                    i2 = 0;
                                }
                            }
                            arrayList = arrayList3;
                            f2 = fD;
                            long j110 = j9;
                            arrayList2 = arrayList4;
                            z5 = z7;
                            j7 = j10;
                            j8 = j110;
                        } else {
                            i3 = i4;
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j111 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j111;
                    } else {
                        z2 = z8;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.z;
                        } else {
                            observableBoolean = null;
                        }
                        i3 = i4;
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j112 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j112;
                    } else {
                        i3 = i4;
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j113 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j113;
                } else {
                    f4 = f5;
                }
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        observableInt2 = gVar.s;
                    } else {
                        observableInt2 = null;
                    }
                    z2 = z8;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.z;
                        } else {
                            observableBoolean = null;
                        }
                        i3 = i4;
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j114 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j114;
                    } else {
                        i3 = i4;
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j115 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j115;
                } else {
                    z2 = z8;
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.z;
                    } else {
                        observableBoolean = null;
                    }
                    i3 = i4;
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j116 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j116;
                } else {
                    i3 = i4;
                }
                if ((j3 & 198656) == 0) {
                    if (gVar != null) {
                        observableField = gVar.f55872l;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        f6 = (Float) observableField.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = androidx.databinding.z.D(f6);
                }
                if ((j3 & 212992) == 0) {
                    z4 = z6;
                    i2 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = (ObservableInt) gVar.x.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    R(14, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        z4 = z6;
                    } else {
                        z4 = z6;
                        i2 = 0;
                    }
                }
                arrayList = arrayList3;
                f2 = fD;
                long j117 = j9;
                arrayList2 = arrayList4;
                z5 = z7;
                j7 = j10;
                j8 = j117;
            } else {
                j4 = 197120;
            }
            z3 = false;
            if ((j2 & 196616) != 0) {
                if (gVar != null) {
                    fVar = gVar.A;
                    j5 = 196864;
                    observableBoolean4 = gVar.f55871k;
                } else {
                    j5 = 196864;
                    fVar = null;
                    observableBoolean4 = null;
                }
                R(3, observableBoolean4);
                if (observableBoolean4 != null) {
                    z6 = observableBoolean4.b;
                } else {
                    z6 = false;
                }
            } else {
                j5 = 196864;
                z6 = false;
                fVar = null;
            }
            if ((j2 & 196612) == 0) {
                brandPagesState = null;
            } else {
                if (gVar != null) {
                    observableField6 = gVar.f55870j;
                } else {
                    observableField6 = null;
                }
                R(2, observableField6);
                if (observableField6 != null) {
                    brandPagesState = (BrandPagesState) observableField6.e();
                } else {
                    brandPagesState = null;
                }
            }
            if ((j2 & 205968) != 0) {
                j6 = 196672;
                if (gVar != null) {
                    observableField5 = gVar.f55869i;
                    observableLong2 = gVar.p;
                    observableLong = gVar.q;
                    observableField4 = gVar.f55868h;
                } else {
                    observableField4 = null;
                    observableLong = null;
                    observableLong2 = null;
                    observableField5 = null;
                }
                R(4, observableField5);
                R(7, observableLong2);
                R(10, observableLong);
                R(13, observableField4);
                if (observableField5 != null) {
                    arrayList3 = (ArrayList) observableField5.e();
                } else {
                    arrayList3 = null;
                }
                if (observableLong2 != null) {
                    j10 = observableLong2.b;
                } else {
                    j10 = 0;
                }
                j3 = j2;
                if (observableLong != null) {
                    j9 = observableLong.b;
                } else {
                    j9 = 0;
                }
                if (observableField4 != null) {
                }
                if ((j3 & 233504) != 0) {
                    if (gVar != null) {
                        observableField3 = gVar.f55873m;
                        observableBoolean3 = gVar.o;
                        observableField2 = gVar.n;
                    } else {
                        observableField2 = null;
                        observableField3 = null;
                        observableBoolean3 = null;
                    }
                    R(5, observableField3);
                    R(12, observableBoolean3);
                    R(15, observableField2);
                    if (observableField3 != null) {
                        f3 = (Float) observableField3.e();
                    } else {
                        f3 = null;
                    }
                    if (observableBoolean3 != null) {
                        z7 = observableBoolean3.b;
                    } else {
                        z7 = false;
                    }
                    if (observableField2 != null) {
                        f5 = (Float) observableField2.e();
                    } else {
                        f5 = null;
                    }
                } else {
                    j9 = j9;
                    f5 = null;
                    f3 = null;
                    z7 = false;
                }
                if ((j3 & j6) != 0) {
                    if (gVar != null) {
                        observableBoolean2 = gVar.t;
                    } else {
                        observableBoolean2 = null;
                    }
                    f4 = f5;
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableInt2 = gVar.s;
                        } else {
                            observableInt2 = null;
                        }
                        z2 = z8;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.z;
                            } else {
                                observableBoolean = null;
                            }
                            i3 = i4;
                            R(9, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & 198656) == 0) {
                                if (gVar != null) {
                                    observableField = gVar.f55872l;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    f6 = (Float) observableField.e();
                                } else {
                                    f6 = null;
                                }
                                fD2 = androidx.databinding.z.D(f6);
                            }
                            if ((j3 & 212992) == 0) {
                                z4 = z6;
                                i2 = 0;
                            } else {
                                if (gVar != null) {
                                    observableInt = (ObservableInt) gVar.x.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                R(14, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                    z4 = z6;
                                } else {
                                    z4 = z6;
                                    i2 = 0;
                                }
                            }
                            arrayList = arrayList3;
                            f2 = fD;
                            long j118 = j9;
                            arrayList2 = arrayList4;
                            z5 = z7;
                            j7 = j10;
                            j8 = j118;
                        } else {
                            i3 = i4;
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j119 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j119;
                    } else {
                        z2 = z8;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.z;
                        } else {
                            observableBoolean = null;
                        }
                        i3 = i4;
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j1110 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j1110;
                    } else {
                        i3 = i4;
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j1111 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j1111;
                } else {
                    f4 = f5;
                }
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        observableInt2 = gVar.s;
                    } else {
                        observableInt2 = null;
                    }
                    z2 = z8;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.z;
                        } else {
                            observableBoolean = null;
                        }
                        i3 = i4;
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j1112 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j1112;
                    } else {
                        i3 = i4;
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j1113 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j1113;
                } else {
                    z2 = z8;
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.z;
                    } else {
                        observableBoolean = null;
                    }
                    i3 = i4;
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j1114 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j1114;
                } else {
                    i3 = i4;
                }
                if ((j3 & 198656) == 0) {
                    if (gVar != null) {
                        observableField = gVar.f55872l;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        f6 = (Float) observableField.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = androidx.databinding.z.D(f6);
                }
                if ((j3 & 212992) == 0) {
                    z4 = z6;
                    i2 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = (ObservableInt) gVar.x.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    R(14, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        z4 = z6;
                    } else {
                        z4 = z6;
                        i2 = 0;
                    }
                }
                arrayList = arrayList3;
                f2 = fD;
                long j1115 = j9;
                arrayList2 = arrayList4;
                z5 = z7;
                j7 = j10;
                j8 = j1115;
            } else {
                j3 = j2;
                j6 = 196672;
                j9 = 0;
                j10 = 0;
                arrayList3 = null;
            }
            if ((j3 & 233504) != 0) {
                if (gVar != null) {
                    observableField3 = gVar.f55873m;
                    observableBoolean3 = gVar.o;
                    observableField2 = gVar.n;
                } else {
                    observableField2 = null;
                    observableField3 = null;
                    observableBoolean3 = null;
                }
                R(5, observableField3);
                R(12, observableBoolean3);
                R(15, observableField2);
                if (observableField3 != null) {
                    f3 = (Float) observableField3.e();
                } else {
                    f3 = null;
                }
                if (observableBoolean3 != null) {
                    z7 = observableBoolean3.b;
                } else {
                    z7 = false;
                }
                if (observableField2 != null) {
                    f5 = (Float) observableField2.e();
                } else {
                    f5 = null;
                }
            } else {
                j9 = j9;
                f5 = null;
                f3 = null;
                z7 = false;
            }
            if ((j3 & j6) != 0) {
                if (gVar != null) {
                    observableBoolean2 = gVar.t;
                } else {
                    observableBoolean2 = null;
                }
                f4 = f5;
                R(6, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        observableInt2 = gVar.s;
                    } else {
                        observableInt2 = null;
                    }
                    z2 = z8;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.z;
                        } else {
                            observableBoolean = null;
                        }
                        i3 = i4;
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & 198656) == 0) {
                            if (gVar != null) {
                                observableField = gVar.f55872l;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                f6 = (Float) observableField.e();
                            } else {
                                f6 = null;
                            }
                            fD2 = androidx.databinding.z.D(f6);
                        }
                        if ((j3 & 212992) == 0) {
                            z4 = z6;
                            i2 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = (ObservableInt) gVar.x.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            R(14, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                z4 = z6;
                            } else {
                                z4 = z6;
                                i2 = 0;
                            }
                        }
                        arrayList = arrayList3;
                        f2 = fD;
                        long j1116 = j9;
                        arrayList2 = arrayList4;
                        z5 = z7;
                        j7 = j10;
                        j8 = j1116;
                    } else {
                        i3 = i4;
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j1117 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j1117;
                } else {
                    z2 = z8;
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.z;
                    } else {
                        observableBoolean = null;
                    }
                    i3 = i4;
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j1118 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j1118;
                } else {
                    i3 = i4;
                }
                if ((j3 & 198656) == 0) {
                    if (gVar != null) {
                        observableField = gVar.f55872l;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        f6 = (Float) observableField.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = androidx.databinding.z.D(f6);
                }
                if ((j3 & 212992) == 0) {
                    z4 = z6;
                    i2 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = (ObservableInt) gVar.x.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    R(14, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        z4 = z6;
                    } else {
                        z4 = z6;
                        i2 = 0;
                    }
                }
                arrayList = arrayList3;
                f2 = fD;
                long j1119 = j9;
                arrayList2 = arrayList4;
                z5 = z7;
                j7 = j10;
                j8 = j1119;
            } else {
                f4 = f5;
            }
            if ((j3 & j5) != 0) {
                if (gVar != null) {
                    observableInt2 = gVar.s;
                } else {
                    observableInt2 = null;
                }
                z2 = z8;
                R(8, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.z;
                    } else {
                        observableBoolean = null;
                    }
                    i3 = i4;
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & 198656) == 0) {
                        if (gVar != null) {
                            observableField = gVar.f55872l;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            f6 = (Float) observableField.e();
                        } else {
                            f6 = null;
                        }
                        fD2 = androidx.databinding.z.D(f6);
                    }
                    if ((j3 & 212992) == 0) {
                        z4 = z6;
                        i2 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = (ObservableInt) gVar.x.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        R(14, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z4 = z6;
                        } else {
                            z4 = z6;
                            i2 = 0;
                        }
                    }
                    arrayList = arrayList3;
                    f2 = fD;
                    long j11110 = j9;
                    arrayList2 = arrayList4;
                    z5 = z7;
                    j7 = j10;
                    j8 = j11110;
                } else {
                    i3 = i4;
                }
                if ((j3 & 198656) == 0) {
                    if (gVar != null) {
                        observableField = gVar.f55872l;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        f6 = (Float) observableField.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = androidx.databinding.z.D(f6);
                }
                if ((j3 & 212992) == 0) {
                    z4 = z6;
                    i2 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = (ObservableInt) gVar.x.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    R(14, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        z4 = z6;
                    } else {
                        z4 = z6;
                        i2 = 0;
                    }
                }
                arrayList = arrayList3;
                f2 = fD;
                long j11111 = j9;
                arrayList2 = arrayList4;
                z5 = z7;
                j7 = j10;
                j8 = j11111;
            } else {
                z2 = z8;
            }
            if ((j3 & j4) != 0) {
                if (gVar != null) {
                    observableBoolean = gVar.z;
                } else {
                    observableBoolean = null;
                }
                i3 = i4;
                R(9, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j3 & 198656) == 0) {
                    if (gVar != null) {
                        observableField = gVar.f55872l;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        f6 = (Float) observableField.e();
                    } else {
                        f6 = null;
                    }
                    fD2 = androidx.databinding.z.D(f6);
                }
                if ((j3 & 212992) == 0) {
                    z4 = z6;
                    i2 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = (ObservableInt) gVar.x.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    R(14, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        z4 = z6;
                    } else {
                        z4 = z6;
                        i2 = 0;
                    }
                }
                arrayList = arrayList3;
                f2 = fD;
                long j11112 = j9;
                arrayList2 = arrayList4;
                z5 = z7;
                j7 = j10;
                j8 = j11112;
            } else {
                i3 = i4;
            }
            if ((j3 & 198656) == 0) {
                if (gVar != null) {
                    observableField = gVar.f55872l;
                } else {
                    observableField = null;
                }
                R(11, observableField);
                if (observableField != null) {
                    f6 = (Float) observableField.e();
                } else {
                    f6 = null;
                }
                fD2 = androidx.databinding.z.D(f6);
            }
            if ((j3 & 212992) == 0) {
                z4 = z6;
                i2 = 0;
            } else {
                if (gVar != null) {
                    observableInt = (ObservableInt) gVar.x.getF87262a();
                } else {
                    observableInt = null;
                }
                R(14, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    z4 = z6;
                } else {
                    z4 = z6;
                    i2 = 0;
                }
            }
            arrayList = arrayList3;
            f2 = fD;
            long j11113 = j9;
            arrayList2 = arrayList4;
            z5 = z7;
            j7 = j10;
            j8 = j11113;
        } else {
            j3 = j2;
            j4 = 197120;
            j5 = 196864;
            j6 = 196672;
            j7 = 0;
            j8 = 0;
            f2 = 0.0f;
            fD2 = 0.0f;
            i2 = 0;
            z = false;
            function0 = null;
            arrayList = null;
            i3 = 0;
            z2 = false;
            fVar = null;
            brandPagesState = null;
            z3 = false;
            z4 = false;
            f3 = null;
            arrayList2 = null;
            z5 = false;
            f4 = null;
        }
        if ((j3 & 196608) != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
        }
        if ((j3 & 196609) != 0) {
            this.w.setAlpha(f2);
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j3 & 196610) != 0) {
            com.facebook.appevents.c.z0(this.x, z3);
        }
        if ((j3 & 196612) != 0) {
            BrandPagesView brandPagesView = this.x;
            brandPagesView.getClass();
            int i5 = brandPagesState == null ? -1 : in.swiggy.android.commonsui.bindingadapters.l.f32193a[brandPagesState.ordinal()];
            if (i5 == 1) {
                brandPagesView.f32953m = false;
                brandPagesView.r();
            } else if (i5 == 2) {
                brandPagesView.f32953m = true;
                brandPagesView.u();
            } else if (i5 == 3) {
                brandPagesView.o();
            } else if (i5 == 4) {
                brandPagesView.t();
            }
        }
        if ((j3 & 212992) != 0) {
            BrandPagesView brandPagesView2 = this.x;
            brandPagesView2.getClass();
            brandPagesView2.setStoriesProgressViewBottomMargin(i2);
        }
        if ((j3 & 205968) != 0) {
            BrandPagesView brandPagesView3 = this.x;
            brandPagesView3.getClass();
            if (arrayList2 != null) {
                brandPagesView3.n(arrayList2, j7, j8, arrayList);
            }
        }
        if ((j3 & 233504) != 0) {
            BrandPagesView brandPagesView4 = this.x;
            brandPagesView4.getClass();
            if (f3 != null && f4 != null) {
                if (z5) {
                    brandPagesView4.w(f3.floatValue());
                } else {
                    brandPagesView4.v(f3.floatValue());
                }
            }
        }
        if ((j3 & 196616) != 0) {
            BrandPagesView brandPagesView5 = this.x;
            brandPagesView5.getClass();
            fVar.getClass();
            if (z4) {
                fVar.invoke(brandPagesView5.getAnalyticsData());
            }
        }
        if ((j3 & j5) != 0) {
            kotlin.jvm.internal.m.d0(this.y, i3);
        }
        if ((j3 & j6) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j3 & 198656) != 0) {
            this.z.setAlpha(fD2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 131072L;
        }
        C();
    }
}
