package in.swiggy.android.commonapp.databinding;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import java.util.HashMap;
import kotlin.Unit;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class r3 extends androidx.databinding.z implements in.swiggy.android.commonapp.generated.callback.a {
    public final TextView A;
    public in.swiggy.android.feature.dbbpopup.view.viewmodel.m B;
    public final com.example.widget_inline_filters.databinding.b C;
    public long D;
    public final TextView w;
    public final TextView x;
    public final RecyclerView y;
    public final LinearLayoutCompat z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        TextView textView = (TextView) objArrX[4];
        TextView textView2 = (TextView) objArrX[2];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        TextView textView3 = (TextView) objArrX[1];
        this.w = textView;
        this.x = textView2;
        this.y = recyclerView;
        this.z = linearLayoutCompat;
        this.A = textView3;
        this.D = -1L;
        textView.setTag(null);
        textView2.setTag(null);
        recyclerView.setTag(null);
        linearLayoutCompat.setTag(null);
        textView3.setTag(null);
        K(view);
        this.C = new com.example.widget_inline_filters.databinding.b(this, 21);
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
                    this.D |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4096;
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
        Z((in.swiggy.android.feature.dbbpopup.view.viewmodel.m) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.m mVar) {
        this.B = mVar;
        synchronized (this) {
            this.D |= 8192;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.commonapp.generated.callback.a
    public final Unit a() {
        in.swiggy.android.feature.dbbpopup.datamodel.i iVar;
        CTAInfo cTAInfo;
        String link;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.m mVar = this.B;
        if (mVar == null || (cTAInfo = (iVar = mVar.f48466c).f48334d) == null || (link = cTAInfo.getLink()) == null) {
            return null;
        }
        mVar.f48467d.invoke(link, Integer.valueOf(mVar.b), iVar.f48337g);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0122  */
    /* JADX WARN: Code duplicated, block: B:102:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:109:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0139  */
    /* JADX WARN: Code duplicated, block: B:111:0x013c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0144  */
    /* JADX WARN: Code duplicated, block: B:115:0x0147  */
    /* JADX WARN: Code duplicated, block: B:118:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0150  */
    /* JADX WARN: Code duplicated, block: B:121:0x0155  */
    /* JADX WARN: Code duplicated, block: B:124:0x015e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0165  */
    /* JADX WARN: Code duplicated, block: B:129:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0170  */
    /* JADX WARN: Code duplicated, block: B:131:0x0173  */
    /* JADX WARN: Code duplicated, block: B:134:0x017b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0183  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x010e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0116  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        float f3;
        SpannableStringBuilder spannableStringBuilder;
        String str;
        int i2;
        int i3;
        int i4;
        String str2;
        int i5;
        in.swiggy.android.dls.bottomhalfcards.c cVar;
        int i6;
        String str3;
        androidx.databinding.q qVar;
        int i7;
        SpannableStringBuilder spannableStringBuilder2;
        int i8;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableFloat observableFloat;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        ObservableField observableField2;
        ObservableFloat observableFloat2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.m mVar = this.B;
        long j8 = 32767 & j2;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 24577) == 0) {
                str2 = null;
            } else {
                ObservableField observableField3 = mVar != null ? mVar.f48470g : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 24578) == 0) {
                spannableStringBuilder2 = null;
            } else {
                ObservableField observableField4 = mVar != null ? mVar.f48471h : null;
                R(1, observableField4);
                if (observableField4 != null) {
                    spannableStringBuilder2 = (SpannableStringBuilder) observableField4.e();
                } else {
                    spannableStringBuilder2 = null;
                }
            }
            cVar = ((j2 & 24576) == 0 || mVar == null) ? null : mVar.A;
            if ((j2 & 24580) != 0) {
                j4 = 26624;
                ObservableInt observableInt6 = mVar != null ? mVar.s : null;
                R(2, observableInt6);
                i6 = observableInt6 != null ? observableInt6.b : 0;
                if ((j2 & 24584) != 0) {
                    if (mVar != null) {
                        observableFloat2 = mVar.y;
                    } else {
                        observableFloat2 = null;
                    }
                    j5 = 25600;
                    R(3, observableFloat2);
                    if (observableFloat2 != null) {
                        f2 = observableFloat2.b;
                    }
                    if ((j2 & 24592) == 0) {
                        str3 = null;
                    } else {
                        if (mVar != null) {
                            observableField2 = mVar.f48474k;
                        } else {
                            observableField2 = null;
                        }
                        R(4, observableField2);
                        if (observableField2 != null) {
                            str3 = (String) observableField2.e();
                        } else {
                            str3 = null;
                        }
                    }
                    if ((j2 & 24608) != 0) {
                        if (mVar != null) {
                            qVar = mVar.f48473j;
                        } else {
                            qVar = null;
                        }
                        j6 = 25088;
                        T(5, qVar);
                    } else {
                        j6 = 25088;
                        qVar = null;
                    }
                    if ((j2 & 24640) == 0) {
                        i7 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt5 = mVar.q;
                        } else {
                            observableInt5 = null;
                        }
                        R(6, observableInt5);
                        if (observableInt5 != null) {
                            i7 = observableInt5.b;
                        } else {
                            i7 = 0;
                        }
                    }
                    if ((j2 & 24704) != 0) {
                        if (mVar != null) {
                            observableInt4 = mVar.o;
                        } else {
                            observableInt4 = null;
                        }
                        j7 = 24832;
                        R(7, observableInt4);
                        i8 = observableInt4 != null ? observableInt4.b : 0;
                        if ((j2 & j7) != 0) {
                            if (mVar != null) {
                                observableFloat = mVar.x;
                            } else {
                                observableFloat = null;
                            }
                            R(8, observableFloat);
                            if (observableFloat != null) {
                                f4 = observableFloat.b;
                            }
                        }
                        if ((j2 & j6) == 0) {
                            i3 = 0;
                        } else {
                            if (mVar != null) {
                                observableInt3 = mVar.n;
                            } else {
                                observableInt3 = null;
                            }
                            R(9, observableInt3);
                            if (observableInt3 != null) {
                                i3 = observableInt3.b;
                            } else {
                                i3 = 0;
                            }
                        }
                        if ((j2 & j5) == 0) {
                            i4 = 0;
                        } else {
                            if (mVar != null) {
                                observableInt2 = mVar.f48476m;
                            } else {
                                observableInt2 = null;
                            }
                            R(10, observableInt2);
                            if (observableInt2 != null) {
                                i4 = observableInt2.b;
                            } else {
                                i4 = 0;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (mVar != null) {
                                observableField = mVar.f48475l;
                            } else {
                                observableField = null;
                            }
                            j3 = j2;
                            R(11, observableField);
                            str = observableField != null ? (String) observableField.e() : null;
                            if ((j3 & 28672) == 0) {
                                spannableStringBuilder = spannableStringBuilder2;
                                i5 = i8;
                                f3 = f4;
                                i2 = 0;
                            } else {
                                if (mVar != null) {
                                    observableInt = mVar.p;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                    spannableStringBuilder = spannableStringBuilder2;
                                    i5 = i8;
                                    f3 = f4;
                                } else {
                                    spannableStringBuilder = spannableStringBuilder2;
                                    i5 = i8;
                                    f3 = f4;
                                    i2 = 0;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & 28672) == 0) {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        } else {
                            if (mVar != null) {
                                observableInt = mVar.p;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                spannableStringBuilder = spannableStringBuilder2;
                                i5 = i8;
                                f3 = f4;
                            } else {
                                spannableStringBuilder = spannableStringBuilder2;
                                i5 = i8;
                                f3 = f4;
                                i2 = 0;
                            }
                        }
                    } else {
                        j7 = 24832;
                    }
                    if ((j2 & j7) != 0) {
                        if (mVar != null) {
                            observableFloat = mVar.x;
                        } else {
                            observableFloat = null;
                        }
                        R(8, observableFloat);
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        }
                    }
                    if ((j2 & j6) == 0) {
                        i3 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt3 = mVar.n;
                        } else {
                            observableInt3 = null;
                        }
                        R(9, observableInt3);
                        if (observableInt3 != null) {
                            i3 = observableInt3.b;
                        } else {
                            i3 = 0;
                        }
                    }
                    if ((j2 & j5) == 0) {
                        i4 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt2 = mVar.f48476m;
                        } else {
                            observableInt2 = null;
                        }
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (mVar != null) {
                            observableField = mVar.f48475l;
                        } else {
                            observableField = null;
                        }
                        j3 = j2;
                        R(11, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 28672) == 0) {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        } else {
                            if (mVar != null) {
                                observableInt = mVar.p;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                spannableStringBuilder = spannableStringBuilder2;
                                i5 = i8;
                                f3 = f4;
                            } else {
                                spannableStringBuilder = spannableStringBuilder2;
                                i5 = i8;
                                f3 = f4;
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & 28672) == 0) {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt = mVar.p;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                        } else {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        }
                    }
                } else {
                    j5 = 25600;
                }
                f2 = 0.0f;
                if ((j2 & 24592) == 0) {
                    str3 = null;
                } else {
                    if (mVar != null) {
                        observableField2 = mVar.f48474k;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 24608) != 0) {
                    if (mVar != null) {
                        qVar = mVar.f48473j;
                    } else {
                        qVar = null;
                    }
                    j6 = 25088;
                    T(5, qVar);
                } else {
                    j6 = 25088;
                    qVar = null;
                }
                if ((j2 & 24640) == 0) {
                    i7 = 0;
                } else {
                    if (mVar != null) {
                        observableInt5 = mVar.q;
                    } else {
                        observableInt5 = null;
                    }
                    R(6, observableInt5);
                    if (observableInt5 != null) {
                        i7 = observableInt5.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & 24704) != 0) {
                    if (mVar != null) {
                        observableInt4 = mVar.o;
                    } else {
                        observableInt4 = null;
                    }
                    j7 = 24832;
                    R(7, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j2 & j7) != 0) {
                        if (mVar != null) {
                            observableFloat = mVar.x;
                        } else {
                            observableFloat = null;
                        }
                        R(8, observableFloat);
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        }
                    }
                    if ((j2 & j6) == 0) {
                        i3 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt3 = mVar.n;
                        } else {
                            observableInt3 = null;
                        }
                        R(9, observableInt3);
                        if (observableInt3 != null) {
                            i3 = observableInt3.b;
                        } else {
                            i3 = 0;
                        }
                    }
                    if ((j2 & j5) == 0) {
                        i4 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt2 = mVar.f48476m;
                        } else {
                            observableInt2 = null;
                        }
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (mVar != null) {
                            observableField = mVar.f48475l;
                        } else {
                            observableField = null;
                        }
                        j3 = j2;
                        R(11, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 28672) == 0) {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        } else {
                            if (mVar != null) {
                                observableInt = mVar.p;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                spannableStringBuilder = spannableStringBuilder2;
                                i5 = i8;
                                f3 = f4;
                            } else {
                                spannableStringBuilder = spannableStringBuilder2;
                                i5 = i8;
                                f3 = f4;
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & 28672) == 0) {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt = mVar.p;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                        } else {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        }
                    }
                } else {
                    j7 = 24832;
                }
                if ((j2 & j7) != 0) {
                    if (mVar != null) {
                        observableFloat = mVar.x;
                    } else {
                        observableFloat = null;
                    }
                    R(8, observableFloat);
                    if (observableFloat != null) {
                        f4 = observableFloat.b;
                    }
                }
                if ((j2 & j6) == 0) {
                    i3 = 0;
                } else {
                    if (mVar != null) {
                        observableInt3 = mVar.n;
                    } else {
                        observableInt3 = null;
                    }
                    R(9, observableInt3);
                    if (observableInt3 != null) {
                        i3 = observableInt3.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j2 & j5) == 0) {
                    i4 = 0;
                } else {
                    if (mVar != null) {
                        observableInt2 = mVar.f48476m;
                    } else {
                        observableInt2 = null;
                    }
                    R(10, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (mVar != null) {
                        observableField = mVar.f48475l;
                    } else {
                        observableField = null;
                    }
                    j3 = j2;
                    R(11, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 28672) == 0) {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt = mVar.p;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                        } else {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & 28672) == 0) {
                    spannableStringBuilder = spannableStringBuilder2;
                    i5 = i8;
                    f3 = f4;
                    i2 = 0;
                } else {
                    if (mVar != null) {
                        observableInt = mVar.p;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                    } else {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    }
                }
            } else {
                j4 = 26624;
            }
            if ((j2 & 24584) != 0) {
                if (mVar != null) {
                    observableFloat2 = mVar.y;
                } else {
                    observableFloat2 = null;
                }
                j5 = 25600;
                R(3, observableFloat2);
                if (observableFloat2 != null) {
                    f2 = observableFloat2.b;
                }
                if ((j2 & 24592) == 0) {
                    str3 = null;
                } else {
                    if (mVar != null) {
                        observableField2 = mVar.f48474k;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 24608) != 0) {
                    if (mVar != null) {
                        qVar = mVar.f48473j;
                    } else {
                        qVar = null;
                    }
                    j6 = 25088;
                    T(5, qVar);
                } else {
                    j6 = 25088;
                    qVar = null;
                }
                if ((j2 & 24640) == 0) {
                    i7 = 0;
                } else {
                    if (mVar != null) {
                        observableInt5 = mVar.q;
                    } else {
                        observableInt5 = null;
                    }
                    R(6, observableInt5);
                    if (observableInt5 != null) {
                        i7 = observableInt5.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & 24704) != 0) {
                    if (mVar != null) {
                        observableInt4 = mVar.o;
                    } else {
                        observableInt4 = null;
                    }
                    j7 = 24832;
                    R(7, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j2 & j7) != 0) {
                        if (mVar != null) {
                            observableFloat = mVar.x;
                        } else {
                            observableFloat = null;
                        }
                        R(8, observableFloat);
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        }
                    }
                    if ((j2 & j6) == 0) {
                        i3 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt3 = mVar.n;
                        } else {
                            observableInt3 = null;
                        }
                        R(9, observableInt3);
                        if (observableInt3 != null) {
                            i3 = observableInt3.b;
                        } else {
                            i3 = 0;
                        }
                    }
                    if ((j2 & j5) == 0) {
                        i4 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt2 = mVar.f48476m;
                        } else {
                            observableInt2 = null;
                        }
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (mVar != null) {
                            observableField = mVar.f48475l;
                        } else {
                            observableField = null;
                        }
                        j3 = j2;
                        R(11, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 28672) == 0) {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        } else {
                            if (mVar != null) {
                                observableInt = mVar.p;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                spannableStringBuilder = spannableStringBuilder2;
                                i5 = i8;
                                f3 = f4;
                            } else {
                                spannableStringBuilder = spannableStringBuilder2;
                                i5 = i8;
                                f3 = f4;
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & 28672) == 0) {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt = mVar.p;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                        } else {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        }
                    }
                } else {
                    j7 = 24832;
                }
                if ((j2 & j7) != 0) {
                    if (mVar != null) {
                        observableFloat = mVar.x;
                    } else {
                        observableFloat = null;
                    }
                    R(8, observableFloat);
                    if (observableFloat != null) {
                        f4 = observableFloat.b;
                    }
                }
                if ((j2 & j6) == 0) {
                    i3 = 0;
                } else {
                    if (mVar != null) {
                        observableInt3 = mVar.n;
                    } else {
                        observableInt3 = null;
                    }
                    R(9, observableInt3);
                    if (observableInt3 != null) {
                        i3 = observableInt3.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j2 & j5) == 0) {
                    i4 = 0;
                } else {
                    if (mVar != null) {
                        observableInt2 = mVar.f48476m;
                    } else {
                        observableInt2 = null;
                    }
                    R(10, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (mVar != null) {
                        observableField = mVar.f48475l;
                    } else {
                        observableField = null;
                    }
                    j3 = j2;
                    R(11, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 28672) == 0) {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt = mVar.p;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                        } else {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & 28672) == 0) {
                    spannableStringBuilder = spannableStringBuilder2;
                    i5 = i8;
                    f3 = f4;
                    i2 = 0;
                } else {
                    if (mVar != null) {
                        observableInt = mVar.p;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                    } else {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    }
                }
            } else {
                j5 = 25600;
            }
            f2 = 0.0f;
            if ((j2 & 24592) == 0) {
                str3 = null;
            } else {
                if (mVar != null) {
                    observableField2 = mVar.f48474k;
                } else {
                    observableField2 = null;
                }
                R(4, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 24608) != 0) {
                if (mVar != null) {
                    qVar = mVar.f48473j;
                } else {
                    qVar = null;
                }
                j6 = 25088;
                T(5, qVar);
            } else {
                j6 = 25088;
                qVar = null;
            }
            if ((j2 & 24640) == 0) {
                i7 = 0;
            } else {
                if (mVar != null) {
                    observableInt5 = mVar.q;
                } else {
                    observableInt5 = null;
                }
                R(6, observableInt5);
                if (observableInt5 != null) {
                    i7 = observableInt5.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j2 & 24704) != 0) {
                if (mVar != null) {
                    observableInt4 = mVar.o;
                } else {
                    observableInt4 = null;
                }
                j7 = 24832;
                R(7, observableInt4);
                if (observableInt4 != null) {
                }
                if ((j2 & j7) != 0) {
                    if (mVar != null) {
                        observableFloat = mVar.x;
                    } else {
                        observableFloat = null;
                    }
                    R(8, observableFloat);
                    if (observableFloat != null) {
                        f4 = observableFloat.b;
                    }
                }
                if ((j2 & j6) == 0) {
                    i3 = 0;
                } else {
                    if (mVar != null) {
                        observableInt3 = mVar.n;
                    } else {
                        observableInt3 = null;
                    }
                    R(9, observableInt3);
                    if (observableInt3 != null) {
                        i3 = observableInt3.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j2 & j5) == 0) {
                    i4 = 0;
                } else {
                    if (mVar != null) {
                        observableInt2 = mVar.f48476m;
                    } else {
                        observableInt2 = null;
                    }
                    R(10, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (mVar != null) {
                        observableField = mVar.f48475l;
                    } else {
                        observableField = null;
                    }
                    j3 = j2;
                    R(11, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 28672) == 0) {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt = mVar.p;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                        } else {
                            spannableStringBuilder = spannableStringBuilder2;
                            i5 = i8;
                            f3 = f4;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & 28672) == 0) {
                    spannableStringBuilder = spannableStringBuilder2;
                    i5 = i8;
                    f3 = f4;
                    i2 = 0;
                } else {
                    if (mVar != null) {
                        observableInt = mVar.p;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                    } else {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    }
                }
            } else {
                j7 = 24832;
            }
            if ((j2 & j7) != 0) {
                if (mVar != null) {
                    observableFloat = mVar.x;
                } else {
                    observableFloat = null;
                }
                R(8, observableFloat);
                if (observableFloat != null) {
                    f4 = observableFloat.b;
                }
            }
            if ((j2 & j6) == 0) {
                i3 = 0;
            } else {
                if (mVar != null) {
                    observableInt3 = mVar.n;
                } else {
                    observableInt3 = null;
                }
                R(9, observableInt3);
                if (observableInt3 != null) {
                    i3 = observableInt3.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & j5) == 0) {
                i4 = 0;
            } else {
                if (mVar != null) {
                    observableInt2 = mVar.f48476m;
                } else {
                    observableInt2 = null;
                }
                R(10, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j4) != 0) {
                if (mVar != null) {
                    observableField = mVar.f48475l;
                } else {
                    observableField = null;
                }
                j3 = j2;
                R(11, observableField);
                if (observableField != null) {
                }
                if ((j3 & 28672) == 0) {
                    spannableStringBuilder = spannableStringBuilder2;
                    i5 = i8;
                    f3 = f4;
                    i2 = 0;
                } else {
                    if (mVar != null) {
                        observableInt = mVar.p;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                    } else {
                        spannableStringBuilder = spannableStringBuilder2;
                        i5 = i8;
                        f3 = f4;
                        i2 = 0;
                    }
                }
            } else {
                j3 = j2;
            }
            if ((j3 & 28672) == 0) {
                spannableStringBuilder = spannableStringBuilder2;
                i5 = i8;
                f3 = f4;
                i2 = 0;
            } else {
                if (mVar != null) {
                    observableInt = mVar.p;
                } else {
                    observableInt = null;
                }
                R(12, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    spannableStringBuilder = spannableStringBuilder2;
                    i5 = i8;
                    f3 = f4;
                } else {
                    spannableStringBuilder = spannableStringBuilder2;
                    i5 = i8;
                    f3 = f4;
                    i2 = 0;
                }
            }
        } else {
            j3 = j2;
            j4 = 26624;
            j5 = 25600;
            j6 = 25088;
            j7 = 24832;
            f2 = 0.0f;
            f3 = 0.0f;
            spannableStringBuilder = null;
            str = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            str2 = null;
            i5 = 0;
            cVar = null;
            i6 = 0;
            str3 = null;
            qVar = null;
            i7 = 0;
        }
        long j9 = j3 & 16384;
        HashMap map = j9 != 0 ? (HashMap) in.swiggy.android.commonapp.a.f31299c.getF87262a() : null;
        if (j9 != 0) {
            com.facebook.appevents.c.o0(this.w, this.C);
            com.facebook.appevents.c.n0(this.y, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j3 & 24592) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j3 & 24704) != 0) {
            this.w.setTextColor(i5);
        }
        if ((j3 & 24580) != 0) {
            kotlin.jvm.internal.m.d(this.w, i6);
        }
        if ((j3 & j6) != 0) {
            TextView textView = this.w;
            in.swiggy.android.dovoucher.di.a.A(textView.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_small), i3, textView);
        }
        if ((j3 & 24584) != 0) {
            kotlin.jvm.internal.m.j0(this.x, f2);
        }
        if ((j3 & 24578) != 0) {
            com.bumptech.glide.d.y0(this.x, spannableStringBuilder);
        }
        if ((j3 & 24640) != 0) {
            kotlin.jvm.internal.m.d(this.x, i7);
        }
        if ((j3 & 24608) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if ((j3 & j4) != 0 && androidx.databinding.z.p >= 4) {
            this.z.setContentDescription(str);
        }
        if ((j3 & 24576) != 0) {
            this.z.setOnTouchListener(cVar);
        }
        if ((j3 & j7) != 0) {
            kotlin.jvm.internal.m.j0(this.A, f3);
        }
        if ((j3 & 24577) != 0) {
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j3 & j5) != 0) {
            this.A.setTextColor(i4);
        }
        if ((j3 & 28672) != 0) {
            kotlin.jvm.internal.m.d(this.A, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 16384L;
        }
        C();
    }
}
