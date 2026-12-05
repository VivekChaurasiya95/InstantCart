package in.swiggy.android.crosspollination.databinding;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableLong;
import androidx.databinding.g;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.commonsui.view.ExpirationTimerView;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.imageloading.h;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends z {
    public static final /* synthetic */ int F = 0;
    public final ImageCard A;
    public final ImageCard B;
    public final TextView C;
    public in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.c D;
    public long E;
    public final ImageButton w;
    public final ExpirationTimerView x;
    public final TextView y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(11, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, null);
        ImageButton imageButton = (ImageButton) objArrX[3];
        ExpirationTimerView expirationTimerView = (ExpirationTimerView) objArrX[6];
        TextView textView = (TextView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageCard imageCard = (ImageCard) objArrX[1];
        ImageCard imageCard2 = (ImageCard) objArrX[2];
        TextView textView2 = (TextView) objArrX[4];
        this.w = imageButton;
        this.x = expirationTimerView;
        this.y = textView;
        this.z = constraintLayout;
        this.A = imageCard;
        this.B = imageCard2;
        this.C = textView2;
        this.E = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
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
                    this.E |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (126 != i2) {
            return false;
        }
        Z((in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.c cVar) {
        this.D = cVar;
        synchronized (this) {
            this.E |= 2048;
        }
        c(126);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x013b  */
    /* JADX WARN: Code duplicated, block: B:106:0x013e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0149  */
    /* JADX WARN: Code duplicated, block: B:113:0x014e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0157  */
    /* JADX WARN: Code duplicated, block: B:117:0x015e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0169  */
    /* JADX WARN: Code duplicated, block: B:124:0x016e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0177  */
    /* JADX WARN: Code duplicated, block: B:128:0x017a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0185  */
    /* JADX WARN: Code duplicated, block: B:134:0x0188  */
    /* JADX WARN: Code duplicated, block: B:137:0x0190  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:45:0x009f  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:81:0x0100  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:91:0x0118  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    /* JADX WARN: Code duplicated, block: B:95:0x0123  */
    /* JADX WARN: Code duplicated, block: B:99:0x012c A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        int i2;
        int i3;
        in.swiggy.android.commonsui.view.b bVar;
        String str;
        in.swiggy.android.dls.imageloading.g gVar;
        int i4;
        in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.a aVar2;
        h hVar;
        String str2;
        in.swiggy.android.dls.imageloading.g gVar2;
        String str3;
        h hVar2;
        int i5;
        int i6;
        int i7;
        String str4;
        String str5;
        int i8;
        int i9;
        in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.a aVar3;
        in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.a aVar4;
        h hVar3;
        in.swiggy.android.dls.imageloading.g gVar3;
        h hVar4;
        String str6;
        in.swiggy.android.dls.imageloading.g gVar4;
        int i10;
        long j10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str7;
        String str8;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableField observableField2;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableLong observableLong;
        ObservableInt observableInt5;
        ObservableField observableField3;
        ObservableInt observableInt6;
        ObservableField observableField4;
        in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a aVar5;
        e eVar;
        e eVar2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.c cVar = this.D;
        if ((8191 & j2) != 0) {
            if ((j2 & 6144) != 0) {
                if (cVar != null) {
                    aVar4 = cVar.o;
                    aVar3 = cVar.f39197l;
                    j4 = 7168;
                    aVar5 = cVar.f39187a;
                } else {
                    j4 = 7168;
                    aVar3 = null;
                    aVar4 = null;
                    aVar5 = null;
                }
                if (aVar5 != null) {
                    eVar2 = aVar5.f39173c;
                    eVar = aVar5.f39174d;
                } else {
                    eVar = null;
                    eVar2 = null;
                }
                j5 = 6656;
                if (eVar2 != null) {
                    hVar4 = eVar2.b;
                    str6 = eVar2.f45173a;
                    gVar3 = eVar2.f45174c;
                } else {
                    gVar3 = null;
                    hVar4 = null;
                    str6 = null;
                }
                j6 = 6400;
                if (eVar != null) {
                    gVar4 = eVar.f45174c;
                    str2 = eVar.f45173a;
                    hVar3 = eVar.b;
                } else {
                    hVar3 = null;
                }
                if ((j2 & 6145) != 0) {
                    j7 = 6272;
                    if (cVar != null) {
                        observableField4 = cVar.b;
                    } else {
                        observableField4 = null;
                    }
                    R(0, observableField4);
                    str4 = observableField4 != null ? (String) observableField4.e() : null;
                    if ((j2 & 6146) == 0) {
                        i10 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt6 = cVar.f39192g;
                        } else {
                            observableInt6 = null;
                        }
                        R(1, observableInt6);
                        if (observableInt6 != null) {
                            i10 = observableInt6.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j2 & 6148) != 0) {
                        if (cVar != null) {
                            observableField3 = cVar.n;
                        } else {
                            observableField3 = null;
                        }
                        j8 = 6208;
                        R(2, observableField3);
                        in.swiggy.android.commonsui.view.b bVar2 = observableField3 != null ? (in.swiggy.android.commonsui.view.b) observableField3.e() : null;
                        if ((j2 & 6152) != 0) {
                            if (cVar != null) {
                                observableInt5 = cVar.f39195j;
                            } else {
                                observableInt5 = null;
                            }
                            j3 = j2;
                            R(3, observableInt5);
                            i3 = observableInt5 != null ? observableInt5.b : 0;
                            if ((j3 & 6160) == 0) {
                                j10 = 0;
                            } else {
                                if (cVar != null) {
                                    observableLong = cVar.f39191f;
                                } else {
                                    observableLong = null;
                                }
                                R(4, observableLong);
                                if (observableLong != null) {
                                    j10 = observableLong.b;
                                } else {
                                    j10 = 0;
                                }
                            }
                            long j11 = j10;
                            if ((j3 & 6176) == 0) {
                                i11 = 0;
                            } else {
                                if (cVar != null) {
                                    observableInt4 = cVar.f39188c;
                                } else {
                                    observableInt4 = null;
                                }
                                R(5, observableInt4);
                                if (observableInt4 != null) {
                                    i11 = observableInt4.b;
                                } else {
                                    i11 = 0;
                                }
                            }
                            if ((j3 & j8) != 0) {
                                if (cVar != null) {
                                    observableInt3 = cVar.f39190e;
                                } else {
                                    observableInt3 = null;
                                }
                                i12 = i11;
                                R(6, observableInt3);
                                i13 = observableInt3 != null ? observableInt3.b : 0;
                                if ((j3 & j7) != 0) {
                                    if (cVar != null) {
                                        observableInt2 = cVar.f39193h;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    i14 = i13;
                                    R(7, observableInt2);
                                    i15 = observableInt2 != null ? observableInt2.b : 0;
                                    if ((j3 & j6) != 0) {
                                        if (cVar != null) {
                                            observableField2 = cVar.f39196k;
                                        } else {
                                            observableField2 = null;
                                        }
                                        i2 = i15;
                                        R(8, observableField2);
                                        str7 = observableField2 != null ? (String) observableField2.e() : null;
                                        if ((j3 & j5) != 0) {
                                            if (cVar != null) {
                                                observableInt = cVar.f39198m;
                                            } else {
                                                observableInt = null;
                                            }
                                            str8 = str7;
                                            R(9, observableInt);
                                            i6 = observableInt != null ? observableInt.b : 0;
                                            if ((j3 & j4) == 0) {
                                                str5 = null;
                                            } else {
                                                if (cVar != null) {
                                                    observableField = cVar.f39189d;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(10, observableField);
                                                if (observableField != null) {
                                                    str5 = (String) observableField.e();
                                                } else {
                                                    str5 = null;
                                                }
                                            }
                                            hVar2 = hVar4;
                                            gVar2 = gVar4;
                                            aVar = aVar3;
                                            hVar = hVar3;
                                            gVar = gVar3;
                                            bVar = bVar2;
                                            i4 = i10;
                                            str3 = str6;
                                            j9 = j11;
                                            aVar2 = aVar4;
                                            i7 = i12;
                                            i5 = i14;
                                            str = str8;
                                        } else {
                                            str8 = str7;
                                        }
                                        if ((j3 & j4) == 0) {
                                            str5 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField = cVar.f39189d;
                                            } else {
                                                observableField = null;
                                            }
                                            R(10, observableField);
                                            if (observableField != null) {
                                                str5 = (String) observableField.e();
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        hVar2 = hVar4;
                                        gVar2 = gVar4;
                                        aVar = aVar3;
                                        hVar = hVar3;
                                        gVar = gVar3;
                                        bVar = bVar2;
                                        i4 = i10;
                                        str3 = str6;
                                        j9 = j11;
                                        aVar2 = aVar4;
                                        i7 = i12;
                                        i5 = i14;
                                        str = str8;
                                    } else {
                                        i2 = i15;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (cVar != null) {
                                            observableInt = cVar.f39198m;
                                        } else {
                                            observableInt = null;
                                        }
                                        str8 = str7;
                                        R(9, observableInt);
                                        if (observableInt != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            str5 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField = cVar.f39189d;
                                            } else {
                                                observableField = null;
                                            }
                                            R(10, observableField);
                                            if (observableField != null) {
                                                str5 = (String) observableField.e();
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        hVar2 = hVar4;
                                        gVar2 = gVar4;
                                        aVar = aVar3;
                                        hVar = hVar3;
                                        gVar = gVar3;
                                        bVar = bVar2;
                                        i4 = i10;
                                        str3 = str6;
                                        j9 = j11;
                                        aVar2 = aVar4;
                                        i7 = i12;
                                        i5 = i14;
                                        str = str8;
                                    } else {
                                        str8 = str7;
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j11;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j6) != 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.f39196k;
                                    } else {
                                        observableField2 = null;
                                    }
                                    i2 = i15;
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (cVar != null) {
                                            observableInt = cVar.f39198m;
                                        } else {
                                            observableInt = null;
                                        }
                                        str8 = str7;
                                        R(9, observableInt);
                                        if (observableInt != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            str5 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField = cVar.f39189d;
                                            } else {
                                                observableField = null;
                                            }
                                            R(10, observableField);
                                            if (observableField != null) {
                                                str5 = (String) observableField.e();
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        hVar2 = hVar4;
                                        gVar2 = gVar4;
                                        aVar = aVar3;
                                        hVar = hVar3;
                                        gVar = gVar3;
                                        bVar = bVar2;
                                        i4 = i10;
                                        str3 = str6;
                                        j9 = j11;
                                        aVar2 = aVar4;
                                        i7 = i12;
                                        i5 = i14;
                                        str = str8;
                                    } else {
                                        str8 = str7;
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j11;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    i2 = i15;
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j11;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j11;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j7) != 0) {
                                if (cVar != null) {
                                    observableInt2 = cVar.f39193h;
                                } else {
                                    observableInt2 = null;
                                }
                                i14 = i13;
                                R(7, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.f39196k;
                                    } else {
                                        observableField2 = null;
                                    }
                                    i2 = i15;
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (cVar != null) {
                                            observableInt = cVar.f39198m;
                                        } else {
                                            observableInt = null;
                                        }
                                        str8 = str7;
                                        R(9, observableInt);
                                        if (observableInt != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            str5 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField = cVar.f39189d;
                                            } else {
                                                observableField = null;
                                            }
                                            R(10, observableField);
                                            if (observableField != null) {
                                                str5 = (String) observableField.e();
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        hVar2 = hVar4;
                                        gVar2 = gVar4;
                                        aVar = aVar3;
                                        hVar = hVar3;
                                        gVar = gVar3;
                                        bVar = bVar2;
                                        i4 = i10;
                                        str3 = str6;
                                        j9 = j11;
                                        aVar2 = aVar4;
                                        i7 = i12;
                                        i5 = i14;
                                        str = str8;
                                    } else {
                                        str8 = str7;
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j11;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    i2 = i15;
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j11;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j11;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j11;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j11;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j11;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j11;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & 6160) == 0) {
                            j10 = 0;
                        } else {
                            if (cVar != null) {
                                observableLong = cVar.f39191f;
                            } else {
                                observableLong = null;
                            }
                            R(4, observableLong);
                            if (observableLong != null) {
                                j10 = observableLong.b;
                            } else {
                                j10 = 0;
                            }
                        }
                        long j12 = j10;
                        if ((j3 & 6176) == 0) {
                            i11 = 0;
                        } else {
                            if (cVar != null) {
                                observableInt4 = cVar.f39188c;
                            } else {
                                observableInt4 = null;
                            }
                            R(5, observableInt4);
                            if (observableInt4 != null) {
                                i11 = observableInt4.b;
                            } else {
                                i11 = 0;
                            }
                        }
                        if ((j3 & j8) != 0) {
                            if (cVar != null) {
                                observableInt3 = cVar.f39190e;
                            } else {
                                observableInt3 = null;
                            }
                            i12 = i11;
                            R(6, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (cVar != null) {
                                    observableInt2 = cVar.f39193h;
                                } else {
                                    observableInt2 = null;
                                }
                                i14 = i13;
                                R(7, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.f39196k;
                                    } else {
                                        observableField2 = null;
                                    }
                                    i2 = i15;
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (cVar != null) {
                                            observableInt = cVar.f39198m;
                                        } else {
                                            observableInt = null;
                                        }
                                        str8 = str7;
                                        R(9, observableInt);
                                        if (observableInt != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            str5 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField = cVar.f39189d;
                                            } else {
                                                observableField = null;
                                            }
                                            R(10, observableField);
                                            if (observableField != null) {
                                                str5 = (String) observableField.e();
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        hVar2 = hVar4;
                                        gVar2 = gVar4;
                                        aVar = aVar3;
                                        hVar = hVar3;
                                        gVar = gVar3;
                                        bVar = bVar2;
                                        i4 = i10;
                                        str3 = str6;
                                        j9 = j12;
                                        aVar2 = aVar4;
                                        i7 = i12;
                                        i5 = i14;
                                        str = str8;
                                    } else {
                                        str8 = str7;
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j12;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    i2 = i15;
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j12;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j12;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j12;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j12;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j12;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j12;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j12;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j12;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j12;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j12;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j12;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j12;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j12;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j12;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        j8 = 6208;
                    }
                    if ((j2 & 6152) != 0) {
                        if (cVar != null) {
                            observableInt5 = cVar.f39195j;
                        } else {
                            observableInt5 = null;
                        }
                        j3 = j2;
                        R(3, observableInt5);
                        if (observableInt5 != null) {
                        }
                        if ((j3 & 6160) == 0) {
                            j10 = 0;
                        } else {
                            if (cVar != null) {
                                observableLong = cVar.f39191f;
                            } else {
                                observableLong = null;
                            }
                            R(4, observableLong);
                            if (observableLong != null) {
                                j10 = observableLong.b;
                            } else {
                                j10 = 0;
                            }
                        }
                        long j13 = j10;
                        if ((j3 & 6176) == 0) {
                            i11 = 0;
                        } else {
                            if (cVar != null) {
                                observableInt4 = cVar.f39188c;
                            } else {
                                observableInt4 = null;
                            }
                            R(5, observableInt4);
                            if (observableInt4 != null) {
                                i11 = observableInt4.b;
                            } else {
                                i11 = 0;
                            }
                        }
                        if ((j3 & j8) != 0) {
                            if (cVar != null) {
                                observableInt3 = cVar.f39190e;
                            } else {
                                observableInt3 = null;
                            }
                            i12 = i11;
                            R(6, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (cVar != null) {
                                    observableInt2 = cVar.f39193h;
                                } else {
                                    observableInt2 = null;
                                }
                                i14 = i13;
                                R(7, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.f39196k;
                                    } else {
                                        observableField2 = null;
                                    }
                                    i2 = i15;
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (cVar != null) {
                                            observableInt = cVar.f39198m;
                                        } else {
                                            observableInt = null;
                                        }
                                        str8 = str7;
                                        R(9, observableInt);
                                        if (observableInt != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            str5 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField = cVar.f39189d;
                                            } else {
                                                observableField = null;
                                            }
                                            R(10, observableField);
                                            if (observableField != null) {
                                                str5 = (String) observableField.e();
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        hVar2 = hVar4;
                                        gVar2 = gVar4;
                                        aVar = aVar3;
                                        hVar = hVar3;
                                        gVar = gVar3;
                                        bVar = bVar2;
                                        i4 = i10;
                                        str3 = str6;
                                        j9 = j13;
                                        aVar2 = aVar4;
                                        i7 = i12;
                                        i5 = i14;
                                        str = str8;
                                    } else {
                                        str8 = str7;
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j13;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    i2 = i15;
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j13;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j13;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j13;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j13;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j13;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j13;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j13;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j13;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j13;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j13;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j13;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j13;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j13;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j13;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & 6160) == 0) {
                        j10 = 0;
                    } else {
                        if (cVar != null) {
                            observableLong = cVar.f39191f;
                        } else {
                            observableLong = null;
                        }
                        R(4, observableLong);
                        if (observableLong != null) {
                            j10 = observableLong.b;
                        } else {
                            j10 = 0;
                        }
                    }
                    long j14 = j10;
                    if ((j3 & 6176) == 0) {
                        i11 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt4 = cVar.f39188c;
                        } else {
                            observableInt4 = null;
                        }
                        R(5, observableInt4);
                        if (observableInt4 != null) {
                            i11 = observableInt4.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j3 & j8) != 0) {
                        if (cVar != null) {
                            observableInt3 = cVar.f39190e;
                        } else {
                            observableInt3 = null;
                        }
                        i12 = i11;
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j14;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j14;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j14;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j14;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j14;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j14;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j14;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j14;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j14;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j14;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j14;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j14;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j14;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j14;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j14;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j14;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    j7 = 6272;
                }
                if ((j2 & 6146) == 0) {
                    i10 = 0;
                } else {
                    if (cVar != null) {
                        observableInt6 = cVar.f39192g;
                    } else {
                        observableInt6 = null;
                    }
                    R(1, observableInt6);
                    if (observableInt6 != null) {
                        i10 = observableInt6.b;
                    } else {
                        i10 = 0;
                    }
                }
                if ((j2 & 6148) != 0) {
                    if (cVar != null) {
                        observableField3 = cVar.n;
                    } else {
                        observableField3 = null;
                    }
                    j8 = 6208;
                    R(2, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j2 & 6152) != 0) {
                        if (cVar != null) {
                            observableInt5 = cVar.f39195j;
                        } else {
                            observableInt5 = null;
                        }
                        j3 = j2;
                        R(3, observableInt5);
                        if (observableInt5 != null) {
                        }
                        if ((j3 & 6160) == 0) {
                            j10 = 0;
                        } else {
                            if (cVar != null) {
                                observableLong = cVar.f39191f;
                            } else {
                                observableLong = null;
                            }
                            R(4, observableLong);
                            if (observableLong != null) {
                                j10 = observableLong.b;
                            } else {
                                j10 = 0;
                            }
                        }
                        long j15 = j10;
                        if ((j3 & 6176) == 0) {
                            i11 = 0;
                        } else {
                            if (cVar != null) {
                                observableInt4 = cVar.f39188c;
                            } else {
                                observableInt4 = null;
                            }
                            R(5, observableInt4);
                            if (observableInt4 != null) {
                                i11 = observableInt4.b;
                            } else {
                                i11 = 0;
                            }
                        }
                        if ((j3 & j8) != 0) {
                            if (cVar != null) {
                                observableInt3 = cVar.f39190e;
                            } else {
                                observableInt3 = null;
                            }
                            i12 = i11;
                            R(6, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (cVar != null) {
                                    observableInt2 = cVar.f39193h;
                                } else {
                                    observableInt2 = null;
                                }
                                i14 = i13;
                                R(7, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.f39196k;
                                    } else {
                                        observableField2 = null;
                                    }
                                    i2 = i15;
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (cVar != null) {
                                            observableInt = cVar.f39198m;
                                        } else {
                                            observableInt = null;
                                        }
                                        str8 = str7;
                                        R(9, observableInt);
                                        if (observableInt != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            str5 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField = cVar.f39189d;
                                            } else {
                                                observableField = null;
                                            }
                                            R(10, observableField);
                                            if (observableField != null) {
                                                str5 = (String) observableField.e();
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        hVar2 = hVar4;
                                        gVar2 = gVar4;
                                        aVar = aVar3;
                                        hVar = hVar3;
                                        gVar = gVar3;
                                        bVar = bVar2;
                                        i4 = i10;
                                        str3 = str6;
                                        j9 = j15;
                                        aVar2 = aVar4;
                                        i7 = i12;
                                        i5 = i14;
                                        str = str8;
                                    } else {
                                        str8 = str7;
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j15;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    i2 = i15;
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j15;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j15;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j15;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j15;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j15;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j15;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j15;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j15;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j15;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j15;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j15;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j15;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j15;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j15;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & 6160) == 0) {
                        j10 = 0;
                    } else {
                        if (cVar != null) {
                            observableLong = cVar.f39191f;
                        } else {
                            observableLong = null;
                        }
                        R(4, observableLong);
                        if (observableLong != null) {
                            j10 = observableLong.b;
                        } else {
                            j10 = 0;
                        }
                    }
                    long j16 = j10;
                    if ((j3 & 6176) == 0) {
                        i11 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt4 = cVar.f39188c;
                        } else {
                            observableInt4 = null;
                        }
                        R(5, observableInt4);
                        if (observableInt4 != null) {
                            i11 = observableInt4.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j3 & j8) != 0) {
                        if (cVar != null) {
                            observableInt3 = cVar.f39190e;
                        } else {
                            observableInt3 = null;
                        }
                        i12 = i11;
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j16;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j16;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j16;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j16;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j16;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j16;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j16;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j16;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j16;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j16;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j16;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j16;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j16;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j16;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j16;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j16;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    j8 = 6208;
                }
                if ((j2 & 6152) != 0) {
                    if (cVar != null) {
                        observableInt5 = cVar.f39195j;
                    } else {
                        observableInt5 = null;
                    }
                    j3 = j2;
                    R(3, observableInt5);
                    if (observableInt5 != null) {
                    }
                    if ((j3 & 6160) == 0) {
                        j10 = 0;
                    } else {
                        if (cVar != null) {
                            observableLong = cVar.f39191f;
                        } else {
                            observableLong = null;
                        }
                        R(4, observableLong);
                        if (observableLong != null) {
                            j10 = observableLong.b;
                        } else {
                            j10 = 0;
                        }
                    }
                    long j17 = j10;
                    if ((j3 & 6176) == 0) {
                        i11 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt4 = cVar.f39188c;
                        } else {
                            observableInt4 = null;
                        }
                        R(5, observableInt4);
                        if (observableInt4 != null) {
                            i11 = observableInt4.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j3 & j8) != 0) {
                        if (cVar != null) {
                            observableInt3 = cVar.f39190e;
                        } else {
                            observableInt3 = null;
                        }
                        i12 = i11;
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j17;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j17;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j17;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j17;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j17;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j17;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j17;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j17;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j17;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j17;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j17;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j17;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j17;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j17;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j17;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j17;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    j3 = j2;
                }
                if ((j3 & 6160) == 0) {
                    j10 = 0;
                } else {
                    if (cVar != null) {
                        observableLong = cVar.f39191f;
                    } else {
                        observableLong = null;
                    }
                    R(4, observableLong);
                    if (observableLong != null) {
                        j10 = observableLong.b;
                    } else {
                        j10 = 0;
                    }
                }
                long j18 = j10;
                if ((j3 & 6176) == 0) {
                    i11 = 0;
                } else {
                    if (cVar != null) {
                        observableInt4 = cVar.f39188c;
                    } else {
                        observableInt4 = null;
                    }
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                        i11 = observableInt4.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j3 & j8) != 0) {
                    if (cVar != null) {
                        observableInt3 = cVar.f39190e;
                    } else {
                        observableInt3 = null;
                    }
                    i12 = i11;
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j18;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j18;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j18;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j18;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j18;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j18;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j18;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j18;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i12 = i11;
                }
                if ((j3 & j7) != 0) {
                    if (cVar != null) {
                        observableInt2 = cVar.f39193h;
                    } else {
                        observableInt2 = null;
                    }
                    i14 = i13;
                    R(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j18;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j18;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j18;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j18;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i14 = i13;
                }
                if ((j3 & j6) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.f39196k;
                    } else {
                        observableField2 = null;
                    }
                    i2 = i15;
                    R(8, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j18;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j18;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i2 = i15;
                }
                if ((j3 & j5) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.f39198m;
                    } else {
                        observableInt = null;
                    }
                    str8 = str7;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j18;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    str8 = str7;
                }
                if ((j3 & j4) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f39189d;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                hVar2 = hVar4;
                gVar2 = gVar4;
                aVar = aVar3;
                hVar = hVar3;
                gVar = gVar3;
                bVar = bVar2;
                i4 = i10;
                str3 = str6;
                j9 = j18;
                aVar2 = aVar4;
                i7 = i12;
                i5 = i14;
                str = str8;
            } else {
                j4 = 7168;
                j5 = 6656;
                j6 = 6400;
                aVar3 = null;
                aVar4 = null;
                hVar3 = null;
                gVar3 = null;
                hVar4 = null;
                str6 = null;
            }
            gVar4 = null;
            str2 = null;
            if ((j2 & 6145) != 0) {
                j7 = 6272;
                if (cVar != null) {
                    observableField4 = cVar.b;
                } else {
                    observableField4 = null;
                }
                R(0, observableField4);
                if (observableField4 != null) {
                }
                if ((j2 & 6146) == 0) {
                    i10 = 0;
                } else {
                    if (cVar != null) {
                        observableInt6 = cVar.f39192g;
                    } else {
                        observableInt6 = null;
                    }
                    R(1, observableInt6);
                    if (observableInt6 != null) {
                        i10 = observableInt6.b;
                    } else {
                        i10 = 0;
                    }
                }
                if ((j2 & 6148) != 0) {
                    if (cVar != null) {
                        observableField3 = cVar.n;
                    } else {
                        observableField3 = null;
                    }
                    j8 = 6208;
                    R(2, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j2 & 6152) != 0) {
                        if (cVar != null) {
                            observableInt5 = cVar.f39195j;
                        } else {
                            observableInt5 = null;
                        }
                        j3 = j2;
                        R(3, observableInt5);
                        if (observableInt5 != null) {
                        }
                        if ((j3 & 6160) == 0) {
                            j10 = 0;
                        } else {
                            if (cVar != null) {
                                observableLong = cVar.f39191f;
                            } else {
                                observableLong = null;
                            }
                            R(4, observableLong);
                            if (observableLong != null) {
                                j10 = observableLong.b;
                            } else {
                                j10 = 0;
                            }
                        }
                        long j19 = j10;
                        if ((j3 & 6176) == 0) {
                            i11 = 0;
                        } else {
                            if (cVar != null) {
                                observableInt4 = cVar.f39188c;
                            } else {
                                observableInt4 = null;
                            }
                            R(5, observableInt4);
                            if (observableInt4 != null) {
                                i11 = observableInt4.b;
                            } else {
                                i11 = 0;
                            }
                        }
                        if ((j3 & j8) != 0) {
                            if (cVar != null) {
                                observableInt3 = cVar.f39190e;
                            } else {
                                observableInt3 = null;
                            }
                            i12 = i11;
                            R(6, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (cVar != null) {
                                    observableInt2 = cVar.f39193h;
                                } else {
                                    observableInt2 = null;
                                }
                                i14 = i13;
                                R(7, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (cVar != null) {
                                        observableField2 = cVar.f39196k;
                                    } else {
                                        observableField2 = null;
                                    }
                                    i2 = i15;
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (cVar != null) {
                                            observableInt = cVar.f39198m;
                                        } else {
                                            observableInt = null;
                                        }
                                        str8 = str7;
                                        R(9, observableInt);
                                        if (observableInt != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            str5 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField = cVar.f39189d;
                                            } else {
                                                observableField = null;
                                            }
                                            R(10, observableField);
                                            if (observableField != null) {
                                                str5 = (String) observableField.e();
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        hVar2 = hVar4;
                                        gVar2 = gVar4;
                                        aVar = aVar3;
                                        hVar = hVar3;
                                        gVar = gVar3;
                                        bVar = bVar2;
                                        i4 = i10;
                                        str3 = str6;
                                        j9 = j19;
                                        aVar2 = aVar4;
                                        i7 = i12;
                                        i5 = i14;
                                        str = str8;
                                    } else {
                                        str8 = str7;
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j19;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    i2 = i15;
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j19;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j19;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j19;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j19;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j19;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j19;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j19;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j19;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j19;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j19;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j19;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j19;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j19;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j19;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & 6160) == 0) {
                        j10 = 0;
                    } else {
                        if (cVar != null) {
                            observableLong = cVar.f39191f;
                        } else {
                            observableLong = null;
                        }
                        R(4, observableLong);
                        if (observableLong != null) {
                            j10 = observableLong.b;
                        } else {
                            j10 = 0;
                        }
                    }
                    long j110 = j10;
                    if ((j3 & 6176) == 0) {
                        i11 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt4 = cVar.f39188c;
                        } else {
                            observableInt4 = null;
                        }
                        R(5, observableInt4);
                        if (observableInt4 != null) {
                            i11 = observableInt4.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j3 & j8) != 0) {
                        if (cVar != null) {
                            observableInt3 = cVar.f39190e;
                        } else {
                            observableInt3 = null;
                        }
                        i12 = i11;
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j110;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j110;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j110;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j110;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j110;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j110;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j110;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j110;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j110;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j110;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j110;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j110;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j110;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j110;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j110;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j110;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    j8 = 6208;
                }
                if ((j2 & 6152) != 0) {
                    if (cVar != null) {
                        observableInt5 = cVar.f39195j;
                    } else {
                        observableInt5 = null;
                    }
                    j3 = j2;
                    R(3, observableInt5);
                    if (observableInt5 != null) {
                    }
                    if ((j3 & 6160) == 0) {
                        j10 = 0;
                    } else {
                        if (cVar != null) {
                            observableLong = cVar.f39191f;
                        } else {
                            observableLong = null;
                        }
                        R(4, observableLong);
                        if (observableLong != null) {
                            j10 = observableLong.b;
                        } else {
                            j10 = 0;
                        }
                    }
                    long j111 = j10;
                    if ((j3 & 6176) == 0) {
                        i11 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt4 = cVar.f39188c;
                        } else {
                            observableInt4 = null;
                        }
                        R(5, observableInt4);
                        if (observableInt4 != null) {
                            i11 = observableInt4.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j3 & j8) != 0) {
                        if (cVar != null) {
                            observableInt3 = cVar.f39190e;
                        } else {
                            observableInt3 = null;
                        }
                        i12 = i11;
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j111;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j111;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j111;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j111;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j111;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j111;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j111;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j111;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j111;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j111;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j111;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j111;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j111;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j111;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j111;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j111;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    j3 = j2;
                }
                if ((j3 & 6160) == 0) {
                    j10 = 0;
                } else {
                    if (cVar != null) {
                        observableLong = cVar.f39191f;
                    } else {
                        observableLong = null;
                    }
                    R(4, observableLong);
                    if (observableLong != null) {
                        j10 = observableLong.b;
                    } else {
                        j10 = 0;
                    }
                }
                long j112 = j10;
                if ((j3 & 6176) == 0) {
                    i11 = 0;
                } else {
                    if (cVar != null) {
                        observableInt4 = cVar.f39188c;
                    } else {
                        observableInt4 = null;
                    }
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                        i11 = observableInt4.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j3 & j8) != 0) {
                    if (cVar != null) {
                        observableInt3 = cVar.f39190e;
                    } else {
                        observableInt3 = null;
                    }
                    i12 = i11;
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j112;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j112;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j112;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j112;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j112;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j112;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j112;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j112;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i12 = i11;
                }
                if ((j3 & j7) != 0) {
                    if (cVar != null) {
                        observableInt2 = cVar.f39193h;
                    } else {
                        observableInt2 = null;
                    }
                    i14 = i13;
                    R(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j112;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j112;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j112;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j112;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i14 = i13;
                }
                if ((j3 & j6) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.f39196k;
                    } else {
                        observableField2 = null;
                    }
                    i2 = i15;
                    R(8, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j112;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j112;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i2 = i15;
                }
                if ((j3 & j5) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.f39198m;
                    } else {
                        observableInt = null;
                    }
                    str8 = str7;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j112;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    str8 = str7;
                }
                if ((j3 & j4) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f39189d;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                hVar2 = hVar4;
                gVar2 = gVar4;
                aVar = aVar3;
                hVar = hVar3;
                gVar = gVar3;
                bVar = bVar2;
                i4 = i10;
                str3 = str6;
                j9 = j112;
                aVar2 = aVar4;
                i7 = i12;
                i5 = i14;
                str = str8;
            } else {
                j7 = 6272;
            }
            if ((j2 & 6146) == 0) {
                i10 = 0;
            } else {
                if (cVar != null) {
                    observableInt6 = cVar.f39192g;
                } else {
                    observableInt6 = null;
                }
                R(1, observableInt6);
                if (observableInt6 != null) {
                    i10 = observableInt6.b;
                } else {
                    i10 = 0;
                }
            }
            if ((j2 & 6148) != 0) {
                if (cVar != null) {
                    observableField3 = cVar.n;
                } else {
                    observableField3 = null;
                }
                j8 = 6208;
                R(2, observableField3);
                if (observableField3 != null) {
                }
                if ((j2 & 6152) != 0) {
                    if (cVar != null) {
                        observableInt5 = cVar.f39195j;
                    } else {
                        observableInt5 = null;
                    }
                    j3 = j2;
                    R(3, observableInt5);
                    if (observableInt5 != null) {
                    }
                    if ((j3 & 6160) == 0) {
                        j10 = 0;
                    } else {
                        if (cVar != null) {
                            observableLong = cVar.f39191f;
                        } else {
                            observableLong = null;
                        }
                        R(4, observableLong);
                        if (observableLong != null) {
                            j10 = observableLong.b;
                        } else {
                            j10 = 0;
                        }
                    }
                    long j113 = j10;
                    if ((j3 & 6176) == 0) {
                        i11 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt4 = cVar.f39188c;
                        } else {
                            observableInt4 = null;
                        }
                        R(5, observableInt4);
                        if (observableInt4 != null) {
                            i11 = observableInt4.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j3 & j8) != 0) {
                        if (cVar != null) {
                            observableInt3 = cVar.f39190e;
                        } else {
                            observableInt3 = null;
                        }
                        i12 = i11;
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (cVar != null) {
                                observableInt2 = cVar.f39193h;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(7, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (cVar != null) {
                                    observableField2 = cVar.f39196k;
                                } else {
                                    observableField2 = null;
                                }
                                i2 = i15;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (cVar != null) {
                                        observableInt = cVar.f39198m;
                                    } else {
                                        observableInt = null;
                                    }
                                    str8 = str7;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f39189d;
                                        } else {
                                            observableField = null;
                                        }
                                        R(10, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    hVar2 = hVar4;
                                    gVar2 = gVar4;
                                    aVar = aVar3;
                                    hVar = hVar3;
                                    gVar = gVar3;
                                    bVar = bVar2;
                                    i4 = i10;
                                    str3 = str6;
                                    j9 = j113;
                                    aVar2 = aVar4;
                                    i7 = i12;
                                    i5 = i14;
                                    str = str8;
                                } else {
                                    str8 = str7;
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j113;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                i2 = i15;
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j113;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j113;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j113;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j113;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j113;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j113;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j113;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j113;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j113;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j113;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j113;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j113;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j113;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j113;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    j3 = j2;
                }
                if ((j3 & 6160) == 0) {
                    j10 = 0;
                } else {
                    if (cVar != null) {
                        observableLong = cVar.f39191f;
                    } else {
                        observableLong = null;
                    }
                    R(4, observableLong);
                    if (observableLong != null) {
                        j10 = observableLong.b;
                    } else {
                        j10 = 0;
                    }
                }
                long j114 = j10;
                if ((j3 & 6176) == 0) {
                    i11 = 0;
                } else {
                    if (cVar != null) {
                        observableInt4 = cVar.f39188c;
                    } else {
                        observableInt4 = null;
                    }
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                        i11 = observableInt4.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j3 & j8) != 0) {
                    if (cVar != null) {
                        observableInt3 = cVar.f39190e;
                    } else {
                        observableInt3 = null;
                    }
                    i12 = i11;
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j114;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j114;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j114;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j114;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j114;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j114;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j114;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j114;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i12 = i11;
                }
                if ((j3 & j7) != 0) {
                    if (cVar != null) {
                        observableInt2 = cVar.f39193h;
                    } else {
                        observableInt2 = null;
                    }
                    i14 = i13;
                    R(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j114;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j114;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j114;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j114;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i14 = i13;
                }
                if ((j3 & j6) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.f39196k;
                    } else {
                        observableField2 = null;
                    }
                    i2 = i15;
                    R(8, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j114;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j114;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i2 = i15;
                }
                if ((j3 & j5) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.f39198m;
                    } else {
                        observableInt = null;
                    }
                    str8 = str7;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j114;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    str8 = str7;
                }
                if ((j3 & j4) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f39189d;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                hVar2 = hVar4;
                gVar2 = gVar4;
                aVar = aVar3;
                hVar = hVar3;
                gVar = gVar3;
                bVar = bVar2;
                i4 = i10;
                str3 = str6;
                j9 = j114;
                aVar2 = aVar4;
                i7 = i12;
                i5 = i14;
                str = str8;
            } else {
                j8 = 6208;
            }
            if ((j2 & 6152) != 0) {
                if (cVar != null) {
                    observableInt5 = cVar.f39195j;
                } else {
                    observableInt5 = null;
                }
                j3 = j2;
                R(3, observableInt5);
                if (observableInt5 != null) {
                }
                if ((j3 & 6160) == 0) {
                    j10 = 0;
                } else {
                    if (cVar != null) {
                        observableLong = cVar.f39191f;
                    } else {
                        observableLong = null;
                    }
                    R(4, observableLong);
                    if (observableLong != null) {
                        j10 = observableLong.b;
                    } else {
                        j10 = 0;
                    }
                }
                long j115 = j10;
                if ((j3 & 6176) == 0) {
                    i11 = 0;
                } else {
                    if (cVar != null) {
                        observableInt4 = cVar.f39188c;
                    } else {
                        observableInt4 = null;
                    }
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                        i11 = observableInt4.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j3 & j8) != 0) {
                    if (cVar != null) {
                        observableInt3 = cVar.f39190e;
                    } else {
                        observableInt3 = null;
                    }
                    i12 = i11;
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.f39193h;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(7, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (cVar != null) {
                                observableField2 = cVar.f39196k;
                            } else {
                                observableField2 = null;
                            }
                            i2 = i15;
                            R(8, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (cVar != null) {
                                    observableInt = cVar.f39198m;
                                } else {
                                    observableInt = null;
                                }
                                str8 = str7;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f39189d;
                                    } else {
                                        observableField = null;
                                    }
                                    R(10, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                hVar2 = hVar4;
                                gVar2 = gVar4;
                                aVar = aVar3;
                                hVar = hVar3;
                                gVar = gVar3;
                                bVar = bVar2;
                                i4 = i10;
                                str3 = str6;
                                j9 = j115;
                                aVar2 = aVar4;
                                i7 = i12;
                                i5 = i14;
                                str = str8;
                            } else {
                                str8 = str7;
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j115;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            i2 = i15;
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j115;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j115;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j115;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j115;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j115;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j115;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i12 = i11;
                }
                if ((j3 & j7) != 0) {
                    if (cVar != null) {
                        observableInt2 = cVar.f39193h;
                    } else {
                        observableInt2 = null;
                    }
                    i14 = i13;
                    R(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j115;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j115;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j115;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j115;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i14 = i13;
                }
                if ((j3 & j6) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.f39196k;
                    } else {
                        observableField2 = null;
                    }
                    i2 = i15;
                    R(8, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j115;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j115;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i2 = i15;
                }
                if ((j3 & j5) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.f39198m;
                    } else {
                        observableInt = null;
                    }
                    str8 = str7;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j115;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    str8 = str7;
                }
                if ((j3 & j4) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f39189d;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                hVar2 = hVar4;
                gVar2 = gVar4;
                aVar = aVar3;
                hVar = hVar3;
                gVar = gVar3;
                bVar = bVar2;
                i4 = i10;
                str3 = str6;
                j9 = j115;
                aVar2 = aVar4;
                i7 = i12;
                i5 = i14;
                str = str8;
            } else {
                j3 = j2;
            }
            if ((j3 & 6160) == 0) {
                j10 = 0;
            } else {
                if (cVar != null) {
                    observableLong = cVar.f39191f;
                } else {
                    observableLong = null;
                }
                R(4, observableLong);
                if (observableLong != null) {
                    j10 = observableLong.b;
                } else {
                    j10 = 0;
                }
            }
            long j116 = j10;
            if ((j3 & 6176) == 0) {
                i11 = 0;
            } else {
                if (cVar != null) {
                    observableInt4 = cVar.f39188c;
                } else {
                    observableInt4 = null;
                }
                R(5, observableInt4);
                if (observableInt4 != null) {
                    i11 = observableInt4.b;
                } else {
                    i11 = 0;
                }
            }
            if ((j3 & j8) != 0) {
                if (cVar != null) {
                    observableInt3 = cVar.f39190e;
                } else {
                    observableInt3 = null;
                }
                i12 = i11;
                R(6, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j3 & j7) != 0) {
                    if (cVar != null) {
                        observableInt2 = cVar.f39193h;
                    } else {
                        observableInt2 = null;
                    }
                    i14 = i13;
                    R(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (cVar != null) {
                            observableField2 = cVar.f39196k;
                        } else {
                            observableField2 = null;
                        }
                        i2 = i15;
                        R(8, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (cVar != null) {
                                observableInt = cVar.f39198m;
                            } else {
                                observableInt = null;
                            }
                            str8 = str7;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j4) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f39189d;
                                } else {
                                    observableField = null;
                                }
                                R(10, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            hVar2 = hVar4;
                            gVar2 = gVar4;
                            aVar = aVar3;
                            hVar = hVar3;
                            gVar = gVar3;
                            bVar = bVar2;
                            i4 = i10;
                            str3 = str6;
                            j9 = j116;
                            aVar2 = aVar4;
                            i7 = i12;
                            i5 = i14;
                            str = str8;
                        } else {
                            str8 = str7;
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j116;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        i2 = i15;
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j116;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j116;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i14 = i13;
                }
                if ((j3 & j6) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.f39196k;
                    } else {
                        observableField2 = null;
                    }
                    i2 = i15;
                    R(8, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j116;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j116;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i2 = i15;
                }
                if ((j3 & j5) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.f39198m;
                    } else {
                        observableInt = null;
                    }
                    str8 = str7;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j116;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    str8 = str7;
                }
                if ((j3 & j4) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f39189d;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                hVar2 = hVar4;
                gVar2 = gVar4;
                aVar = aVar3;
                hVar = hVar3;
                gVar = gVar3;
                bVar = bVar2;
                i4 = i10;
                str3 = str6;
                j9 = j116;
                aVar2 = aVar4;
                i7 = i12;
                i5 = i14;
                str = str8;
            } else {
                i12 = i11;
            }
            if ((j3 & j7) != 0) {
                if (cVar != null) {
                    observableInt2 = cVar.f39193h;
                } else {
                    observableInt2 = null;
                }
                i14 = i13;
                R(7, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j3 & j6) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.f39196k;
                    } else {
                        observableField2 = null;
                    }
                    i2 = i15;
                    R(8, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f39198m;
                        } else {
                            observableInt = null;
                        }
                        str8 = str7;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j4) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f39189d;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        hVar2 = hVar4;
                        gVar2 = gVar4;
                        aVar = aVar3;
                        hVar = hVar3;
                        gVar = gVar3;
                        bVar = bVar2;
                        i4 = i10;
                        str3 = str6;
                        j9 = j116;
                        aVar2 = aVar4;
                        i7 = i12;
                        i5 = i14;
                        str = str8;
                    } else {
                        str8 = str7;
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j116;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    i2 = i15;
                }
                if ((j3 & j5) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.f39198m;
                    } else {
                        observableInt = null;
                    }
                    str8 = str7;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j116;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    str8 = str7;
                }
                if ((j3 & j4) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f39189d;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                hVar2 = hVar4;
                gVar2 = gVar4;
                aVar = aVar3;
                hVar = hVar3;
                gVar = gVar3;
                bVar = bVar2;
                i4 = i10;
                str3 = str6;
                j9 = j116;
                aVar2 = aVar4;
                i7 = i12;
                i5 = i14;
                str = str8;
            } else {
                i14 = i13;
            }
            if ((j3 & j6) != 0) {
                if (cVar != null) {
                    observableField2 = cVar.f39196k;
                } else {
                    observableField2 = null;
                }
                i2 = i15;
                R(8, observableField2);
                if (observableField2 != null) {
                }
                if ((j3 & j5) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.f39198m;
                    } else {
                        observableInt = null;
                    }
                    str8 = str7;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j4) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f39189d;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    hVar2 = hVar4;
                    gVar2 = gVar4;
                    aVar = aVar3;
                    hVar = hVar3;
                    gVar = gVar3;
                    bVar = bVar2;
                    i4 = i10;
                    str3 = str6;
                    j9 = j116;
                    aVar2 = aVar4;
                    i7 = i12;
                    i5 = i14;
                    str = str8;
                } else {
                    str8 = str7;
                }
                if ((j3 & j4) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f39189d;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                hVar2 = hVar4;
                gVar2 = gVar4;
                aVar = aVar3;
                hVar = hVar3;
                gVar = gVar3;
                bVar = bVar2;
                i4 = i10;
                str3 = str6;
                j9 = j116;
                aVar2 = aVar4;
                i7 = i12;
                i5 = i14;
                str = str8;
            } else {
                i2 = i15;
            }
            if ((j3 & j5) != 0) {
                if (cVar != null) {
                    observableInt = cVar.f39198m;
                } else {
                    observableInt = null;
                }
                str8 = str7;
                R(9, observableInt);
                if (observableInt != null) {
                }
                if ((j3 & j4) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f39189d;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                hVar2 = hVar4;
                gVar2 = gVar4;
                aVar = aVar3;
                hVar = hVar3;
                gVar = gVar3;
                bVar = bVar2;
                i4 = i10;
                str3 = str6;
                j9 = j116;
                aVar2 = aVar4;
                i7 = i12;
                i5 = i14;
                str = str8;
            } else {
                str8 = str7;
            }
            if ((j3 & j4) == 0) {
                str5 = null;
            } else {
                if (cVar != null) {
                    observableField = cVar.f39189d;
                } else {
                    observableField = null;
                }
                R(10, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                } else {
                    str5 = null;
                }
            }
            hVar2 = hVar4;
            gVar2 = gVar4;
            aVar = aVar3;
            hVar = hVar3;
            gVar = gVar3;
            bVar = bVar2;
            i4 = i10;
            str3 = str6;
            j9 = j116;
            aVar2 = aVar4;
            i7 = i12;
            i5 = i14;
            str = str8;
        } else {
            j3 = j2;
            j4 = 7168;
            j5 = 6656;
            j6 = 6400;
            j7 = 6272;
            j8 = 6208;
            j9 = 0;
            i2 = 0;
            i3 = 0;
            bVar = null;
            str = null;
            gVar = null;
            i4 = 0;
            aVar = null;
            aVar2 = null;
            hVar = null;
            str2 = null;
            gVar2 = null;
            str3 = null;
            hVar2 = null;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            str4 = null;
            str5 = null;
        }
        long j20 = j3 & 4096;
        if (j20 != 0) {
            int i16 = f.textAppearanceBody3Bold;
            i8 = f.textAppearanceHeader5Black;
            i9 = i16;
        } else {
            i8 = 0;
            i9 = 0;
        }
        if ((j3 & 6144) != 0) {
            this.w.setOnClickListener(aVar);
            this.A.setOnClickListener(aVar2);
            in.swiggy.android.widgetlist.menufooter.di.a.D(this.A, gVar2, hVar, str2);
            this.B.setOnClickListener(aVar2);
            in.swiggy.android.widgetlist.menufooter.di.a.D(this.B, gVar, hVar2, str3);
        }
        if ((j3 & 6152) != 0) {
            m.d(this.w, i3);
        }
        if ((j3 & j6) != 0) {
            l.K(this.w, str, BucketKey$BucketKeyValue.PASSIVE);
        }
        if (j20 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.x, i9);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i8);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.C, i9);
        }
        if ((j3 & 6146) != 0) {
            this.x.setTextColor(i4);
        }
        if ((j3 & j7) != 0) {
            m.d(this.x, i2);
        }
        if ((j3 & 6160) != 0) {
            this.x.setExpiresIn(j9);
        }
        if ((j3 & 6148) != 0) {
            this.x.setOnExpireListener(bVar);
        }
        if ((j3 & 6145) != 0) {
            com.bumptech.glide.d.y0(this.y, str4);
        }
        if ((j3 & 6176) != 0) {
            this.y.setTextColor(i7);
        }
        if ((j3 & j5) != 0) {
            this.C.setMaxLines(i6);
        }
        if ((j3 & j4) != 0) {
            com.bumptech.glide.d.y0(this.C, str5);
        }
        if ((j3 & j8) != 0) {
            this.C.setTextColor(i5);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 4096L;
        }
        C();
    }
}
