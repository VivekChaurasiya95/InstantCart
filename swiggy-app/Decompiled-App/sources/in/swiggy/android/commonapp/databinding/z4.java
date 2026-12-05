package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.categoryTab.TopNavigationTabBarV2;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import java.util.List;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class z4 extends androidx.databinding.z {
    public final ConstraintLayout A;
    public in.swiggy.android.discovery.category.h B;
    public long C;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final TopNavigationTabBarV2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        TopNavigationTabBarV2 topNavigationTabBarV2 = (TopNavigationTabBarV2) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.z = topNavigationTabBarV2;
        this.A = constraintLayout;
        this.C = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        topNavigationTabBarV2.setTag(null);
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
        if (226 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.discovery.category.h) obj;
        synchronized (this) {
            this.C |= 4096;
        }
        c(226);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0139  */
    /* JADX WARN: Code duplicated, block: B:101:0x013c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144  */
    /* JADX WARN: Code duplicated, block: B:105:0x014b  */
    /* JADX WARN: Code duplicated, block: B:107:0x014e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0150  */
    /* JADX WARN: Code duplicated, block: B:110:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0155  */
    /* JADX WARN: Code duplicated, block: B:113:0x015f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0164  */
    /* JADX WARN: Code duplicated, block: B:117:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x016f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0174  */
    /* JADX WARN: Code duplicated, block: B:123:0x017d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0182  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x0104  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x010d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0112  */
    /* JADX WARN: Code duplicated, block: B:91:0x011e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:96:0x012d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        BottomBarItemThemeConfig bottomBarItemThemeConfig;
        String str;
        Drawable drawable;
        boolean z;
        String str2;
        Drawable drawable2;
        List list;
        String str3;
        int i3;
        boolean z2;
        boolean z3;
        in.swiggy.android.commonsui.bindingadapters.i iVar;
        boolean z4;
        boolean z5;
        long j6;
        int i4;
        long j7;
        long j8;
        long j9;
        ObservableInt observableInt;
        MutableLiveData mutableLiveData;
        String str4;
        boolean z6;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField2;
        ObservableInt observableInt2;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.discovery.category.h hVar = this.B;
        if ((16383 & j2) != 0) {
            if ((j2 & 12289) == 0) {
                drawable = null;
            } else {
                ObservableField observableField4 = hVar != null ? hVar.p0 : null;
                R(0, observableField4);
                if (observableField4 != null) {
                    drawable = (Drawable) observableField4.e();
                } else {
                    drawable = null;
                }
            }
            if ((j2 & 12290) == 0) {
                str2 = null;
            } else {
                MutableLiveData mutableLiveData2 = hVar != null ? hVar.W : null;
                O(1, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    str2 = (String) mutableLiveData2.getValue();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 12292) != 0) {
                MutableLiveData mutableLiveData3 = hVar != null ? hVar.Y : null;
                j3 = 32768;
                O(2, mutableLiveData3);
                str = mutableLiveData3 != null ? (String) mutableLiveData3.getValue() : null;
                if ((j2 & 12296) == 0) {
                    drawable2 = null;
                } else {
                    if (hVar != null) {
                        observableField3 = hVar.c0;
                    } else {
                        observableField3 = null;
                    }
                    R(3, observableField3);
                    if (observableField3 != null) {
                        drawable2 = (Drawable) observableField3.e();
                    } else {
                        drawable2 = null;
                    }
                }
                if ((j2 & 12432) != 0) {
                    if (hVar != null) {
                        observableField2 = hVar.F;
                        j4 = 13568;
                        observableInt2 = hVar.w;
                    } else {
                        j4 = 13568;
                        observableField2 = null;
                        observableInt2 = null;
                    }
                    R(4, observableField2);
                    R(7, observableInt2);
                    if (observableField2 != null) {
                        list = (List) observableField2.e();
                    } else {
                        list = null;
                    }
                    i3 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j2 & 12320) != 0) {
                        if (hVar != null) {
                            observableBoolean3 = hVar.S;
                        } else {
                            observableBoolean3 = null;
                        }
                        j5 = 12288;
                        R(5, observableBoolean3);
                        z2 = observableBoolean3 != null ? observableBoolean3.b : false;
                        if ((j2 & 12352) == 0) {
                            z3 = false;
                        } else {
                            if (hVar != null) {
                                observableBoolean2 = hVar.T;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(6, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z3 = observableBoolean2.b;
                            } else {
                                z3 = false;
                            }
                        }
                        if ((j2 & j5) != 0 || hVar == null) {
                            iVar = null;
                        } else {
                            iVar = hVar.g1;
                        }
                        if ((j2 & j4) != 0) {
                            if (hVar != null) {
                                observableField = hVar.z;
                                observableBoolean = hVar.A;
                            } else {
                                observableField = null;
                                observableBoolean = null;
                            }
                            R(8, observableField);
                            R(10, observableBoolean);
                            if (observableField != null) {
                                bottomBarItemThemeConfig = (BottomBarItemThemeConfig) observableField.e();
                            } else {
                                bottomBarItemThemeConfig = null;
                            }
                            z = observableBoolean != null ? observableBoolean.b : false;
                            j7 = j2 & 12800;
                            j8 = j2;
                            if (j7 != 0) {
                                if (hVar != null) {
                                    mutableLiveData = hVar.X;
                                } else {
                                    mutableLiveData = null;
                                }
                                O(9, mutableLiveData);
                                if (mutableLiveData != null) {
                                    str4 = (String) mutableLiveData.getValue();
                                } else {
                                    str4 = null;
                                }
                                if (str4 != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (j7 != 0) {
                                    if (z6) {
                                        j8 |= j3;
                                    } else {
                                        j8 |= 16384;
                                    }
                                }
                                str3 = str4;
                                long j10 = j8;
                                z4 = z6;
                                j2 = j10;
                            } else {
                                str3 = null;
                                z4 = false;
                            }
                            if ((j2 & 14336) != 0) {
                                if (hVar != null) {
                                    observableInt = hVar.Z;
                                } else {
                                    observableInt = null;
                                }
                                j9 = j2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                    j2 = j9;
                                }
                            } else {
                                j9 = j2;
                            }
                            j2 = j9;
                            i2 = 0;
                        } else {
                            bottomBarItemThemeConfig = null;
                        }
                        j7 = j2 & 12800;
                        j8 = j2;
                        if (j7 != 0) {
                            if (hVar != null) {
                                mutableLiveData = hVar.X;
                            } else {
                                mutableLiveData = null;
                            }
                            O(9, mutableLiveData);
                            if (mutableLiveData != null) {
                                str4 = (String) mutableLiveData.getValue();
                            } else {
                                str4 = null;
                            }
                            if (str4 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j8 |= j3;
                                } else {
                                    j8 |= 16384;
                                }
                            }
                            str3 = str4;
                            long j11 = j8;
                            z4 = z6;
                            j2 = j11;
                        } else {
                            str3 = null;
                            z4 = false;
                        }
                        if ((j2 & 14336) != 0) {
                            if (hVar != null) {
                                observableInt = hVar.Z;
                            } else {
                                observableInt = null;
                            }
                            j9 = j2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                j2 = j9;
                            }
                        } else {
                            j9 = j2;
                        }
                        j2 = j9;
                        i2 = 0;
                    } else {
                        j5 = 12288;
                    }
                    if ((j2 & 12352) == 0) {
                        z3 = false;
                    } else {
                        if (hVar != null) {
                            observableBoolean2 = hVar.T;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(6, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z3 = observableBoolean2.b;
                        } else {
                            z3 = false;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        iVar = null;
                    } else {
                        iVar = null;
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            observableField = hVar.z;
                            observableBoolean = hVar.A;
                        } else {
                            observableField = null;
                            observableBoolean = null;
                        }
                        R(8, observableField);
                        R(10, observableBoolean);
                        if (observableField != null) {
                            bottomBarItemThemeConfig = (BottomBarItemThemeConfig) observableField.e();
                        } else {
                            bottomBarItemThemeConfig = null;
                        }
                        if (observableBoolean != null) {
                        }
                        j7 = j2 & 12800;
                        j8 = j2;
                        if (j7 != 0) {
                            if (hVar != null) {
                                mutableLiveData = hVar.X;
                            } else {
                                mutableLiveData = null;
                            }
                            O(9, mutableLiveData);
                            if (mutableLiveData != null) {
                                str4 = (String) mutableLiveData.getValue();
                            } else {
                                str4 = null;
                            }
                            if (str4 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j8 |= j3;
                                } else {
                                    j8 |= 16384;
                                }
                            }
                            str3 = str4;
                            long j12 = j8;
                            z4 = z6;
                            j2 = j12;
                        } else {
                            str3 = null;
                            z4 = false;
                        }
                        if ((j2 & 14336) != 0) {
                            if (hVar != null) {
                                observableInt = hVar.Z;
                            } else {
                                observableInt = null;
                            }
                            j9 = j2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                j2 = j9;
                            }
                        } else {
                            j9 = j2;
                        }
                        j2 = j9;
                        i2 = 0;
                    } else {
                        bottomBarItemThemeConfig = null;
                    }
                    j7 = j2 & 12800;
                    j8 = j2;
                    if (j7 != 0) {
                        if (hVar != null) {
                            mutableLiveData = hVar.X;
                        } else {
                            mutableLiveData = null;
                        }
                        O(9, mutableLiveData);
                        if (mutableLiveData != null) {
                            str4 = (String) mutableLiveData.getValue();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j8 |= j3;
                            } else {
                                j8 |= 16384;
                            }
                        }
                        str3 = str4;
                        long j13 = j8;
                        z4 = z6;
                        j2 = j13;
                    } else {
                        str3 = null;
                        z4 = false;
                    }
                    if ((j2 & 14336) != 0) {
                        if (hVar != null) {
                            observableInt = hVar.Z;
                        } else {
                            observableInt = null;
                        }
                        j9 = j2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            j2 = j9;
                        }
                    } else {
                        j9 = j2;
                    }
                    j2 = j9;
                    i2 = 0;
                } else {
                    j4 = 13568;
                    list = null;
                }
                if ((j2 & 12320) != 0) {
                    if (hVar != null) {
                        observableBoolean3 = hVar.S;
                    } else {
                        observableBoolean3 = null;
                    }
                    j5 = 12288;
                    R(5, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & 12352) == 0) {
                        z3 = false;
                    } else {
                        if (hVar != null) {
                            observableBoolean2 = hVar.T;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(6, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z3 = observableBoolean2.b;
                        } else {
                            z3 = false;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        iVar = null;
                    } else {
                        iVar = null;
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            observableField = hVar.z;
                            observableBoolean = hVar.A;
                        } else {
                            observableField = null;
                            observableBoolean = null;
                        }
                        R(8, observableField);
                        R(10, observableBoolean);
                        if (observableField != null) {
                            bottomBarItemThemeConfig = (BottomBarItemThemeConfig) observableField.e();
                        } else {
                            bottomBarItemThemeConfig = null;
                        }
                        if (observableBoolean != null) {
                        }
                        j7 = j2 & 12800;
                        j8 = j2;
                        if (j7 != 0) {
                            if (hVar != null) {
                                mutableLiveData = hVar.X;
                            } else {
                                mutableLiveData = null;
                            }
                            O(9, mutableLiveData);
                            if (mutableLiveData != null) {
                                str4 = (String) mutableLiveData.getValue();
                            } else {
                                str4 = null;
                            }
                            if (str4 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j8 |= j3;
                                } else {
                                    j8 |= 16384;
                                }
                            }
                            str3 = str4;
                            long j14 = j8;
                            z4 = z6;
                            j2 = j14;
                        } else {
                            str3 = null;
                            z4 = false;
                        }
                        if ((j2 & 14336) != 0) {
                            if (hVar != null) {
                                observableInt = hVar.Z;
                            } else {
                                observableInt = null;
                            }
                            j9 = j2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                j2 = j9;
                            }
                        } else {
                            j9 = j2;
                        }
                        j2 = j9;
                        i2 = 0;
                    } else {
                        bottomBarItemThemeConfig = null;
                    }
                    j7 = j2 & 12800;
                    j8 = j2;
                    if (j7 != 0) {
                        if (hVar != null) {
                            mutableLiveData = hVar.X;
                        } else {
                            mutableLiveData = null;
                        }
                        O(9, mutableLiveData);
                        if (mutableLiveData != null) {
                            str4 = (String) mutableLiveData.getValue();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j8 |= j3;
                            } else {
                                j8 |= 16384;
                            }
                        }
                        str3 = str4;
                        long j15 = j8;
                        z4 = z6;
                        j2 = j15;
                    } else {
                        str3 = null;
                        z4 = false;
                    }
                    if ((j2 & 14336) != 0) {
                        if (hVar != null) {
                            observableInt = hVar.Z;
                        } else {
                            observableInt = null;
                        }
                        j9 = j2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            j2 = j9;
                        }
                    } else {
                        j9 = j2;
                    }
                    j2 = j9;
                    i2 = 0;
                } else {
                    j5 = 12288;
                }
                if ((j2 & 12352) == 0) {
                    z3 = false;
                } else {
                    if (hVar != null) {
                        observableBoolean2 = hVar.T;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z3 = observableBoolean2.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    iVar = null;
                } else {
                    iVar = null;
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        observableField = hVar.z;
                        observableBoolean = hVar.A;
                    } else {
                        observableField = null;
                        observableBoolean = null;
                    }
                    R(8, observableField);
                    R(10, observableBoolean);
                    if (observableField != null) {
                        bottomBarItemThemeConfig = (BottomBarItemThemeConfig) observableField.e();
                    } else {
                        bottomBarItemThemeConfig = null;
                    }
                    if (observableBoolean != null) {
                    }
                    j7 = j2 & 12800;
                    j8 = j2;
                    if (j7 != 0) {
                        if (hVar != null) {
                            mutableLiveData = hVar.X;
                        } else {
                            mutableLiveData = null;
                        }
                        O(9, mutableLiveData);
                        if (mutableLiveData != null) {
                            str4 = (String) mutableLiveData.getValue();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j8 |= j3;
                            } else {
                                j8 |= 16384;
                            }
                        }
                        str3 = str4;
                        long j16 = j8;
                        z4 = z6;
                        j2 = j16;
                    } else {
                        str3 = null;
                        z4 = false;
                    }
                    if ((j2 & 14336) != 0) {
                        if (hVar != null) {
                            observableInt = hVar.Z;
                        } else {
                            observableInt = null;
                        }
                        j9 = j2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            j2 = j9;
                        }
                    } else {
                        j9 = j2;
                    }
                    j2 = j9;
                    i2 = 0;
                } else {
                    bottomBarItemThemeConfig = null;
                }
                j7 = j2 & 12800;
                j8 = j2;
                if (j7 != 0) {
                    if (hVar != null) {
                        mutableLiveData = hVar.X;
                    } else {
                        mutableLiveData = null;
                    }
                    O(9, mutableLiveData);
                    if (mutableLiveData != null) {
                        str4 = (String) mutableLiveData.getValue();
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (j7 != 0) {
                        if (z6) {
                            j8 |= j3;
                        } else {
                            j8 |= 16384;
                        }
                    }
                    str3 = str4;
                    long j17 = j8;
                    z4 = z6;
                    j2 = j17;
                } else {
                    str3 = null;
                    z4 = false;
                }
                if ((j2 & 14336) != 0) {
                    if (hVar != null) {
                        observableInt = hVar.Z;
                    } else {
                        observableInt = null;
                    }
                    j9 = j2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        j2 = j9;
                    }
                } else {
                    j9 = j2;
                }
                j2 = j9;
                i2 = 0;
            } else {
                j3 = 32768;
            }
            if ((j2 & 12296) == 0) {
                drawable2 = null;
            } else {
                if (hVar != null) {
                    observableField3 = hVar.c0;
                } else {
                    observableField3 = null;
                }
                R(3, observableField3);
                if (observableField3 != null) {
                    drawable2 = (Drawable) observableField3.e();
                } else {
                    drawable2 = null;
                }
            }
            if ((j2 & 12432) != 0) {
                if (hVar != null) {
                    observableField2 = hVar.F;
                    j4 = 13568;
                    observableInt2 = hVar.w;
                } else {
                    j4 = 13568;
                    observableField2 = null;
                    observableInt2 = null;
                }
                R(4, observableField2);
                R(7, observableInt2);
                if (observableField2 != null) {
                    list = (List) observableField2.e();
                } else {
                    list = null;
                }
                if (observableInt2 != null) {
                }
                if ((j2 & 12320) != 0) {
                    if (hVar != null) {
                        observableBoolean3 = hVar.S;
                    } else {
                        observableBoolean3 = null;
                    }
                    j5 = 12288;
                    R(5, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & 12352) == 0) {
                        z3 = false;
                    } else {
                        if (hVar != null) {
                            observableBoolean2 = hVar.T;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(6, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z3 = observableBoolean2.b;
                        } else {
                            z3 = false;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        iVar = null;
                    } else {
                        iVar = null;
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            observableField = hVar.z;
                            observableBoolean = hVar.A;
                        } else {
                            observableField = null;
                            observableBoolean = null;
                        }
                        R(8, observableField);
                        R(10, observableBoolean);
                        if (observableField != null) {
                            bottomBarItemThemeConfig = (BottomBarItemThemeConfig) observableField.e();
                        } else {
                            bottomBarItemThemeConfig = null;
                        }
                        if (observableBoolean != null) {
                        }
                        j7 = j2 & 12800;
                        j8 = j2;
                        if (j7 != 0) {
                            if (hVar != null) {
                                mutableLiveData = hVar.X;
                            } else {
                                mutableLiveData = null;
                            }
                            O(9, mutableLiveData);
                            if (mutableLiveData != null) {
                                str4 = (String) mutableLiveData.getValue();
                            } else {
                                str4 = null;
                            }
                            if (str4 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j8 |= j3;
                                } else {
                                    j8 |= 16384;
                                }
                            }
                            str3 = str4;
                            long j18 = j8;
                            z4 = z6;
                            j2 = j18;
                        } else {
                            str3 = null;
                            z4 = false;
                        }
                        if ((j2 & 14336) != 0) {
                            if (hVar != null) {
                                observableInt = hVar.Z;
                            } else {
                                observableInt = null;
                            }
                            j9 = j2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                j2 = j9;
                            }
                        } else {
                            j9 = j2;
                        }
                        j2 = j9;
                        i2 = 0;
                    } else {
                        bottomBarItemThemeConfig = null;
                    }
                    j7 = j2 & 12800;
                    j8 = j2;
                    if (j7 != 0) {
                        if (hVar != null) {
                            mutableLiveData = hVar.X;
                        } else {
                            mutableLiveData = null;
                        }
                        O(9, mutableLiveData);
                        if (mutableLiveData != null) {
                            str4 = (String) mutableLiveData.getValue();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j8 |= j3;
                            } else {
                                j8 |= 16384;
                            }
                        }
                        str3 = str4;
                        long j19 = j8;
                        z4 = z6;
                        j2 = j19;
                    } else {
                        str3 = null;
                        z4 = false;
                    }
                    if ((j2 & 14336) != 0) {
                        if (hVar != null) {
                            observableInt = hVar.Z;
                        } else {
                            observableInt = null;
                        }
                        j9 = j2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            j2 = j9;
                        }
                    } else {
                        j9 = j2;
                    }
                    j2 = j9;
                    i2 = 0;
                } else {
                    j5 = 12288;
                }
                if ((j2 & 12352) == 0) {
                    z3 = false;
                } else {
                    if (hVar != null) {
                        observableBoolean2 = hVar.T;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z3 = observableBoolean2.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    iVar = null;
                } else {
                    iVar = null;
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        observableField = hVar.z;
                        observableBoolean = hVar.A;
                    } else {
                        observableField = null;
                        observableBoolean = null;
                    }
                    R(8, observableField);
                    R(10, observableBoolean);
                    if (observableField != null) {
                        bottomBarItemThemeConfig = (BottomBarItemThemeConfig) observableField.e();
                    } else {
                        bottomBarItemThemeConfig = null;
                    }
                    if (observableBoolean != null) {
                    }
                    j7 = j2 & 12800;
                    j8 = j2;
                    if (j7 != 0) {
                        if (hVar != null) {
                            mutableLiveData = hVar.X;
                        } else {
                            mutableLiveData = null;
                        }
                        O(9, mutableLiveData);
                        if (mutableLiveData != null) {
                            str4 = (String) mutableLiveData.getValue();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j8 |= j3;
                            } else {
                                j8 |= 16384;
                            }
                        }
                        str3 = str4;
                        long j110 = j8;
                        z4 = z6;
                        j2 = j110;
                    } else {
                        str3 = null;
                        z4 = false;
                    }
                    if ((j2 & 14336) != 0) {
                        if (hVar != null) {
                            observableInt = hVar.Z;
                        } else {
                            observableInt = null;
                        }
                        j9 = j2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            j2 = j9;
                        }
                    } else {
                        j9 = j2;
                    }
                    j2 = j9;
                    i2 = 0;
                } else {
                    bottomBarItemThemeConfig = null;
                }
                j7 = j2 & 12800;
                j8 = j2;
                if (j7 != 0) {
                    if (hVar != null) {
                        mutableLiveData = hVar.X;
                    } else {
                        mutableLiveData = null;
                    }
                    O(9, mutableLiveData);
                    if (mutableLiveData != null) {
                        str4 = (String) mutableLiveData.getValue();
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (j7 != 0) {
                        if (z6) {
                            j8 |= j3;
                        } else {
                            j8 |= 16384;
                        }
                    }
                    str3 = str4;
                    long j111 = j8;
                    z4 = z6;
                    j2 = j111;
                } else {
                    str3 = null;
                    z4 = false;
                }
                if ((j2 & 14336) != 0) {
                    if (hVar != null) {
                        observableInt = hVar.Z;
                    } else {
                        observableInt = null;
                    }
                    j9 = j2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        j2 = j9;
                    }
                } else {
                    j9 = j2;
                }
                j2 = j9;
                i2 = 0;
            } else {
                j4 = 13568;
                list = null;
            }
            if ((j2 & 12320) != 0) {
                if (hVar != null) {
                    observableBoolean3 = hVar.S;
                } else {
                    observableBoolean3 = null;
                }
                j5 = 12288;
                R(5, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j2 & 12352) == 0) {
                    z3 = false;
                } else {
                    if (hVar != null) {
                        observableBoolean2 = hVar.T;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z3 = observableBoolean2.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    iVar = null;
                } else {
                    iVar = null;
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        observableField = hVar.z;
                        observableBoolean = hVar.A;
                    } else {
                        observableField = null;
                        observableBoolean = null;
                    }
                    R(8, observableField);
                    R(10, observableBoolean);
                    if (observableField != null) {
                        bottomBarItemThemeConfig = (BottomBarItemThemeConfig) observableField.e();
                    } else {
                        bottomBarItemThemeConfig = null;
                    }
                    if (observableBoolean != null) {
                    }
                    j7 = j2 & 12800;
                    j8 = j2;
                    if (j7 != 0) {
                        if (hVar != null) {
                            mutableLiveData = hVar.X;
                        } else {
                            mutableLiveData = null;
                        }
                        O(9, mutableLiveData);
                        if (mutableLiveData != null) {
                            str4 = (String) mutableLiveData.getValue();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j8 |= j3;
                            } else {
                                j8 |= 16384;
                            }
                        }
                        str3 = str4;
                        long j112 = j8;
                        z4 = z6;
                        j2 = j112;
                    } else {
                        str3 = null;
                        z4 = false;
                    }
                    if ((j2 & 14336) != 0) {
                        if (hVar != null) {
                            observableInt = hVar.Z;
                        } else {
                            observableInt = null;
                        }
                        j9 = j2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            j2 = j9;
                        }
                    } else {
                        j9 = j2;
                    }
                    j2 = j9;
                    i2 = 0;
                } else {
                    bottomBarItemThemeConfig = null;
                }
                j7 = j2 & 12800;
                j8 = j2;
                if (j7 != 0) {
                    if (hVar != null) {
                        mutableLiveData = hVar.X;
                    } else {
                        mutableLiveData = null;
                    }
                    O(9, mutableLiveData);
                    if (mutableLiveData != null) {
                        str4 = (String) mutableLiveData.getValue();
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (j7 != 0) {
                        if (z6) {
                            j8 |= j3;
                        } else {
                            j8 |= 16384;
                        }
                    }
                    str3 = str4;
                    long j113 = j8;
                    z4 = z6;
                    j2 = j113;
                } else {
                    str3 = null;
                    z4 = false;
                }
                if ((j2 & 14336) != 0) {
                    if (hVar != null) {
                        observableInt = hVar.Z;
                    } else {
                        observableInt = null;
                    }
                    j9 = j2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        j2 = j9;
                    }
                } else {
                    j9 = j2;
                }
                j2 = j9;
                i2 = 0;
            } else {
                j5 = 12288;
            }
            if ((j2 & 12352) == 0) {
                z3 = false;
            } else {
                if (hVar != null) {
                    observableBoolean2 = hVar.T;
                } else {
                    observableBoolean2 = null;
                }
                R(6, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & j5) != 0) {
                iVar = null;
            } else {
                iVar = null;
            }
            if ((j2 & j4) != 0) {
                if (hVar != null) {
                    observableField = hVar.z;
                    observableBoolean = hVar.A;
                } else {
                    observableField = null;
                    observableBoolean = null;
                }
                R(8, observableField);
                R(10, observableBoolean);
                if (observableField != null) {
                    bottomBarItemThemeConfig = (BottomBarItemThemeConfig) observableField.e();
                } else {
                    bottomBarItemThemeConfig = null;
                }
                if (observableBoolean != null) {
                }
                j7 = j2 & 12800;
                j8 = j2;
                if (j7 != 0) {
                    if (hVar != null) {
                        mutableLiveData = hVar.X;
                    } else {
                        mutableLiveData = null;
                    }
                    O(9, mutableLiveData);
                    if (mutableLiveData != null) {
                        str4 = (String) mutableLiveData.getValue();
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (j7 != 0) {
                        if (z6) {
                            j8 |= j3;
                        } else {
                            j8 |= 16384;
                        }
                    }
                    str3 = str4;
                    long j114 = j8;
                    z4 = z6;
                    j2 = j114;
                } else {
                    str3 = null;
                    z4 = false;
                }
                if ((j2 & 14336) != 0) {
                    if (hVar != null) {
                        observableInt = hVar.Z;
                    } else {
                        observableInt = null;
                    }
                    j9 = j2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        j2 = j9;
                    }
                } else {
                    j9 = j2;
                }
                j2 = j9;
                i2 = 0;
            } else {
                bottomBarItemThemeConfig = null;
            }
            j7 = j2 & 12800;
            j8 = j2;
            if (j7 != 0) {
                if (hVar != null) {
                    mutableLiveData = hVar.X;
                } else {
                    mutableLiveData = null;
                }
                O(9, mutableLiveData);
                if (mutableLiveData != null) {
                    str4 = (String) mutableLiveData.getValue();
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (j7 != 0) {
                    if (z6) {
                        j8 |= j3;
                    } else {
                        j8 |= 16384;
                    }
                }
                str3 = str4;
                long j115 = j8;
                z4 = z6;
                j2 = j115;
            } else {
                str3 = null;
                z4 = false;
            }
            if ((j2 & 14336) != 0) {
                if (hVar != null) {
                    observableInt = hVar.Z;
                } else {
                    observableInt = null;
                }
                j9 = j2;
                R(11, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    j2 = j9;
                }
            } else {
                j9 = j2;
            }
            j2 = j9;
            i2 = 0;
        } else {
            j3 = 32768;
            j4 = 13568;
            j5 = 12288;
            i2 = 0;
            bottomBarItemThemeConfig = null;
            str = null;
            drawable = null;
            z = false;
            str2 = null;
            drawable2 = null;
            list = null;
            str3 = null;
            i3 = 0;
            z2 = false;
            z3 = false;
            iVar = null;
            z4 = false;
        }
        if ((j2 & j3) == 0) {
            z5 = false;
        } else {
            if ((str3 != null ? str3.length() : 0) > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        long j20 = j2 & 12800;
        if (j20 != 0) {
            if (!z4) {
                z5 = false;
            }
            if (j20 != 0) {
                j2 |= z5 ? 131072L : 65536L;
            }
            long j21 = j2;
            i4 = z5 ? 0 : 8;
            j6 = j21;
        } else {
            j6 = j2;
            i4 = 0;
        }
        if ((j6 & 12292) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j6 & j5) != 0) {
            this.w.setOnClickListener(iVar);
        }
        if ((j6 & 12289) != 0) {
            this.w.setBackground(drawable);
        }
        if ((j6 & 12800) != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
            kotlin.jvm.internal.m.d(this.x, i4);
        }
        if ((j6 & 12290) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j6 & 14336) != 0) {
            kotlin.jvm.internal.m.j0(this.z, i2);
        }
        if ((j6 & j4) != 0) {
            TopNavigationTabBarV2.g(this.z, bottomBarItemThemeConfig, null, null, Boolean.valueOf(z));
        }
        if ((j6 & 12432) != 0) {
            TopNavigationTabBarV2.f(this.z, list, i3);
        }
        if ((j6 & 12352) != 0) {
            com.facebook.appevents.c.z0(this.A, z3);
        }
        if ((j6 & 12296) != 0) {
            this.A.setBackground(drawable2);
        }
        if ((j6 & 12320) != 0) {
            ConstraintLayout constraintLayout = this.A;
            int i5 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            constraintLayout.getClass();
            if (z2) {
                constraintLayout.performHapticFeedback(1);
            }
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
