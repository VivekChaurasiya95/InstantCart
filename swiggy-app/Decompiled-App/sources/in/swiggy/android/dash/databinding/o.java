package in.swiggy.android.dash.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public in.swiggy.android.dash.itemdetail.a D;
    public final TextView E;
    public final TextView F;
    public long G;
    public final LinearLayout w;
    public final View x;
    public final ConstraintLayout y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.divier_2, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, H);
        LinearLayout linearLayout = (LinearLayout) objArrX[6];
        View view2 = (View) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        RecyclerView recyclerView = (RecyclerView) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[4];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        this.w = linearLayout;
        this.x = view2;
        this.y = constraintLayout;
        this.z = recyclerView;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.C = dlsTextView3;
        this.G = -1L;
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArrX[7];
        this.E = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrX[8];
        this.F = textView2;
        textView2.setTag(null);
        recyclerView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        constraintLayout2.setTag(null);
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
                    this.G |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 512;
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
        this.D = (in.swiggy.android.dash.itemdetail.a) obj;
        synchronized (this) {
            this.G |= FileUtils.ONE_KB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0160  */
    /* JADX WARN: Code duplicated, block: B:106:0x0172  */
    /* JADX WARN: Code duplicated, block: B:109:0x017d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0188  */
    /* JADX WARN: Code duplicated, block: B:115:0x0193  */
    /* JADX WARN: Code duplicated, block: B:117:0x019a  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0100  */
    /* JADX WARN: Code duplicated, block: B:87:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x010c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0111  */
    /* JADX WARN: Code duplicated, block: B:92:0x0120  */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:95:0x012b  */
    /* JADX WARN: Code duplicated, block: B:96:0x012e  */
    /* JADX WARN: Code duplicated, block: B:98:0x013c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        SpannableString spannableString;
        String str;
        SpannableString spannableString2;
        SpannableString spannableString3;
        String str2;
        ObservableArrayList observableArrayList;
        int i2;
        int i3;
        int i4;
        int iF;
        long j6;
        HashMap map;
        SpannableString spannableString4;
        String str3;
        SpannableString spannableString5;
        SpannableString spannableString6;
        int i5;
        ObservableInt observableInt;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        ObservableInt observableInt2;
        ObservableField observableField3;
        ObservableField observableField4;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.dash.itemdetail.a aVar = this.D;
        long j7 = 3104;
        if ((4095 & j2) != 0) {
            if ((j2 & 3073) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt3 = aVar != null ? aVar.f40816f : null;
                R(0, observableInt3);
                if (observableInt3 != null) {
                    i4 = observableInt3.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 3074) == 0) {
                spannableString4 = null;
            } else {
                ObservableField observableField5 = aVar != null ? aVar.f40814d : null;
                R(1, observableField5);
                if (observableField5 != null) {
                    spannableString4 = (SpannableString) observableField5.e();
                } else {
                    spannableString4 = null;
                }
            }
            if ((j2 & 3076) != 0) {
                j3 = 3840;
                ObservableField observableField6 = aVar != null ? aVar.f40821k : null;
                R(2, observableField6);
                if (observableField6 != null) {
                    str3 = (String) observableField6.e();
                }
                if ((j2 & 3080) != 0) {
                    if (aVar != null) {
                        observableField4 = aVar.f40815e;
                    } else {
                        observableField4 = null;
                    }
                    j4 = 3200;
                    R(3, observableField4);
                    if (observableField4 != null) {
                        spannableString5 = (SpannableString) observableField4.e();
                    }
                    if ((j2 & 3088) == 0) {
                        spannableString6 = null;
                    } else {
                        if (aVar != null) {
                            observableField3 = aVar.f40818h;
                        } else {
                            observableField3 = null;
                        }
                        R(4, observableField3);
                        if (observableField3 != null) {
                            spannableString6 = (SpannableString) observableField3.e();
                        } else {
                            spannableString6 = null;
                        }
                    }
                    if ((j2 & 3104) != 0) {
                        if (aVar != null) {
                            observableInt2 = aVar.f40820j;
                        } else {
                            observableInt2 = null;
                        }
                        j5 = 3136;
                        R(5, observableInt2);
                        i5 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j2 & j5) == 0) {
                            str2 = null;
                        } else {
                            if (aVar != null) {
                                observableField2 = aVar.f40819i;
                            } else {
                                observableField2 = null;
                            }
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str2 = (String) observableField2.e();
                            } else {
                                str2 = null;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (aVar != null) {
                                observableArrayList = aVar.f40817g;
                            } else {
                                observableArrayList = null;
                            }
                            T(7, observableArrayList);
                        } else {
                            observableArrayList = null;
                        }
                        if ((j2 & j3) != 0) {
                            if (aVar != null) {
                                observableField = aVar.f40822l;
                                observableInt = aVar.f40823m;
                            } else {
                                observableInt = null;
                                observableField = null;
                            }
                            R(8, observableField);
                            R(9, observableInt);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            if (observableInt != null) {
                                i2 = observableInt.b;
                            } else {
                                i2 = 0;
                            }
                            iF = androidx.databinding.z.F(num);
                            String str4 = str3;
                            spannableString = spannableString4;
                            i3 = i5;
                            spannableString3 = spannableString6;
                            spannableString2 = spannableString5;
                            str = str4;
                        } else {
                            String str5 = str3;
                            spannableString = spannableString4;
                            i3 = i5;
                            spannableString3 = spannableString6;
                            spannableString2 = spannableString5;
                            str = str5;
                            i2 = 0;
                        }
                        j6 = j2 & 2048;
                        map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40772h.getF87262a() : null;
                        if ((j2 & j7) != 0) {
                            kotlin.jvm.internal.m.d(this.w, i3);
                        }
                        if ((j2 & 3073) != 0) {
                            kotlin.jvm.internal.m.d(this.y, i4);
                        }
                        if ((j2 & 3088) != 0) {
                            this.E.setText(spannableString3);
                        }
                        if ((j2 & j5) != 0) {
                            this.F.setText(str2);
                        }
                        if (j6 != 0) {
                            androidx.camera.core.impl.utils.executor.i.W(this.z, map);
                            androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
                        }
                        if ((j2 & j4) != 0) {
                            androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
                        }
                        if ((j2 & 3076) != 0) {
                            com.bumptech.glide.d.y0(this.A, str);
                        }
                        if ((j2 & j3) != 0) {
                            androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                        }
                        if ((j2 & 3074) != 0) {
                            com.bumptech.glide.d.y0(this.B, spannableString);
                        }
                        if ((j2 & 3080) != 0) {
                            com.bumptech.glide.d.y0(this.C, spannableString2);
                        }
                    }
                    j5 = 3136;
                    if ((j2 & j5) == 0) {
                        str2 = null;
                    } else {
                        if (aVar != null) {
                            observableField2 = aVar.f40819i;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str2 = (String) observableField2.e();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (aVar != null) {
                            observableArrayList = aVar.f40817g;
                        } else {
                            observableArrayList = null;
                        }
                        T(7, observableArrayList);
                    } else {
                        observableArrayList = null;
                    }
                    if ((j2 & j3) != 0) {
                        if (aVar != null) {
                            observableField = aVar.f40822l;
                            observableInt = aVar.f40823m;
                        } else {
                            observableInt = null;
                            observableField = null;
                        }
                        R(8, observableField);
                        R(9, observableInt);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                        iF = androidx.databinding.z.F(num);
                        String str6 = str3;
                        spannableString = spannableString4;
                        i3 = i5;
                        spannableString3 = spannableString6;
                        spannableString2 = spannableString5;
                        str = str6;
                    } else {
                        String str7 = str3;
                        spannableString = spannableString4;
                        i3 = i5;
                        spannableString3 = spannableString6;
                        spannableString2 = spannableString5;
                        str = str7;
                        i2 = 0;
                    }
                    j6 = j2 & 2048;
                    map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40772h.getF87262a() : null;
                    if ((j2 & j7) != 0) {
                        kotlin.jvm.internal.m.d(this.w, i3);
                    }
                    if ((j2 & 3073) != 0) {
                        kotlin.jvm.internal.m.d(this.y, i4);
                    }
                    if ((j2 & 3088) != 0) {
                        this.E.setText(spannableString3);
                    }
                    if ((j2 & j5) != 0) {
                        this.F.setText(str2);
                    }
                    if (j6 != 0) {
                        androidx.camera.core.impl.utils.executor.i.W(this.z, map);
                        androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
                    }
                    if ((j2 & j4) != 0) {
                        androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
                    }
                    if ((j2 & 3076) != 0) {
                        com.bumptech.glide.d.y0(this.A, str);
                    }
                    if ((j2 & j3) != 0) {
                        androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                    }
                    if ((j2 & 3074) != 0) {
                        com.bumptech.glide.d.y0(this.B, spannableString);
                    }
                    if ((j2 & 3080) != 0) {
                        com.bumptech.glide.d.y0(this.C, spannableString2);
                    }
                }
                j4 = 3200;
                spannableString5 = null;
                if ((j2 & 3088) == 0) {
                    spannableString6 = null;
                } else {
                    if (aVar != null) {
                        observableField3 = aVar.f40818h;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        spannableString6 = (SpannableString) observableField3.e();
                    } else {
                        spannableString6 = null;
                    }
                }
                if ((j2 & 3104) != 0) {
                    if (aVar != null) {
                        observableInt2 = aVar.f40820j;
                    } else {
                        observableInt2 = null;
                    }
                    j5 = 3136;
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j5) == 0) {
                        str2 = null;
                    } else {
                        if (aVar != null) {
                            observableField2 = aVar.f40819i;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str2 = (String) observableField2.e();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (aVar != null) {
                            observableArrayList = aVar.f40817g;
                        } else {
                            observableArrayList = null;
                        }
                        T(7, observableArrayList);
                    } else {
                        observableArrayList = null;
                    }
                    if ((j2 & j3) != 0) {
                        if (aVar != null) {
                            observableField = aVar.f40822l;
                            observableInt = aVar.f40823m;
                        } else {
                            observableInt = null;
                            observableField = null;
                        }
                        R(8, observableField);
                        R(9, observableInt);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                        iF = androidx.databinding.z.F(num);
                        String str8 = str3;
                        spannableString = spannableString4;
                        i3 = i5;
                        spannableString3 = spannableString6;
                        spannableString2 = spannableString5;
                        str = str8;
                    } else {
                        String str9 = str3;
                        spannableString = spannableString4;
                        i3 = i5;
                        spannableString3 = spannableString6;
                        spannableString2 = spannableString5;
                        str = str9;
                        i2 = 0;
                    }
                    j6 = j2 & 2048;
                    map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40772h.getF87262a() : null;
                    if ((j2 & j7) != 0) {
                        kotlin.jvm.internal.m.d(this.w, i3);
                    }
                    if ((j2 & 3073) != 0) {
                        kotlin.jvm.internal.m.d(this.y, i4);
                    }
                    if ((j2 & 3088) != 0) {
                        this.E.setText(spannableString3);
                    }
                    if ((j2 & j5) != 0) {
                        this.F.setText(str2);
                    }
                    if (j6 != 0) {
                        androidx.camera.core.impl.utils.executor.i.W(this.z, map);
                        androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
                    }
                    if ((j2 & j4) != 0) {
                        androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
                    }
                    if ((j2 & 3076) != 0) {
                        com.bumptech.glide.d.y0(this.A, str);
                    }
                    if ((j2 & j3) != 0) {
                        androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                    }
                    if ((j2 & 3074) != 0) {
                        com.bumptech.glide.d.y0(this.B, spannableString);
                    }
                    if ((j2 & 3080) != 0) {
                        com.bumptech.glide.d.y0(this.C, spannableString2);
                    }
                }
                j5 = 3136;
                if ((j2 & j5) == 0) {
                    str2 = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.f40819i;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableArrayList = aVar.f40817g;
                    } else {
                        observableArrayList = null;
                    }
                    T(7, observableArrayList);
                } else {
                    observableArrayList = null;
                }
                if ((j2 & j3) != 0) {
                    if (aVar != null) {
                        observableField = aVar.f40822l;
                        observableInt = aVar.f40823m;
                    } else {
                        observableInt = null;
                        observableField = null;
                    }
                    R(8, observableField);
                    R(9, observableInt);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                    iF = androidx.databinding.z.F(num);
                    String str10 = str3;
                    spannableString = spannableString4;
                    i3 = i5;
                    spannableString3 = spannableString6;
                    spannableString2 = spannableString5;
                    str = str10;
                } else {
                    String str11 = str3;
                    spannableString = spannableString4;
                    i3 = i5;
                    spannableString3 = spannableString6;
                    spannableString2 = spannableString5;
                    str = str11;
                    i2 = 0;
                }
                j6 = j2 & 2048;
                map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40772h.getF87262a() : null;
                if ((j2 & j7) != 0) {
                    kotlin.jvm.internal.m.d(this.w, i3);
                }
                if ((j2 & 3073) != 0) {
                    kotlin.jvm.internal.m.d(this.y, i4);
                }
                if ((j2 & 3088) != 0) {
                    this.E.setText(spannableString3);
                }
                if ((j2 & j5) != 0) {
                    this.F.setText(str2);
                }
                if (j6 != 0) {
                    androidx.camera.core.impl.utils.executor.i.W(this.z, map);
                    androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
                }
                if ((j2 & j4) != 0) {
                    androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
                }
                if ((j2 & 3076) != 0) {
                    com.bumptech.glide.d.y0(this.A, str);
                }
                if ((j2 & j3) != 0) {
                    androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                }
                if ((j2 & 3074) != 0) {
                    com.bumptech.glide.d.y0(this.B, spannableString);
                }
                if ((j2 & 3080) != 0) {
                    com.bumptech.glide.d.y0(this.C, spannableString2);
                }
            }
            j3 = 3840;
            str3 = null;
            if ((j2 & 3080) != 0) {
                if (aVar != null) {
                    observableField4 = aVar.f40815e;
                } else {
                    observableField4 = null;
                }
                j4 = 3200;
                R(3, observableField4);
                if (observableField4 != null) {
                    spannableString5 = (SpannableString) observableField4.e();
                }
                if ((j2 & 3088) == 0) {
                    spannableString6 = null;
                } else {
                    if (aVar != null) {
                        observableField3 = aVar.f40818h;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        spannableString6 = (SpannableString) observableField3.e();
                    } else {
                        spannableString6 = null;
                    }
                }
                if ((j2 & 3104) != 0) {
                    if (aVar != null) {
                        observableInt2 = aVar.f40820j;
                    } else {
                        observableInt2 = null;
                    }
                    j5 = 3136;
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j5) == 0) {
                        str2 = null;
                    } else {
                        if (aVar != null) {
                            observableField2 = aVar.f40819i;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str2 = (String) observableField2.e();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (aVar != null) {
                            observableArrayList = aVar.f40817g;
                        } else {
                            observableArrayList = null;
                        }
                        T(7, observableArrayList);
                    } else {
                        observableArrayList = null;
                    }
                    if ((j2 & j3) != 0) {
                        if (aVar != null) {
                            observableField = aVar.f40822l;
                            observableInt = aVar.f40823m;
                        } else {
                            observableInt = null;
                            observableField = null;
                        }
                        R(8, observableField);
                        R(9, observableInt);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                        iF = androidx.databinding.z.F(num);
                        String str12 = str3;
                        spannableString = spannableString4;
                        i3 = i5;
                        spannableString3 = spannableString6;
                        spannableString2 = spannableString5;
                        str = str12;
                    } else {
                        String str13 = str3;
                        spannableString = spannableString4;
                        i3 = i5;
                        spannableString3 = spannableString6;
                        spannableString2 = spannableString5;
                        str = str13;
                        i2 = 0;
                    }
                    j6 = j2 & 2048;
                    map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40772h.getF87262a() : null;
                    if ((j2 & j7) != 0) {
                        kotlin.jvm.internal.m.d(this.w, i3);
                    }
                    if ((j2 & 3073) != 0) {
                        kotlin.jvm.internal.m.d(this.y, i4);
                    }
                    if ((j2 & 3088) != 0) {
                        this.E.setText(spannableString3);
                    }
                    if ((j2 & j5) != 0) {
                        this.F.setText(str2);
                    }
                    if (j6 != 0) {
                        androidx.camera.core.impl.utils.executor.i.W(this.z, map);
                        androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
                    }
                    if ((j2 & j4) != 0) {
                        androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
                    }
                    if ((j2 & 3076) != 0) {
                        com.bumptech.glide.d.y0(this.A, str);
                    }
                    if ((j2 & j3) != 0) {
                        androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                    }
                    if ((j2 & 3074) != 0) {
                        com.bumptech.glide.d.y0(this.B, spannableString);
                    }
                    if ((j2 & 3080) != 0) {
                        com.bumptech.glide.d.y0(this.C, spannableString2);
                    }
                }
                j5 = 3136;
                if ((j2 & j5) == 0) {
                    str2 = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.f40819i;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableArrayList = aVar.f40817g;
                    } else {
                        observableArrayList = null;
                    }
                    T(7, observableArrayList);
                } else {
                    observableArrayList = null;
                }
                if ((j2 & j3) != 0) {
                    if (aVar != null) {
                        observableField = aVar.f40822l;
                        observableInt = aVar.f40823m;
                    } else {
                        observableInt = null;
                        observableField = null;
                    }
                    R(8, observableField);
                    R(9, observableInt);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                    iF = androidx.databinding.z.F(num);
                    String str14 = str3;
                    spannableString = spannableString4;
                    i3 = i5;
                    spannableString3 = spannableString6;
                    spannableString2 = spannableString5;
                    str = str14;
                } else {
                    String str15 = str3;
                    spannableString = spannableString4;
                    i3 = i5;
                    spannableString3 = spannableString6;
                    spannableString2 = spannableString5;
                    str = str15;
                    i2 = 0;
                }
                j6 = j2 & 2048;
                map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40772h.getF87262a() : null;
                if ((j2 & j7) != 0) {
                    kotlin.jvm.internal.m.d(this.w, i3);
                }
                if ((j2 & 3073) != 0) {
                    kotlin.jvm.internal.m.d(this.y, i4);
                }
                if ((j2 & 3088) != 0) {
                    this.E.setText(spannableString3);
                }
                if ((j2 & j5) != 0) {
                    this.F.setText(str2);
                }
                if (j6 != 0) {
                    androidx.camera.core.impl.utils.executor.i.W(this.z, map);
                    androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
                }
                if ((j2 & j4) != 0) {
                    androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
                }
                if ((j2 & 3076) != 0) {
                    com.bumptech.glide.d.y0(this.A, str);
                }
                if ((j2 & j3) != 0) {
                    androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                }
                if ((j2 & 3074) != 0) {
                    com.bumptech.glide.d.y0(this.B, spannableString);
                }
                if ((j2 & 3080) != 0) {
                    com.bumptech.glide.d.y0(this.C, spannableString2);
                }
            }
            j4 = 3200;
            spannableString5 = null;
            if ((j2 & 3088) == 0) {
                spannableString6 = null;
            } else {
                if (aVar != null) {
                    observableField3 = aVar.f40818h;
                } else {
                    observableField3 = null;
                }
                R(4, observableField3);
                if (observableField3 != null) {
                    spannableString6 = (SpannableString) observableField3.e();
                } else {
                    spannableString6 = null;
                }
            }
            if ((j2 & 3104) != 0) {
                if (aVar != null) {
                    observableInt2 = aVar.f40820j;
                } else {
                    observableInt2 = null;
                }
                j5 = 3136;
                R(5, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j2 & j5) == 0) {
                    str2 = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.f40819i;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableArrayList = aVar.f40817g;
                    } else {
                        observableArrayList = null;
                    }
                    T(7, observableArrayList);
                } else {
                    observableArrayList = null;
                }
                if ((j2 & j3) != 0) {
                    if (aVar != null) {
                        observableField = aVar.f40822l;
                        observableInt = aVar.f40823m;
                    } else {
                        observableInt = null;
                        observableField = null;
                    }
                    R(8, observableField);
                    R(9, observableInt);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                    iF = androidx.databinding.z.F(num);
                    String str16 = str3;
                    spannableString = spannableString4;
                    i3 = i5;
                    spannableString3 = spannableString6;
                    spannableString2 = spannableString5;
                    str = str16;
                } else {
                    String str17 = str3;
                    spannableString = spannableString4;
                    i3 = i5;
                    spannableString3 = spannableString6;
                    spannableString2 = spannableString5;
                    str = str17;
                    i2 = 0;
                }
                j6 = j2 & 2048;
                map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40772h.getF87262a() : null;
                if ((j2 & j7) != 0) {
                    kotlin.jvm.internal.m.d(this.w, i3);
                }
                if ((j2 & 3073) != 0) {
                    kotlin.jvm.internal.m.d(this.y, i4);
                }
                if ((j2 & 3088) != 0) {
                    this.E.setText(spannableString3);
                }
                if ((j2 & j5) != 0) {
                    this.F.setText(str2);
                }
                if (j6 != 0) {
                    androidx.camera.core.impl.utils.executor.i.W(this.z, map);
                    androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
                }
                if ((j2 & j4) != 0) {
                    androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
                }
                if ((j2 & 3076) != 0) {
                    com.bumptech.glide.d.y0(this.A, str);
                }
                if ((j2 & j3) != 0) {
                    androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                }
                if ((j2 & 3074) != 0) {
                    com.bumptech.glide.d.y0(this.B, spannableString);
                }
                if ((j2 & 3080) != 0) {
                    com.bumptech.glide.d.y0(this.C, spannableString2);
                }
            }
            j5 = 3136;
            if ((j2 & j5) == 0) {
                str2 = null;
            } else {
                if (aVar != null) {
                    observableField2 = aVar.f40819i;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j4) != 0) {
                if (aVar != null) {
                    observableArrayList = aVar.f40817g;
                } else {
                    observableArrayList = null;
                }
                T(7, observableArrayList);
            } else {
                observableArrayList = null;
            }
            if ((j2 & j3) != 0) {
                if (aVar != null) {
                    observableField = aVar.f40822l;
                    observableInt = aVar.f40823m;
                } else {
                    observableInt = null;
                    observableField = null;
                }
                R(8, observableField);
                R(9, observableInt);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
                iF = androidx.databinding.z.F(num);
                String str18 = str3;
                spannableString = spannableString4;
                i3 = i5;
                spannableString3 = spannableString6;
                spannableString2 = spannableString5;
                str = str18;
            } else {
                String str19 = str3;
                spannableString = spannableString4;
                i3 = i5;
                spannableString3 = spannableString6;
                spannableString2 = spannableString5;
                str = str19;
                i2 = 0;
            }
            j6 = j2 & 2048;
            map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40772h.getF87262a() : null;
            if ((j2 & j7) != 0) {
                kotlin.jvm.internal.m.d(this.w, i3);
            }
            if ((j2 & 3073) != 0) {
                kotlin.jvm.internal.m.d(this.y, i4);
            }
            if ((j2 & 3088) != 0) {
                this.E.setText(spannableString3);
            }
            if ((j2 & j5) != 0) {
                this.F.setText(str2);
            }
            if (j6 != 0) {
                androidx.camera.core.impl.utils.executor.i.W(this.z, map);
                androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
            }
            if ((j2 & j4) != 0) {
                androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
            }
            if ((j2 & 3076) != 0) {
                com.bumptech.glide.d.y0(this.A, str);
            }
            if ((j2 & j3) != 0) {
                androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
            }
            if ((j2 & 3074) != 0) {
                com.bumptech.glide.d.y0(this.B, spannableString);
            }
            if ((j2 & 3080) != 0) {
                com.bumptech.glide.d.y0(this.C, spannableString2);
            }
        }
        j7 = 3104;
        j3 = 3840;
        j4 = 3200;
        j5 = 3136;
        spannableString = null;
        str = null;
        spannableString2 = null;
        spannableString3 = null;
        str2 = null;
        observableArrayList = null;
        i2 = 0;
        i3 = 0;
        i4 = 0;
        iF = 0;
        j6 = j2 & 2048;
        map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40772h.getF87262a() : null;
        if ((j2 & j7) != 0) {
            kotlin.jvm.internal.m.d(this.w, i3);
        }
        if ((j2 & 3073) != 0) {
            kotlin.jvm.internal.m.d(this.y, i4);
        }
        if ((j2 & 3088) != 0) {
            this.E.setText(spannableString3);
        }
        if ((j2 & j5) != 0) {
            this.F.setText(str2);
        }
        if (j6 != 0) {
            androidx.camera.core.impl.utils.executor.i.W(this.z, map);
            androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
        }
        if ((j2 & j4) != 0) {
            androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
        }
        if ((j2 & 3076) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
        if ((j2 & j3) != 0) {
            androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
        }
        if ((j2 & 3074) != 0) {
            com.bumptech.glide.d.y0(this.B, spannableString);
        }
        if ((j2 & 3080) != 0) {
            com.bumptech.glide.d.y0(this.C, spannableString2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 2048L;
        }
        C();
    }
}
