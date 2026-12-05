package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class y4 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public final e5 A;
    public in.swiggy.android.feature.listing.reminderbanner.b B;
    public final FrameLayout C;
    public com.example.widget_inline_filters.databinding.b D;
    public long E;
    public final MaterialCardView w;
    public final TextView x;
    public final ImageView y;
    public final TextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        F = zVar;
        zVar.Q(2, new String[]{"layout_timer_section"}, new int[]{6}, new int[]{in.swiggy.android.commonapp.i.layout_timer_section});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.layout, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, F, G);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        TextView textView = (TextView) objArrX[3];
        ImageView imageView = (ImageView) objArrX[5];
        TextView textView2 = (TextView) objArrX[4];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[2];
        e5 e5Var = (e5) objArrX[6];
        this.w = materialCardView;
        this.x = textView;
        this.y = imageView;
        this.z = textView2;
        this.A = e5Var;
        this.E = -1L;
        materialCardView.setTag(null);
        textView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.C = frameLayout;
        frameLayout.setTag(null);
        imageView.setTag(null);
        textView2.setTag(null);
        linearLayoutCompat.setTag(null);
        if (e5Var != null) {
            e5Var.f10148k = this;
        }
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
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2048;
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
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.feature.listing.reminderbanner.b bVar = (in.swiggy.android.feature.listing.reminderbanner.b) obj;
        R(1, bVar);
        this.B = bVar;
        synchronized (this) {
            this.E |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x013d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0142  */
    /* JADX WARN: Code duplicated, block: B:107:0x014c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0153  */
    /* JADX WARN: Code duplicated, block: B:112:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x015f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0162  */
    /* JADX WARN: Code duplicated, block: B:117:0x016b  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00df  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0115  */
    /* JADX WARN: Code duplicated, block: B:91:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0124  */
    /* JADX WARN: Code duplicated, block: B:97:0x012c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0133  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        int i3;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        String str;
        in.swiggy.android.feature.listing.reminderbanner.d dVar;
        String str2;
        com.example.widget_inline_filters.databinding.b bVar;
        String str3;
        String str4;
        String str5;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        String str6;
        int i12;
        int i13;
        String str7;
        int i14;
        String str8;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.feature.listing.reminderbanner.b bVar2 = this.B;
        int i15 = ((4096 & j2) > 0L ? 1 : ((4096 & j2) == 0L ? 0 : -1));
        if (i15 != 0) {
            i2 = in.swiggy.android.dls.f.textAppearanceBody3Bold;
            i3 = in.swiggy.android.dls.f.textAppearanceBody3Regular;
        } else {
            i2 = 0;
            i3 = 0;
        }
        String str9 = null;
        if ((8175 & j2) != 0) {
            if ((j2 & 4099) == 0) {
                str6 = null;
            } else {
                ObservableField observableField4 = bVar2 != null ? bVar2.K : null;
                R(0, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                } else {
                    str6 = null;
                }
            }
            j4 = 0;
            if ((j2 & 4098) == 0 || bVar2 == null) {
                j5 = 6146;
                dVar = null;
                bVar = null;
                i7 = 0;
            } else {
                dVar = bVar2.A0;
                i7 = bVar2.C0;
                j5 = 6146;
                bVar = this.D;
                if (bVar == null) {
                    bVar = new com.example.widget_inline_filters.databinding.b(9);
                    this.D = bVar;
                }
                bVar.b = bVar2;
            }
            if ((j2 & 4102) != 0) {
                ObservableField observableField5 = bVar2 != null ? bVar2.H : null;
                j6 = 5122;
                R(2, observableField5);
                if (observableField5 != null) {
                    str3 = (String) observableField5.e();
                }
                if ((j2 & 4106) == 0) {
                    i8 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt5 = bVar2.J;
                    } else {
                        observableInt5 = null;
                    }
                    R(3, observableInt5);
                    if (observableInt5 != null) {
                        i8 = observableInt5.b;
                    } else {
                        i8 = 0;
                    }
                }
                if ((j2 & 4130) != 0) {
                    if (bVar2 != null) {
                        observableInt4 = bVar2.c0;
                    } else {
                        observableInt4 = null;
                    }
                    j7 = 4610;
                    R(5, observableInt4);
                    i9 = observableInt4 != null ? observableInt4.b : 0;
                    if ((j2 & 4162) == 0) {
                        i6 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.M;
                        } else {
                            observableInt3 = null;
                        }
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                            i6 = observableInt3.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 4226) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.p0;
                        } else {
                            observableInt2 = null;
                        }
                        j3 = j2;
                        R(7, observableInt2);
                        i12 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j3 & 4354) == 0) {
                            i13 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.N;
                            } else {
                                observableInt = null;
                            }
                            R(8, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            } else {
                                i13 = 0;
                            }
                        }
                        if ((j3 & j7) == 0) {
                            str7 = null;
                        } else {
                            if (bVar2 != null) {
                                observableField3 = bVar2.O;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str7 = (String) observableField3.e();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.Y;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i12;
                            R(10, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.U;
                                } else {
                                    observableField = null;
                                }
                                R(11, observableField);
                                if (observableField != null) {
                                    str9 = (String) observableField.e();
                                }
                            }
                            str5 = str7;
                            str4 = str6;
                            str = str9;
                            i4 = i13;
                            str2 = str8;
                            i5 = i14;
                        } else {
                            i14 = i12;
                        }
                        str8 = null;
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.U;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                str9 = (String) observableField.e();
                            }
                        }
                        str5 = str7;
                        str4 = str6;
                        str = str9;
                        i4 = i13;
                        str2 = str8;
                        i5 = i14;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & 4354) == 0) {
                        i13 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.N;
                        } else {
                            observableInt = null;
                        }
                        R(8, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        } else {
                            i13 = 0;
                        }
                    }
                    if ((j3 & j7) == 0) {
                        str7 = null;
                    } else {
                        if (bVar2 != null) {
                            observableField3 = bVar2.O;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.Y;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i12;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.U;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                str9 = (String) observableField.e();
                            }
                        }
                        str5 = str7;
                        str4 = str6;
                        str = str9;
                        i4 = i13;
                        str2 = str8;
                        i5 = i14;
                    } else {
                        i14 = i12;
                    }
                    str8 = null;
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.U;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            str9 = (String) observableField.e();
                        }
                    }
                    str5 = str7;
                    str4 = str6;
                    str = str9;
                    i4 = i13;
                    str2 = str8;
                    i5 = i14;
                } else {
                    j7 = 4610;
                }
                if ((j2 & 4162) == 0) {
                    i6 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt3 = bVar2.M;
                    } else {
                        observableInt3 = null;
                    }
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                        i6 = observableInt3.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 4226) != 0) {
                    if (bVar2 != null) {
                        observableInt2 = bVar2.p0;
                    } else {
                        observableInt2 = null;
                    }
                    j3 = j2;
                    R(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & 4354) == 0) {
                        i13 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.N;
                        } else {
                            observableInt = null;
                        }
                        R(8, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        } else {
                            i13 = 0;
                        }
                    }
                    if ((j3 & j7) == 0) {
                        str7 = null;
                    } else {
                        if (bVar2 != null) {
                            observableField3 = bVar2.O;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.Y;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i12;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.U;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                str9 = (String) observableField.e();
                            }
                        }
                        str5 = str7;
                        str4 = str6;
                        str = str9;
                        i4 = i13;
                        str2 = str8;
                        i5 = i14;
                    } else {
                        i14 = i12;
                    }
                    str8 = null;
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.U;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            str9 = (String) observableField.e();
                        }
                    }
                    str5 = str7;
                    str4 = str6;
                    str = str9;
                    i4 = i13;
                    str2 = str8;
                    i5 = i14;
                } else {
                    j3 = j2;
                }
                if ((j3 & 4354) == 0) {
                    i13 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.N;
                    } else {
                        observableInt = null;
                    }
                    R(8, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.b;
                    } else {
                        i13 = 0;
                    }
                }
                if ((j3 & j7) == 0) {
                    str7 = null;
                } else {
                    if (bVar2 != null) {
                        observableField3 = bVar2.O;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (bVar2 != null) {
                        observableField2 = bVar2.Y;
                    } else {
                        observableField2 = null;
                    }
                    i14 = i12;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.e();
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.U;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            str9 = (String) observableField.e();
                        }
                    }
                    str5 = str7;
                    str4 = str6;
                    str = str9;
                    i4 = i13;
                    str2 = str8;
                    i5 = i14;
                } else {
                    i14 = i12;
                }
                str8 = null;
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.U;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        str9 = (String) observableField.e();
                    }
                }
                str5 = str7;
                str4 = str6;
                str = str9;
                i4 = i13;
                str2 = str8;
                i5 = i14;
            } else {
                j6 = 5122;
            }
            str3 = null;
            if ((j2 & 4106) == 0) {
                i8 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt5 = bVar2.J;
                } else {
                    observableInt5 = null;
                }
                R(3, observableInt5);
                if (observableInt5 != null) {
                    i8 = observableInt5.b;
                } else {
                    i8 = 0;
                }
            }
            if ((j2 & 4130) != 0) {
                if (bVar2 != null) {
                    observableInt4 = bVar2.c0;
                } else {
                    observableInt4 = null;
                }
                j7 = 4610;
                R(5, observableInt4);
                if (observableInt4 != null) {
                }
                if ((j2 & 4162) == 0) {
                    i6 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt3 = bVar2.M;
                    } else {
                        observableInt3 = null;
                    }
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                        i6 = observableInt3.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 4226) != 0) {
                    if (bVar2 != null) {
                        observableInt2 = bVar2.p0;
                    } else {
                        observableInt2 = null;
                    }
                    j3 = j2;
                    R(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & 4354) == 0) {
                        i13 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.N;
                        } else {
                            observableInt = null;
                        }
                        R(8, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        } else {
                            i13 = 0;
                        }
                    }
                    if ((j3 & j7) == 0) {
                        str7 = null;
                    } else {
                        if (bVar2 != null) {
                            observableField3 = bVar2.O;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str7 = (String) observableField3.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.Y;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i12;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.U;
                            } else {
                                observableField = null;
                            }
                            R(11, observableField);
                            if (observableField != null) {
                                str9 = (String) observableField.e();
                            }
                        }
                        str5 = str7;
                        str4 = str6;
                        str = str9;
                        i4 = i13;
                        str2 = str8;
                        i5 = i14;
                    } else {
                        i14 = i12;
                    }
                    str8 = null;
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.U;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            str9 = (String) observableField.e();
                        }
                    }
                    str5 = str7;
                    str4 = str6;
                    str = str9;
                    i4 = i13;
                    str2 = str8;
                    i5 = i14;
                } else {
                    j3 = j2;
                }
                if ((j3 & 4354) == 0) {
                    i13 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.N;
                    } else {
                        observableInt = null;
                    }
                    R(8, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.b;
                    } else {
                        i13 = 0;
                    }
                }
                if ((j3 & j7) == 0) {
                    str7 = null;
                } else {
                    if (bVar2 != null) {
                        observableField3 = bVar2.O;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (bVar2 != null) {
                        observableField2 = bVar2.Y;
                    } else {
                        observableField2 = null;
                    }
                    i14 = i12;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.e();
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.U;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            str9 = (String) observableField.e();
                        }
                    }
                    str5 = str7;
                    str4 = str6;
                    str = str9;
                    i4 = i13;
                    str2 = str8;
                    i5 = i14;
                } else {
                    i14 = i12;
                }
                str8 = null;
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.U;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        str9 = (String) observableField.e();
                    }
                }
                str5 = str7;
                str4 = str6;
                str = str9;
                i4 = i13;
                str2 = str8;
                i5 = i14;
            } else {
                j7 = 4610;
            }
            if ((j2 & 4162) == 0) {
                i6 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt3 = bVar2.M;
                } else {
                    observableInt3 = null;
                }
                R(6, observableInt3);
                if (observableInt3 != null) {
                    i6 = observableInt3.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 4226) != 0) {
                if (bVar2 != null) {
                    observableInt2 = bVar2.p0;
                } else {
                    observableInt2 = null;
                }
                j3 = j2;
                R(7, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j3 & 4354) == 0) {
                    i13 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.N;
                    } else {
                        observableInt = null;
                    }
                    R(8, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.b;
                    } else {
                        i13 = 0;
                    }
                }
                if ((j3 & j7) == 0) {
                    str7 = null;
                } else {
                    if (bVar2 != null) {
                        observableField3 = bVar2.O;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (bVar2 != null) {
                        observableField2 = bVar2.Y;
                    } else {
                        observableField2 = null;
                    }
                    i14 = i12;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.e();
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.U;
                        } else {
                            observableField = null;
                        }
                        R(11, observableField);
                        if (observableField != null) {
                            str9 = (String) observableField.e();
                        }
                    }
                    str5 = str7;
                    str4 = str6;
                    str = str9;
                    i4 = i13;
                    str2 = str8;
                    i5 = i14;
                } else {
                    i14 = i12;
                }
                str8 = null;
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.U;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        str9 = (String) observableField.e();
                    }
                }
                str5 = str7;
                str4 = str6;
                str = str9;
                i4 = i13;
                str2 = str8;
                i5 = i14;
            } else {
                j3 = j2;
            }
            if ((j3 & 4354) == 0) {
                i13 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt = bVar2.N;
                } else {
                    observableInt = null;
                }
                R(8, observableInt);
                if (observableInt != null) {
                    i13 = observableInt.b;
                } else {
                    i13 = 0;
                }
            }
            if ((j3 & j7) == 0) {
                str7 = null;
            } else {
                if (bVar2 != null) {
                    observableField3 = bVar2.O;
                } else {
                    observableField3 = null;
                }
                R(9, observableField3);
                if (observableField3 != null) {
                    str7 = (String) observableField3.e();
                } else {
                    str7 = null;
                }
            }
            if ((j3 & j6) != 0) {
                if (bVar2 != null) {
                    observableField2 = bVar2.Y;
                } else {
                    observableField2 = null;
                }
                i14 = i12;
                R(10, observableField2);
                if (observableField2 != null) {
                    str8 = (String) observableField2.e();
                }
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.U;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        str9 = (String) observableField.e();
                    }
                }
                str5 = str7;
                str4 = str6;
                str = str9;
                i4 = i13;
                str2 = str8;
                i5 = i14;
            } else {
                i14 = i12;
            }
            str8 = null;
            if ((j3 & j5) != 0) {
                if (bVar2 != null) {
                    observableField = bVar2.U;
                } else {
                    observableField = null;
                }
                R(11, observableField);
                if (observableField != null) {
                    str9 = (String) observableField.e();
                }
            }
            str5 = str7;
            str4 = str6;
            str = str9;
            i4 = i13;
            str2 = str8;
            i5 = i14;
        } else {
            j3 = j2;
            j4 = 0;
            j5 = 6146;
            j6 = 5122;
            j7 = 4610;
            str = null;
            dVar = null;
            str2 = null;
            bVar = null;
            str3 = null;
            str4 = null;
            str5 = null;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        if ((j3 & j5) != j4) {
            i11 = i15;
            i10 = i6;
            if (androidx.databinding.z.p >= 4) {
                this.w.setContentDescription(str);
            }
        } else {
            i10 = i6;
            i11 = i15;
        }
        if ((j3 & 4098) != j4) {
            com.facebook.appevents.c.o0(this.w, bVar);
            FrameLayout frameLayout = this.C;
            frameLayout.getClass();
            frameLayout.setBackgroundColor(i7);
            this.A.Z(dVar);
        }
        if ((j3 & 4354) != j4) {
            this.w.setCardBackgroundColor(i4);
        }
        if ((j3 & j7) != j4) {
            com.facebook.appevents.c.W(this.w, str5, null, null, null, null);
        }
        if ((j3 & 4102) != j4) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if (i11 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.x, i2);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.z, i3);
        }
        if ((j3 & 4106) != j4) {
            this.x.setTextColor(i8);
        }
        if ((j3 & 4130) != j4) {
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.y, i9);
        }
        if ((j3 & 4226) != j4) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.y, i5);
        }
        if ((j3 & j6) != j4) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str2);
        }
        if ((j3 & 4099) != j4) {
            com.bumptech.glide.d.y0(this.z, str4);
        }
        if ((j3 & 4162) != j4) {
            this.z.setTextColor(i10);
        }
        this.A.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.A.p();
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
        this.A.t();
        C();
    }
}
