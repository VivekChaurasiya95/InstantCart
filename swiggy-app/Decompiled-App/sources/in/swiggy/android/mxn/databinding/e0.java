package in.swiggy.android.mxn.databinding;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final ShapeableImageView A;
    public in.swiggy.android.mxn.grid.nativemxn.u B;
    public long C;
    public final AppCompatTextView w;
    public final LinearLayout x;
    public final ShapeableImageView y;
    public final ShapeableImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.footer_cta_image1, 5);
        sparseIntArray.put(in.swiggy.android.mxn.k.footer_cta_image2, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, D);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[3];
        ShapeableImageView shapeableImageView2 = (ShapeableImageView) objArrX[2];
        ShapeableImageView shapeableImageView3 = (ShapeableImageView) objArrX[1];
        this.w = appCompatTextView;
        this.x = linearLayout;
        this.y = shapeableImageView;
        this.z = shapeableImageView2;
        this.A = shapeableImageView3;
        this.C = -1L;
        appCompatTextView.setTag(null);
        linearLayout.setTag(null);
        shapeableImageView.setTag(null);
        shapeableImageView2.setTag(null);
        shapeableImageView3.setTag(null);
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
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4096;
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
        this.B = (in.swiggy.android.mxn.grid.nativemxn.u) obj;
        synchronized (this) {
            this.C |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0144  */
    /* JADX WARN: Code duplicated, block: B:101:0x0147  */
    /* JADX WARN: Code duplicated, block: B:104:0x014f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0156  */
    /* JADX WARN: Code duplicated, block: B:108:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x015f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0164  */
    /* JADX WARN: Code duplicated, block: B:114:0x016d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0174  */
    /* JADX WARN: Code duplicated, block: B:117:0x017a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0186  */
    /* JADX WARN: Code duplicated, block: B:123:0x018b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0194  */
    /* JADX WARN: Code duplicated, block: B:127:0x019b  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:138:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0095  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:78:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0104  */
    /* JADX WARN: Code duplicated, block: B:80:0x0107  */
    /* JADX WARN: Code duplicated, block: B:83:0x010e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0115  */
    /* JADX WARN: Code duplicated, block: B:87:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x011e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x012b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0132  */
    /* JADX WARN: Code duplicated, block: B:96:0x0138  */
    /* JADX WARN: Code duplicated, block: B:99:0x0142 A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        long j3;
        long j4;
        long j5;
        long j6;
        int iF;
        int iF2;
        int iF3;
        int iF4;
        String str;
        String str2;
        String str3;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        String str4;
        String str5;
        String str6;
        Integer numValueOf;
        Integer numValueOf2;
        ObservableField observableField;
        ObservableField observableField2;
        Integer num;
        ObservableField observableField3;
        Integer num2;
        ObservableField observableField4;
        ObservableField observableField5;
        Integer num3;
        ObservableField observableField6;
        ObservableField observableField7;
        ObservableField observableField8;
        ObservableField observableField9;
        Integer num4;
        ObservableField observableField10;
        ObservableField observableField11;
        ObservableField observableField12;
        ObservableField observableField13;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mxn.grid.nativemxn.u uVar = this.B;
        long j7 = 24704;
        if ((32767 & j2) != 0) {
            in.swiggy.android.mxn.usecase.a aVar = uVar != null ? (in.swiggy.android.mxn.usecase.a) uVar.D3.getF87262a() : null;
            if ((j2 & 25601) != 0) {
                if (aVar != null) {
                    observableField13 = aVar.f60081k;
                    observableField12 = aVar.f60082l;
                } else {
                    observableField12 = null;
                    observableField13 = null;
                }
                R(0, observableField13);
                i2 = 0;
                R(10, observableField12);
                str2 = observableField13 != null ? (String) observableField13.e() : null;
                str3 = observableField12 != null ? (String) observableField12.e() : null;
                if ((j2 & 24578) != 0) {
                    if (aVar != null) {
                        observableField11 = aVar.f60077g;
                    } else {
                        observableField11 = null;
                    }
                    j3 = 28672;
                    R(1, observableField11);
                    bool = observableField11 != null ? (Boolean) observableField11.e() : null;
                    if ((j2 & 24580) == 0) {
                        bool2 = null;
                    } else {
                        if (aVar != null) {
                            observableField10 = aVar.f60076f;
                        } else {
                            observableField10 = null;
                        }
                        R(2, observableField10);
                        if (observableField10 != null) {
                            bool2 = (Boolean) observableField10.e();
                        } else {
                            bool2 = null;
                        }
                    }
                    if ((j2 & 24584) != 0) {
                        if (aVar != null) {
                            observableField9 = aVar.o;
                        } else {
                            observableField9 = null;
                        }
                        j4 = 26624;
                        R(3, observableField9);
                        if (observableField9 != null) {
                            num4 = (Integer) observableField9.e();
                        } else {
                            num4 = null;
                        }
                        iF2 = androidx.databinding.z.F(num4);
                    } else {
                        j4 = 26624;
                        iF2 = i2;
                    }
                    if ((j2 & 24592) == 0) {
                        bool3 = null;
                    } else {
                        if (aVar != null) {
                            observableField8 = aVar.f60078h;
                        } else {
                            observableField8 = null;
                        }
                        R(4, observableField8);
                        if (observableField8 != null) {
                            bool3 = (Boolean) observableField8.e();
                        } else {
                            bool3 = null;
                        }
                    }
                    if ((j2 & 24608) != 0) {
                        if (aVar != null) {
                            observableField7 = aVar.f60073c;
                        } else {
                            observableField7 = null;
                        }
                        j5 = 25088;
                        R(5, observableField7);
                        str4 = observableField7 != null ? (String) observableField7.e() : null;
                        if ((j2 & 24640) == 0) {
                            str5 = null;
                        } else {
                            if (aVar != null) {
                                observableField6 = aVar.f60075e;
                            } else {
                                observableField6 = null;
                            }
                            R(6, observableField6);
                            if (observableField6 != null) {
                                str5 = (String) observableField6.e();
                            } else {
                                str5 = null;
                            }
                        }
                        if ((j2 & 24704) != 0) {
                            if (aVar != null) {
                                observableField5 = aVar.f60083m;
                            } else {
                                observableField5 = null;
                            }
                            j6 = 24832;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                num3 = (Integer) observableField5.e();
                            } else {
                                num3 = null;
                            }
                            iF3 = androidx.databinding.z.F(num3);
                        } else {
                            j6 = 24832;
                            iF3 = i2;
                        }
                        if ((j2 & j6) == 0) {
                            str6 = null;
                        } else {
                            if (aVar != null) {
                                observableField4 = aVar.f60074d;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                str6 = (String) observableField4.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & j5) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.p;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                num2 = (Integer) observableField3.e();
                            } else {
                                num2 = null;
                            }
                            iF4 = androidx.databinding.z.F(num2);
                        } else {
                            iF4 = i2;
                        }
                        if ((j2 & j4) != 0) {
                            if (aVar != null) {
                                observableField2 = aVar.n;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                num = (Integer) observableField2.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = i2;
                        }
                        if ((j2 & j3) == 0) {
                            str = null;
                        } else {
                            if (aVar != null) {
                                observableField = aVar.f60079i;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                            } else {
                                str = null;
                            }
                        }
                    } else {
                        j5 = 25088;
                    }
                    if ((j2 & 24640) == 0) {
                        str5 = null;
                    } else {
                        if (aVar != null) {
                            observableField6 = aVar.f60075e;
                        } else {
                            observableField6 = null;
                        }
                        R(6, observableField6);
                        if (observableField6 != null) {
                            str5 = (String) observableField6.e();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j2 & 24704) != 0) {
                        if (aVar != null) {
                            observableField5 = aVar.f60083m;
                        } else {
                            observableField5 = null;
                        }
                        j6 = 24832;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            num3 = (Integer) observableField5.e();
                        } else {
                            num3 = null;
                        }
                        iF3 = androidx.databinding.z.F(num3);
                    } else {
                        j6 = 24832;
                        iF3 = i2;
                    }
                    if ((j2 & j6) == 0) {
                        str6 = null;
                    } else {
                        if (aVar != null) {
                            observableField4 = aVar.f60074d;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            str6 = (String) observableField4.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.p;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF4 = androidx.databinding.z.F(num2);
                    } else {
                        iF4 = i2;
                    }
                    if ((j2 & j4) != 0) {
                        if (aVar != null) {
                            observableField2 = aVar.n;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = i2;
                    }
                    if ((j2 & j3) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f60079i;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j3 = 28672;
                }
                if ((j2 & 24580) == 0) {
                    bool2 = null;
                } else {
                    if (aVar != null) {
                        observableField10 = aVar.f60076f;
                    } else {
                        observableField10 = null;
                    }
                    R(2, observableField10);
                    if (observableField10 != null) {
                        bool2 = (Boolean) observableField10.e();
                    } else {
                        bool2 = null;
                    }
                }
                if ((j2 & 24584) != 0) {
                    if (aVar != null) {
                        observableField9 = aVar.o;
                    } else {
                        observableField9 = null;
                    }
                    j4 = 26624;
                    R(3, observableField9);
                    if (observableField9 != null) {
                        num4 = (Integer) observableField9.e();
                    } else {
                        num4 = null;
                    }
                    iF2 = androidx.databinding.z.F(num4);
                } else {
                    j4 = 26624;
                    iF2 = i2;
                }
                if ((j2 & 24592) == 0) {
                    bool3 = null;
                } else {
                    if (aVar != null) {
                        observableField8 = aVar.f60078h;
                    } else {
                        observableField8 = null;
                    }
                    R(4, observableField8);
                    if (observableField8 != null) {
                        bool3 = (Boolean) observableField8.e();
                    } else {
                        bool3 = null;
                    }
                }
                if ((j2 & 24608) != 0) {
                    if (aVar != null) {
                        observableField7 = aVar.f60073c;
                    } else {
                        observableField7 = null;
                    }
                    j5 = 25088;
                    R(5, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 24640) == 0) {
                        str5 = null;
                    } else {
                        if (aVar != null) {
                            observableField6 = aVar.f60075e;
                        } else {
                            observableField6 = null;
                        }
                        R(6, observableField6);
                        if (observableField6 != null) {
                            str5 = (String) observableField6.e();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j2 & 24704) != 0) {
                        if (aVar != null) {
                            observableField5 = aVar.f60083m;
                        } else {
                            observableField5 = null;
                        }
                        j6 = 24832;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            num3 = (Integer) observableField5.e();
                        } else {
                            num3 = null;
                        }
                        iF3 = androidx.databinding.z.F(num3);
                    } else {
                        j6 = 24832;
                        iF3 = i2;
                    }
                    if ((j2 & j6) == 0) {
                        str6 = null;
                    } else {
                        if (aVar != null) {
                            observableField4 = aVar.f60074d;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            str6 = (String) observableField4.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.p;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF4 = androidx.databinding.z.F(num2);
                    } else {
                        iF4 = i2;
                    }
                    if ((j2 & j4) != 0) {
                        if (aVar != null) {
                            observableField2 = aVar.n;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = i2;
                    }
                    if ((j2 & j3) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f60079i;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j5 = 25088;
                }
                if ((j2 & 24640) == 0) {
                    str5 = null;
                } else {
                    if (aVar != null) {
                        observableField6 = aVar.f60075e;
                    } else {
                        observableField6 = null;
                    }
                    R(6, observableField6);
                    if (observableField6 != null) {
                        str5 = (String) observableField6.e();
                    } else {
                        str5 = null;
                    }
                }
                if ((j2 & 24704) != 0) {
                    if (aVar != null) {
                        observableField5 = aVar.f60083m;
                    } else {
                        observableField5 = null;
                    }
                    j6 = 24832;
                    R(7, observableField5);
                    if (observableField5 != null) {
                        num3 = (Integer) observableField5.e();
                    } else {
                        num3 = null;
                    }
                    iF3 = androidx.databinding.z.F(num3);
                } else {
                    j6 = 24832;
                    iF3 = i2;
                }
                if ((j2 & j6) == 0) {
                    str6 = null;
                } else {
                    if (aVar != null) {
                        observableField4 = aVar.f60074d;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.p;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF4 = androidx.databinding.z.F(num2);
                } else {
                    iF4 = i2;
                }
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.n;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = i2;
                }
                if ((j2 & j3) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f60079i;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                i2 = 0;
                str2 = null;
            }
            if ((j2 & 24578) != 0) {
                if (aVar != null) {
                    observableField11 = aVar.f60077g;
                } else {
                    observableField11 = null;
                }
                j3 = 28672;
                R(1, observableField11);
                if (observableField11 != null) {
                }
                if ((j2 & 24580) == 0) {
                    bool2 = null;
                } else {
                    if (aVar != null) {
                        observableField10 = aVar.f60076f;
                    } else {
                        observableField10 = null;
                    }
                    R(2, observableField10);
                    if (observableField10 != null) {
                        bool2 = (Boolean) observableField10.e();
                    } else {
                        bool2 = null;
                    }
                }
                if ((j2 & 24584) != 0) {
                    if (aVar != null) {
                        observableField9 = aVar.o;
                    } else {
                        observableField9 = null;
                    }
                    j4 = 26624;
                    R(3, observableField9);
                    if (observableField9 != null) {
                        num4 = (Integer) observableField9.e();
                    } else {
                        num4 = null;
                    }
                    iF2 = androidx.databinding.z.F(num4);
                } else {
                    j4 = 26624;
                    iF2 = i2;
                }
                if ((j2 & 24592) == 0) {
                    bool3 = null;
                } else {
                    if (aVar != null) {
                        observableField8 = aVar.f60078h;
                    } else {
                        observableField8 = null;
                    }
                    R(4, observableField8);
                    if (observableField8 != null) {
                        bool3 = (Boolean) observableField8.e();
                    } else {
                        bool3 = null;
                    }
                }
                if ((j2 & 24608) != 0) {
                    if (aVar != null) {
                        observableField7 = aVar.f60073c;
                    } else {
                        observableField7 = null;
                    }
                    j5 = 25088;
                    R(5, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 24640) == 0) {
                        str5 = null;
                    } else {
                        if (aVar != null) {
                            observableField6 = aVar.f60075e;
                        } else {
                            observableField6 = null;
                        }
                        R(6, observableField6);
                        if (observableField6 != null) {
                            str5 = (String) observableField6.e();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j2 & 24704) != 0) {
                        if (aVar != null) {
                            observableField5 = aVar.f60083m;
                        } else {
                            observableField5 = null;
                        }
                        j6 = 24832;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            num3 = (Integer) observableField5.e();
                        } else {
                            num3 = null;
                        }
                        iF3 = androidx.databinding.z.F(num3);
                    } else {
                        j6 = 24832;
                        iF3 = i2;
                    }
                    if ((j2 & j6) == 0) {
                        str6 = null;
                    } else {
                        if (aVar != null) {
                            observableField4 = aVar.f60074d;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            str6 = (String) observableField4.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.p;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF4 = androidx.databinding.z.F(num2);
                    } else {
                        iF4 = i2;
                    }
                    if ((j2 & j4) != 0) {
                        if (aVar != null) {
                            observableField2 = aVar.n;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = i2;
                    }
                    if ((j2 & j3) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f60079i;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j5 = 25088;
                }
                if ((j2 & 24640) == 0) {
                    str5 = null;
                } else {
                    if (aVar != null) {
                        observableField6 = aVar.f60075e;
                    } else {
                        observableField6 = null;
                    }
                    R(6, observableField6);
                    if (observableField6 != null) {
                        str5 = (String) observableField6.e();
                    } else {
                        str5 = null;
                    }
                }
                if ((j2 & 24704) != 0) {
                    if (aVar != null) {
                        observableField5 = aVar.f60083m;
                    } else {
                        observableField5 = null;
                    }
                    j6 = 24832;
                    R(7, observableField5);
                    if (observableField5 != null) {
                        num3 = (Integer) observableField5.e();
                    } else {
                        num3 = null;
                    }
                    iF3 = androidx.databinding.z.F(num3);
                } else {
                    j6 = 24832;
                    iF3 = i2;
                }
                if ((j2 & j6) == 0) {
                    str6 = null;
                } else {
                    if (aVar != null) {
                        observableField4 = aVar.f60074d;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.p;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF4 = androidx.databinding.z.F(num2);
                } else {
                    iF4 = i2;
                }
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.n;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = i2;
                }
                if ((j2 & j3) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f60079i;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j3 = 28672;
            }
            if ((j2 & 24580) == 0) {
                bool2 = null;
            } else {
                if (aVar != null) {
                    observableField10 = aVar.f60076f;
                } else {
                    observableField10 = null;
                }
                R(2, observableField10);
                if (observableField10 != null) {
                    bool2 = (Boolean) observableField10.e();
                } else {
                    bool2 = null;
                }
            }
            if ((j2 & 24584) != 0) {
                if (aVar != null) {
                    observableField9 = aVar.o;
                } else {
                    observableField9 = null;
                }
                j4 = 26624;
                R(3, observableField9);
                if (observableField9 != null) {
                    num4 = (Integer) observableField9.e();
                } else {
                    num4 = null;
                }
                iF2 = androidx.databinding.z.F(num4);
            } else {
                j4 = 26624;
                iF2 = i2;
            }
            if ((j2 & 24592) == 0) {
                bool3 = null;
            } else {
                if (aVar != null) {
                    observableField8 = aVar.f60078h;
                } else {
                    observableField8 = null;
                }
                R(4, observableField8);
                if (observableField8 != null) {
                    bool3 = (Boolean) observableField8.e();
                } else {
                    bool3 = null;
                }
            }
            if ((j2 & 24608) != 0) {
                if (aVar != null) {
                    observableField7 = aVar.f60073c;
                } else {
                    observableField7 = null;
                }
                j5 = 25088;
                R(5, observableField7);
                if (observableField7 != null) {
                }
                if ((j2 & 24640) == 0) {
                    str5 = null;
                } else {
                    if (aVar != null) {
                        observableField6 = aVar.f60075e;
                    } else {
                        observableField6 = null;
                    }
                    R(6, observableField6);
                    if (observableField6 != null) {
                        str5 = (String) observableField6.e();
                    } else {
                        str5 = null;
                    }
                }
                if ((j2 & 24704) != 0) {
                    if (aVar != null) {
                        observableField5 = aVar.f60083m;
                    } else {
                        observableField5 = null;
                    }
                    j6 = 24832;
                    R(7, observableField5);
                    if (observableField5 != null) {
                        num3 = (Integer) observableField5.e();
                    } else {
                        num3 = null;
                    }
                    iF3 = androidx.databinding.z.F(num3);
                } else {
                    j6 = 24832;
                    iF3 = i2;
                }
                if ((j2 & j6) == 0) {
                    str6 = null;
                } else {
                    if (aVar != null) {
                        observableField4 = aVar.f60074d;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.p;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF4 = androidx.databinding.z.F(num2);
                } else {
                    iF4 = i2;
                }
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.n;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = i2;
                }
                if ((j2 & j3) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f60079i;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j5 = 25088;
            }
            if ((j2 & 24640) == 0) {
                str5 = null;
            } else {
                if (aVar != null) {
                    observableField6 = aVar.f60075e;
                } else {
                    observableField6 = null;
                }
                R(6, observableField6);
                if (observableField6 != null) {
                    str5 = (String) observableField6.e();
                } else {
                    str5 = null;
                }
            }
            if ((j2 & 24704) != 0) {
                if (aVar != null) {
                    observableField5 = aVar.f60083m;
                } else {
                    observableField5 = null;
                }
                j6 = 24832;
                R(7, observableField5);
                if (observableField5 != null) {
                    num3 = (Integer) observableField5.e();
                } else {
                    num3 = null;
                }
                iF3 = androidx.databinding.z.F(num3);
            } else {
                j6 = 24832;
                iF3 = i2;
            }
            if ((j2 & j6) == 0) {
                str6 = null;
            } else {
                if (aVar != null) {
                    observableField4 = aVar.f60074d;
                } else {
                    observableField4 = null;
                }
                R(8, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (aVar != null) {
                    observableField3 = aVar.p;
                } else {
                    observableField3 = null;
                }
                R(9, observableField3);
                if (observableField3 != null) {
                    num2 = (Integer) observableField3.e();
                } else {
                    num2 = null;
                }
                iF4 = androidx.databinding.z.F(num2);
            } else {
                iF4 = i2;
            }
            if ((j2 & j4) != 0) {
                if (aVar != null) {
                    observableField2 = aVar.n;
                } else {
                    observableField2 = null;
                }
                R(11, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = i2;
            }
            if ((j2 & j3) == 0) {
                str = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.f60079i;
                } else {
                    observableField = null;
                }
                R(12, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
        } else {
            j2 = j2;
            i2 = 0;
            j7 = 24704;
            j3 = 28672;
            j4 = 26624;
            j5 = 25088;
            j6 = 24832;
            iF = 0;
            iF2 = 0;
            iF3 = 0;
            iF4 = 0;
            str = null;
            str2 = null;
            str3 = null;
            bool = null;
            bool2 = null;
            bool3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & 24584) != 0) {
            kotlin.jvm.internal.m.i0(this.x, iF2);
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.f0(this.x, iF4);
        }
        if ((j2 & j7) != 0) {
            kotlin.jvm.internal.m.j0(this.x, iF3);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.e0(this.x, iF);
        }
        if ((j2 & 25601) != 0) {
            LinearLayout linearLayout = this.x;
            int i3 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            linearLayout.getClass();
            if ((str2 != null && str2.length() != 0) || (str3 != null && str3.length() != 0)) {
                if (str2 == null || str2.length() == 0) {
                    numValueOf = null;
                } else {
                    try {
                        numValueOf = Integer.valueOf(Color.parseColor(str2));
                    } catch (Exception unused) {
                        numValueOf = null;
                    }
                }
                if (str3 == null || str3.length() == 0) {
                    numValueOf2 = null;
                } else {
                    try {
                        numValueOf2 = Integer.valueOf(Color.parseColor(str3));
                    } catch (Exception unused2) {
                        numValueOf2 = null;
                    }
                }
                if (numValueOf2 != null) {
                    float f2 = linearLayout.getResources().getDisplayMetrics().density;
                    Drawable background = linearLayout.getBackground();
                    GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                    Drawable drawableMutate = gradientDrawable != null ? gradientDrawable.mutate() : null;
                    GradientDrawable gradientDrawableD = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
                    if (gradientDrawableD == null) {
                        gradientDrawableD = com.swiggy.assure.v1.x0.d(i2);
                        gradientDrawableD.setCornerRadius(12.0f * f2);
                    }
                    gradientDrawableD.setColor(numValueOf != null ? numValueOf.intValue() : -1);
                    gradientDrawableD.setStroke(kotlin.math.c.b(f2), numValueOf2.intValue());
                    if (linearLayout.getBackground() != gradientDrawableD) {
                        linearLayout.setBackground(gradientDrawableD);
                    }
                } else if (numValueOf != null) {
                    linearLayout.setBackgroundTintList(ColorStateList.valueOf(numValueOf.intValue()));
                }
            }
        }
        if ((j2 & 24580) != 0) {
            kotlin.jvm.internal.m.e(this.y, bool2);
        }
        if ((j2 & 24608) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.y, str4, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 24578) != 0) {
            kotlin.jvm.internal.m.e(this.z, bool);
        }
        if ((j2 & j6) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.z, str6, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 24592) != 0) {
            kotlin.jvm.internal.m.e(this.A, bool3);
        }
        if ((j2 & 24640) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.A, str5, BucketKey$BucketKeyValue.AGGRESSIVE);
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
            this.C = 16384L;
        }
        C();
    }
}
