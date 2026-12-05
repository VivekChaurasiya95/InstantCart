package in.swiggy.android.dodineoutwidgets.databinding;

import android.content.res.Resources;
import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.material.card.MaterialCardView;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.do_component_kit.pagesection.ui.PageSectionNavigatorWidget;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends androidx.databinding.z {
    public long A;
    public final PageSectionNavigatorWidget w;
    public final MaterialCardView x;
    public in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a y;
    public Boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        PageSectionNavigatorWidget pageSectionNavigatorWidget = (PageSectionNavigatorWidget) objArrX[1];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.w = pageSectionNavigatorWidget;
        this.x = materialCardView;
        this.A = -1L;
        pageSectionNavigatorWidget.setTag(null);
        materialCardView.setTag(null);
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
                    this.A |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 512;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) obj);
            return true;
        }
        if (107 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.z = bool;
        synchronized (this) {
            this.A |= 2048;
        }
        c(PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        C();
    }

    public final void a0(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar) {
        this.y = aVar;
        synchronized (this) {
            this.A |= FileUtils.ONE_KB;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:122:0x017a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x017c  */
    /* JADX WARN: Code duplicated, block: B:124:0x017f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x018a  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0102  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        in.swiggy.android.dls.compose.filterchip.c cVar;
        int i3;
        int i4;
        int i5;
        int i6;
        com.google.android.material.shape.o oVar;
        TextColor textColor;
        int i7;
        in.swiggy.dls.do_component_kit.pagesection.model.b bVar;
        boolean zG;
        long j7;
        int i8;
        int i9;
        float dimension;
        float dimension2;
        MaterialCardView materialCardView;
        ObservableInt observableInt;
        in.swiggy.dls.do_component_kit.pagesection.model.b bVarF0;
        ObservableInt observableInt2;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar = this.y;
        Boolean bool = this.z;
        if ((5623 & j2) != 0) {
            if ((j2 & 5121) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt5 = aVar != null ? aVar.n : null;
                R(0, observableInt5);
                if (observableInt5 != null) {
                    i3 = observableInt5.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 5122) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt6 = aVar != null ? aVar.t : null;
                R(1, observableInt6);
                if (observableInt6 != null) {
                    i2 = observableInt6.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 5120) == 0 || aVar == null) {
                cVar = null;
                bVarF0 = null;
            } else {
                cVar = aVar.z;
                bVarF0 = aVar.F0();
            }
            if ((j2 & 5124) != 0) {
                j5 = 5376;
                ObservableInt observableInt7 = aVar != null ? aVar.y : null;
                R(2, observableInt7);
                i4 = observableInt7 != null ? observableInt7.b : 0;
                if ((j2 & 5136) != 0) {
                    if (aVar != null) {
                        observableInt4 = aVar.x;
                    } else {
                        observableInt4 = null;
                    }
                    j6 = 5248;
                    R(4, observableInt4);
                    i5 = observableInt4 != null ? observableInt4.b : 0;
                    if ((j2 & 5152) == 0) {
                        i6 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt3 = aVar.s;
                        } else {
                            observableInt3 = null;
                        }
                        R(5, observableInt3);
                        if (observableInt3 != null) {
                            i6 = observableInt3.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 5184) != 0) {
                        if (aVar != null) {
                            observableField2 = aVar.u;
                        } else {
                            observableField2 = null;
                        }
                        j3 = 5184;
                        R(6, observableField2);
                        oVar = observableField2 != null ? (com.google.android.material.shape.o) observableField2.e() : null;
                        if ((j2 & j6) == 0) {
                            textColor = null;
                        } else {
                            if (aVar != null) {
                                observableField = aVar.r;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                textColor = (TextColor) observableField.e();
                            } else {
                                textColor = null;
                            }
                        }
                        if ((j2 & j5) != 0) {
                            if (aVar != null) {
                                observableInt2 = aVar.o;
                            } else {
                                observableInt2 = null;
                            }
                            j4 = 5152;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                                bVar = bVarF0;
                            }
                        } else {
                            j4 = 5152;
                        }
                        bVar = bVarF0;
                        i7 = 0;
                    } else {
                        j3 = 5184;
                    }
                    if ((j2 & j6) == 0) {
                        textColor = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.r;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            textColor = (TextColor) observableField.e();
                        } else {
                            textColor = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableInt2 = aVar.o;
                        } else {
                            observableInt2 = null;
                        }
                        j4 = 5152;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                            bVar = bVarF0;
                        }
                    } else {
                        j4 = 5152;
                    }
                    bVar = bVarF0;
                    i7 = 0;
                } else {
                    j6 = 5248;
                }
                if ((j2 & 5152) == 0) {
                    i6 = 0;
                } else {
                    if (aVar != null) {
                        observableInt3 = aVar.s;
                    } else {
                        observableInt3 = null;
                    }
                    R(5, observableInt3);
                    if (observableInt3 != null) {
                        i6 = observableInt3.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 5184) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.u;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 5184;
                    R(6, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j6) == 0) {
                        textColor = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.r;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            textColor = (TextColor) observableField.e();
                        } else {
                            textColor = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableInt2 = aVar.o;
                        } else {
                            observableInt2 = null;
                        }
                        j4 = 5152;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                            bVar = bVarF0;
                        }
                    } else {
                        j4 = 5152;
                    }
                    bVar = bVarF0;
                    i7 = 0;
                } else {
                    j3 = 5184;
                }
                if ((j2 & j6) == 0) {
                    textColor = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.r;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        textColor = (TextColor) observableField.e();
                    } else {
                        textColor = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableInt2 = aVar.o;
                    } else {
                        observableInt2 = null;
                    }
                    j4 = 5152;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                        bVar = bVarF0;
                    }
                } else {
                    j4 = 5152;
                }
                bVar = bVarF0;
                i7 = 0;
            } else {
                j5 = 5376;
            }
            if ((j2 & 5136) != 0) {
                if (aVar != null) {
                    observableInt4 = aVar.x;
                } else {
                    observableInt4 = null;
                }
                j6 = 5248;
                R(4, observableInt4);
                if (observableInt4 != null) {
                }
                if ((j2 & 5152) == 0) {
                    i6 = 0;
                } else {
                    if (aVar != null) {
                        observableInt3 = aVar.s;
                    } else {
                        observableInt3 = null;
                    }
                    R(5, observableInt3);
                    if (observableInt3 != null) {
                        i6 = observableInt3.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 5184) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.u;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 5184;
                    R(6, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j6) == 0) {
                        textColor = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.r;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            textColor = (TextColor) observableField.e();
                        } else {
                            textColor = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableInt2 = aVar.o;
                        } else {
                            observableInt2 = null;
                        }
                        j4 = 5152;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                            bVar = bVarF0;
                        }
                    } else {
                        j4 = 5152;
                    }
                    bVar = bVarF0;
                    i7 = 0;
                } else {
                    j3 = 5184;
                }
                if ((j2 & j6) == 0) {
                    textColor = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.r;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        textColor = (TextColor) observableField.e();
                    } else {
                        textColor = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableInt2 = aVar.o;
                    } else {
                        observableInt2 = null;
                    }
                    j4 = 5152;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                        bVar = bVarF0;
                    }
                } else {
                    j4 = 5152;
                }
                bVar = bVarF0;
                i7 = 0;
            } else {
                j6 = 5248;
            }
            if ((j2 & 5152) == 0) {
                i6 = 0;
            } else {
                if (aVar != null) {
                    observableInt3 = aVar.s;
                } else {
                    observableInt3 = null;
                }
                R(5, observableInt3);
                if (observableInt3 != null) {
                    i6 = observableInt3.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 5184) != 0) {
                if (aVar != null) {
                    observableField2 = aVar.u;
                } else {
                    observableField2 = null;
                }
                j3 = 5184;
                R(6, observableField2);
                if (observableField2 != null) {
                }
                if ((j2 & j6) == 0) {
                    textColor = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.r;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        textColor = (TextColor) observableField.e();
                    } else {
                        textColor = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableInt2 = aVar.o;
                    } else {
                        observableInt2 = null;
                    }
                    j4 = 5152;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                        bVar = bVarF0;
                    }
                } else {
                    j4 = 5152;
                }
                bVar = bVarF0;
                i7 = 0;
            } else {
                j3 = 5184;
            }
            if ((j2 & j6) == 0) {
                textColor = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.r;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    textColor = (TextColor) observableField.e();
                } else {
                    textColor = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (aVar != null) {
                    observableInt2 = aVar.o;
                } else {
                    observableInt2 = null;
                }
                j4 = 5152;
                R(8, observableInt2);
                if (observableInt2 != null) {
                    i7 = observableInt2.b;
                    bVar = bVarF0;
                }
            } else {
                j4 = 5152;
            }
            bVar = bVarF0;
            i7 = 0;
        } else {
            j3 = 5184;
            j4 = 5152;
            j5 = 5376;
            j6 = 5248;
            i2 = 0;
            cVar = null;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            oVar = null;
            textColor = null;
            i7 = 0;
            bVar = null;
        }
        if ((j2 & 7688) != 0) {
            zG = androidx.databinding.z.G(bool);
            if ((j2 & 7176) != 0) {
                j2 = zG ? j2 | 16384 : j2 | 8192;
            }
            if ((j2 & 7680) != 0) {
                j2 = zG ? j2 | 65536 : j2 | 32768;
            }
        } else {
            zG = false;
        }
        if ((j2 & 40960) != 0) {
            if ((j2 & 8192) != 0) {
                ObservableInt observableInt8 = aVar != null ? aVar.p : null;
                j7 = j2;
                R(3, observableInt8);
                i9 = observableInt8 != null ? observableInt8.b : 0;
                if ((j7 & 32768) == 0) {
                    i8 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.q;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        i8 = observableInt.b;
                    } else {
                        i8 = 0;
                    }
                }
            } else {
                j7 = j2;
            }
            if ((j7 & 32768) == 0) {
                i8 = 0;
            } else {
                if (aVar != null) {
                    observableInt = aVar.q;
                } else {
                    observableInt = null;
                }
                R(9, observableInt);
                if (observableInt != null) {
                    i8 = observableInt.b;
                } else {
                    i8 = 0;
                }
            }
        } else {
            j7 = j2;
            i8 = 0;
            i9 = 0;
        }
        long j8 = j7 & 7176;
        if (j8 != 0) {
            dimension = zG ? this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_4dp) : i9;
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        long j9 = j7 & 7680;
        if (j9 != 0) {
            dimension2 = zG ? this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.margin_12dp) : i8;
        } else {
            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j7 & 5120) != 0) {
            this.w.setDataModel(bVar);
            this.w.setScrollListener(cVar);
        }
        if ((j7 & 6144) != 0) {
            this.w.getClass();
        }
        if ((j7 & 5124) != 0) {
            this.w.setSelectedTabPos(i4);
        }
        if ((j7 & 5136) != 0) {
            this.w.setTabScrollX(i5);
        }
        if ((j7 & 5121) != 0) {
            kotlin.jvm.internal.m.i0(this.x, i3);
        }
        if (j8 != 0) {
            kotlin.jvm.internal.m.j0(this.x, dimension);
        }
        if ((j7 & j5) != 0) {
            kotlin.jvm.internal.m.f0(this.x, i7);
        }
        if (j9 != 0) {
            kotlin.jvm.internal.m.e0(this.x, dimension2);
        }
        if ((j7 & j6) != 0 && (materialCardView = this.x) != null && textColor != null) {
            int colorAttr = textColor.getColorAttr();
            Resources.Theme theme = materialCardView.getContext().getTheme();
            theme.getClass();
            materialCardView.setCardBackgroundColor(materialCardView.getContext().getColor(kotlin.jvm.internal.m.O(theme, colorAttr)));
        }
        if ((j7 & j4) != 0) {
            this.x.setStrokeColor(i6);
        }
        if ((j7 & 5122) != 0) {
            this.x.setStrokeWidth(i2);
        }
        if ((j7 & j3) != 0) {
            org.slf4j.helpers.g.n0(this.x, oVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 4096L;
        }
        C();
    }
}
