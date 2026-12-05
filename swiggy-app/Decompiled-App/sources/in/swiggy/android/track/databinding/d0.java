package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.track.views.SavingsFlipTextView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final ConstraintLayout A;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.x B;
    public in.swiggy.android.splash_revamped.databinding.c C;
    public long D;
    public final ImageView w;
    public final SavingsFlipTextView x;
    public final ImageView y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.info_container, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(androidx.databinding.g gVar, View view) {
        super(11, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, E);
        ImageView imageView = (ImageView) objArrX[1];
        SavingsFlipTextView savingsFlipTextView = (SavingsFlipTextView) objArrX[3];
        ImageView imageView2 = (ImageView) objArrX[2];
        ImageView imageView3 = (ImageView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = imageView;
        this.x = savingsFlipTextView;
        this.y = imageView2;
        this.z = imageView3;
        this.A = constraintLayout;
        this.D = -1L;
        imageView.setTag(null);
        savingsFlipTextView.setTag(null);
        imageView2.setTag(null);
        imageView3.setTag(null);
        constraintLayout.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.track.v4.viewmodels.widgetvm.x) obj;
        synchronized (this) {
            this.D |= 2048;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:77:0x0109  */
    /* JADX WARN: Code duplicated, block: B:78:0x0110  */
    /* JADX WARN: Code duplicated, block: B:80:0x0114  */
    /* JADX WARN: Code duplicated, block: B:81:0x011b  */
    /* JADX WARN: Code duplicated, block: B:83:0x011f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0122  */
    /* JADX WARN: Code duplicated, block: B:86:0x0125  */
    /* JADX WARN: Code duplicated, block: B:88:0x012a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x013a  */
    /* JADX WARN: Code duplicated, block: B:93:0x013d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0145  */
    /* JADX WARN: Code duplicated, block: B:97:0x014c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        String str2;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        Long l2;
        String str3;
        List list;
        Long l3;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        long j7;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.x xVar = this.B;
        long j8 = 6148;
        Integer numValueOf = null;
        if ((8191 & j2) != 0) {
            if ((j2 & 6145) == 0) {
                str2 = null;
            } else {
                ObservableField observableField6 = xVar != null ? xVar.o : null;
                R(0, observableField6);
                if (observableField6 != null) {
                    str2 = (String) observableField6.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 6146) != 0) {
                j4 = 6272;
                ObservableBoolean observableBoolean4 = xVar != null ? xVar.p : null;
                R(1, observableBoolean4);
                if (observableBoolean4 != null) {
                    z2 = observableBoolean4.b;
                }
                j5 = 8032;
                if ((j2 & 6144) != 0 || xVar == null) {
                    cVar = null;
                } else {
                    cVar = this.C;
                    if (cVar == null) {
                        cVar = new in.swiggy.android.splash_revamped.databinding.c(8);
                        this.C = cVar;
                    }
                    cVar.b = xVar;
                }
                if ((j2 & 6148) != 0) {
                    if (xVar != null) {
                        observableBoolean3 = xVar.t;
                    } else {
                        observableBoolean3 = null;
                    }
                    j6 = 6160;
                    R(2, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z3 = observableBoolean3.b;
                    }
                    if ((j2 & 6152) == 0) {
                        z4 = false;
                    } else {
                        if (xVar != null) {
                            observableBoolean2 = xVar.r;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(3, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z4 = observableBoolean2.b;
                        } else {
                            z4 = false;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (xVar != null) {
                            observableField5 = xVar.q;
                        } else {
                            observableField5 = null;
                        }
                        j3 = 6152;
                        R(4, observableField5);
                        if (observableField5 != null) {
                            str3 = (String) observableField5.e();
                        }
                        if ((j2 & 8032) != 0) {
                            if (xVar != null) {
                                observableField2 = xVar.x;
                                observableField3 = xVar.v;
                                observableField4 = xVar.y;
                                observableBoolean = xVar.w;
                                observableInt = xVar.z;
                            } else {
                                observableBoolean = null;
                                observableInt = null;
                                observableField2 = null;
                                observableField3 = null;
                                observableField4 = null;
                            }
                            R(5, observableField2);
                            R(6, observableField3);
                            R(8, observableField4);
                            R(9, observableBoolean);
                            R(10, observableInt);
                            if (observableField2 != null) {
                                l2 = (Long) observableField2.e();
                            } else {
                                l2 = null;
                            }
                            if (observableField3 != null) {
                                list = (List) observableField3.e();
                            } else {
                                list = null;
                            }
                            if (observableField4 != null) {
                                l3 = (Long) observableField4.e();
                            } else {
                                l3 = null;
                            }
                            if (observableBoolean != null) {
                                z = observableBoolean.b;
                            } else {
                                z = false;
                            }
                            i2 = observableInt != null ? observableInt.b : 0;
                            if ((j2 & j4) == 0) {
                                str = null;
                            } else {
                                if (xVar != null) {
                                    observableField = xVar.s;
                                } else {
                                    observableField = null;
                                }
                                R(7, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                } else {
                                    str = null;
                                }
                            }
                        } else {
                            j8 = 6148;
                            l2 = null;
                            list = null;
                            l3 = null;
                            z = false;
                        }
                        if ((j2 & j4) == 0) {
                            str = null;
                        } else {
                            if (xVar != null) {
                                observableField = xVar.s;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                            } else {
                                str = null;
                            }
                        }
                    } else {
                        j3 = 6152;
                    }
                    str3 = null;
                    if ((j2 & 8032) != 0) {
                        if (xVar != null) {
                            observableField2 = xVar.x;
                            observableField3 = xVar.v;
                            observableField4 = xVar.y;
                            observableBoolean = xVar.w;
                            observableInt = xVar.z;
                        } else {
                            observableBoolean = null;
                            observableInt = null;
                            observableField2 = null;
                            observableField3 = null;
                            observableField4 = null;
                        }
                        R(5, observableField2);
                        R(6, observableField3);
                        R(8, observableField4);
                        R(9, observableBoolean);
                        R(10, observableInt);
                        if (observableField2 != null) {
                            l2 = (Long) observableField2.e();
                        } else {
                            l2 = null;
                        }
                        if (observableField3 != null) {
                            list = (List) observableField3.e();
                        } else {
                            list = null;
                        }
                        if (observableField4 != null) {
                            l3 = (Long) observableField4.e();
                        } else {
                            l3 = null;
                        }
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                        if (observableInt != null) {
                        }
                        if ((j2 & j4) == 0) {
                            str = null;
                        } else {
                            if (xVar != null) {
                                observableField = xVar.s;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                            } else {
                                str = null;
                            }
                        }
                    } else {
                        j8 = 6148;
                        l2 = null;
                        list = null;
                        l3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        str = null;
                    } else {
                        if (xVar != null) {
                            observableField = xVar.s;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j6 = 6160;
                }
                z3 = false;
                if ((j2 & 6152) == 0) {
                    z4 = false;
                } else {
                    if (xVar != null) {
                        observableBoolean2 = xVar.r;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (xVar != null) {
                        observableField5 = xVar.q;
                    } else {
                        observableField5 = null;
                    }
                    j3 = 6152;
                    R(4, observableField5);
                    if (observableField5 != null) {
                        str3 = (String) observableField5.e();
                    }
                    if ((j2 & 8032) != 0) {
                        if (xVar != null) {
                            observableField2 = xVar.x;
                            observableField3 = xVar.v;
                            observableField4 = xVar.y;
                            observableBoolean = xVar.w;
                            observableInt = xVar.z;
                        } else {
                            observableBoolean = null;
                            observableInt = null;
                            observableField2 = null;
                            observableField3 = null;
                            observableField4 = null;
                        }
                        R(5, observableField2);
                        R(6, observableField3);
                        R(8, observableField4);
                        R(9, observableBoolean);
                        R(10, observableInt);
                        if (observableField2 != null) {
                            l2 = (Long) observableField2.e();
                        } else {
                            l2 = null;
                        }
                        if (observableField3 != null) {
                            list = (List) observableField3.e();
                        } else {
                            list = null;
                        }
                        if (observableField4 != null) {
                            l3 = (Long) observableField4.e();
                        } else {
                            l3 = null;
                        }
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                        if (observableInt != null) {
                        }
                        if ((j2 & j4) == 0) {
                            str = null;
                        } else {
                            if (xVar != null) {
                                observableField = xVar.s;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                            } else {
                                str = null;
                            }
                        }
                    } else {
                        j8 = 6148;
                        l2 = null;
                        list = null;
                        l3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        str = null;
                    } else {
                        if (xVar != null) {
                            observableField = xVar.s;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j3 = 6152;
                }
                str3 = null;
                if ((j2 & 8032) != 0) {
                    if (xVar != null) {
                        observableField2 = xVar.x;
                        observableField3 = xVar.v;
                        observableField4 = xVar.y;
                        observableBoolean = xVar.w;
                        observableInt = xVar.z;
                    } else {
                        observableBoolean = null;
                        observableInt = null;
                        observableField2 = null;
                        observableField3 = null;
                        observableField4 = null;
                    }
                    R(5, observableField2);
                    R(6, observableField3);
                    R(8, observableField4);
                    R(9, observableBoolean);
                    R(10, observableInt);
                    if (observableField2 != null) {
                        l2 = (Long) observableField2.e();
                    } else {
                        l2 = null;
                    }
                    if (observableField3 != null) {
                        list = (List) observableField3.e();
                    } else {
                        list = null;
                    }
                    if (observableField4 != null) {
                        l3 = (Long) observableField4.e();
                    } else {
                        l3 = null;
                    }
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (observableInt != null) {
                    }
                    if ((j2 & j4) == 0) {
                        str = null;
                    } else {
                        if (xVar != null) {
                            observableField = xVar.s;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j8 = 6148;
                    l2 = null;
                    list = null;
                    l3 = null;
                    z = false;
                }
                if ((j2 & j4) == 0) {
                    str = null;
                } else {
                    if (xVar != null) {
                        observableField = xVar.s;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j4 = 6272;
            }
            z2 = false;
            j5 = 8032;
            if ((j2 & 6144) != 0) {
                cVar = null;
            } else {
                cVar = null;
            }
            if ((j2 & 6148) != 0) {
                if (xVar != null) {
                    observableBoolean3 = xVar.t;
                } else {
                    observableBoolean3 = null;
                }
                j6 = 6160;
                R(2, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                }
                if ((j2 & 6152) == 0) {
                    z4 = false;
                } else {
                    if (xVar != null) {
                        observableBoolean2 = xVar.r;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (xVar != null) {
                        observableField5 = xVar.q;
                    } else {
                        observableField5 = null;
                    }
                    j3 = 6152;
                    R(4, observableField5);
                    if (observableField5 != null) {
                        str3 = (String) observableField5.e();
                    }
                    if ((j2 & 8032) != 0) {
                        if (xVar != null) {
                            observableField2 = xVar.x;
                            observableField3 = xVar.v;
                            observableField4 = xVar.y;
                            observableBoolean = xVar.w;
                            observableInt = xVar.z;
                        } else {
                            observableBoolean = null;
                            observableInt = null;
                            observableField2 = null;
                            observableField3 = null;
                            observableField4 = null;
                        }
                        R(5, observableField2);
                        R(6, observableField3);
                        R(8, observableField4);
                        R(9, observableBoolean);
                        R(10, observableInt);
                        if (observableField2 != null) {
                            l2 = (Long) observableField2.e();
                        } else {
                            l2 = null;
                        }
                        if (observableField3 != null) {
                            list = (List) observableField3.e();
                        } else {
                            list = null;
                        }
                        if (observableField4 != null) {
                            l3 = (Long) observableField4.e();
                        } else {
                            l3 = null;
                        }
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                        if (observableInt != null) {
                        }
                        if ((j2 & j4) == 0) {
                            str = null;
                        } else {
                            if (xVar != null) {
                                observableField = xVar.s;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                            } else {
                                str = null;
                            }
                        }
                    } else {
                        j8 = 6148;
                        l2 = null;
                        list = null;
                        l3 = null;
                        z = false;
                    }
                    if ((j2 & j4) == 0) {
                        str = null;
                    } else {
                        if (xVar != null) {
                            observableField = xVar.s;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j3 = 6152;
                }
                str3 = null;
                if ((j2 & 8032) != 0) {
                    if (xVar != null) {
                        observableField2 = xVar.x;
                        observableField3 = xVar.v;
                        observableField4 = xVar.y;
                        observableBoolean = xVar.w;
                        observableInt = xVar.z;
                    } else {
                        observableBoolean = null;
                        observableInt = null;
                        observableField2 = null;
                        observableField3 = null;
                        observableField4 = null;
                    }
                    R(5, observableField2);
                    R(6, observableField3);
                    R(8, observableField4);
                    R(9, observableBoolean);
                    R(10, observableInt);
                    if (observableField2 != null) {
                        l2 = (Long) observableField2.e();
                    } else {
                        l2 = null;
                    }
                    if (observableField3 != null) {
                        list = (List) observableField3.e();
                    } else {
                        list = null;
                    }
                    if (observableField4 != null) {
                        l3 = (Long) observableField4.e();
                    } else {
                        l3 = null;
                    }
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (observableInt != null) {
                    }
                    if ((j2 & j4) == 0) {
                        str = null;
                    } else {
                        if (xVar != null) {
                            observableField = xVar.s;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j8 = 6148;
                    l2 = null;
                    list = null;
                    l3 = null;
                    z = false;
                }
                if ((j2 & j4) == 0) {
                    str = null;
                } else {
                    if (xVar != null) {
                        observableField = xVar.s;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j6 = 6160;
            }
            z3 = false;
            if ((j2 & 6152) == 0) {
                z4 = false;
            } else {
                if (xVar != null) {
                    observableBoolean2 = xVar.r;
                } else {
                    observableBoolean2 = null;
                }
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & j6) != 0) {
                if (xVar != null) {
                    observableField5 = xVar.q;
                } else {
                    observableField5 = null;
                }
                j3 = 6152;
                R(4, observableField5);
                if (observableField5 != null) {
                    str3 = (String) observableField5.e();
                }
                if ((j2 & 8032) != 0) {
                    if (xVar != null) {
                        observableField2 = xVar.x;
                        observableField3 = xVar.v;
                        observableField4 = xVar.y;
                        observableBoolean = xVar.w;
                        observableInt = xVar.z;
                    } else {
                        observableBoolean = null;
                        observableInt = null;
                        observableField2 = null;
                        observableField3 = null;
                        observableField4 = null;
                    }
                    R(5, observableField2);
                    R(6, observableField3);
                    R(8, observableField4);
                    R(9, observableBoolean);
                    R(10, observableInt);
                    if (observableField2 != null) {
                        l2 = (Long) observableField2.e();
                    } else {
                        l2 = null;
                    }
                    if (observableField3 != null) {
                        list = (List) observableField3.e();
                    } else {
                        list = null;
                    }
                    if (observableField4 != null) {
                        l3 = (Long) observableField4.e();
                    } else {
                        l3 = null;
                    }
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (observableInt != null) {
                    }
                    if ((j2 & j4) == 0) {
                        str = null;
                    } else {
                        if (xVar != null) {
                            observableField = xVar.s;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j8 = 6148;
                    l2 = null;
                    list = null;
                    l3 = null;
                    z = false;
                }
                if ((j2 & j4) == 0) {
                    str = null;
                } else {
                    if (xVar != null) {
                        observableField = xVar.s;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j3 = 6152;
            }
            str3 = null;
            if ((j2 & 8032) != 0) {
                if (xVar != null) {
                    observableField2 = xVar.x;
                    observableField3 = xVar.v;
                    observableField4 = xVar.y;
                    observableBoolean = xVar.w;
                    observableInt = xVar.z;
                } else {
                    observableBoolean = null;
                    observableInt = null;
                    observableField2 = null;
                    observableField3 = null;
                    observableField4 = null;
                }
                R(5, observableField2);
                R(6, observableField3);
                R(8, observableField4);
                R(9, observableBoolean);
                R(10, observableInt);
                if (observableField2 != null) {
                    l2 = (Long) observableField2.e();
                } else {
                    l2 = null;
                }
                if (observableField3 != null) {
                    list = (List) observableField3.e();
                } else {
                    list = null;
                }
                if (observableField4 != null) {
                    l3 = (Long) observableField4.e();
                } else {
                    l3 = null;
                }
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (observableInt != null) {
                }
                if ((j2 & j4) == 0) {
                    str = null;
                } else {
                    if (xVar != null) {
                        observableField = xVar.s;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j8 = 6148;
                l2 = null;
                list = null;
                l3 = null;
                z = false;
            }
            if ((j2 & j4) == 0) {
                str = null;
            } else {
                if (xVar != null) {
                    observableField = xVar.s;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
        } else {
            j3 = 6152;
            j8 = 6148;
            j4 = 6272;
            j5 = 8032;
            j6 = 6160;
            str = null;
            str2 = null;
            cVar = null;
            l2 = null;
            str3 = null;
            list = null;
            l3 = null;
            z = false;
            i2 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if ((j2 & j8) != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
        }
        if ((j2 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
        }
        if ((j2 & j5) != 0) {
            SavingsFlipTextView savingsFlipTextView = this.x;
            savingsFlipTextView.getClass();
            if (list == null) {
                list = EmptyList.f87280a;
            }
            long jLongValue = l2 != null ? l2.longValue() : 0L;
            if (jLongValue < 0) {
                jLongValue = 0;
            }
            long jLongValue2 = l3 != null ? l3.longValue() : 0L;
            if (jLongValue2 < 0) {
                jLongValue2 = 0;
            }
            j7 = j2;
            if (!Intrinsics.e(savingsFlipTextView.f67884a, list) || savingsFlipTextView.b != z || savingsFlipTextView.f67885c != jLongValue || savingsFlipTextView.f67886d != jLongValue2 || savingsFlipTextView.f67887e != i2) {
                savingsFlipTextView.b();
                savingsFlipTextView.f67884a = list;
                savingsFlipTextView.b = z;
                savingsFlipTextView.f67885c = jLongValue;
                savingsFlipTextView.f67886d = jLongValue2;
                savingsFlipTextView.f67887e = i2;
                savingsFlipTextView.f67888f = 0;
                int size = list.size();
                if (i2 > 0 && size > 1) {
                    numValueOf = Integer.valueOf((int) kotlin.ranges.r.f((((long) i2) * ((long) size)) - 1, 0L, 2147483647L));
                }
                savingsFlipTextView.f67889g = numValueOf;
                in.swiggy.android.track.v4.data.savingswidget.model.b bVar = (in.swiggy.android.track.v4.data.savingswidget.model.b) CollectionsKt.firstOrNull(list);
                if (bVar != null) {
                    savingsFlipTextView.a(bVar, false);
                }
                if (savingsFlipTextView.isAttachedToWindow()) {
                    savingsFlipTextView.c();
                }
            }
        } else {
            j7 = j2;
        }
        if ((j7 & 6146) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j7 & 6145) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str2);
        }
        if ((j7 & j3) != 0) {
            com.facebook.appevents.c.z0(this.z, z4);
        }
        if ((j7 & j6) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.z, str3);
        }
        if ((j7 & 6144) != 0) {
            com.facebook.appevents.c.o0(this.A, cVar);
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
            this.D = 4096L;
        }
        C();
    }
}
