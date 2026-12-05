package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.z;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.o;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.mxn.databinding.m0;
import in.swiggy.android.widget_item_dinersone_restaurant.n;
import in.swiggy.android.widget_item_dinersone_restaurant.view.DineoutRestaurantListingItemV2;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends m0 {
    public long z;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        super(gVar, view, (DineoutRestaurantListingItemV2) objArrX[1], (MaterialCardView) objArrX[0]);
        this.z = -1L;
        ((DineoutRestaurantListingItemV2) this.w).setTag(null);
        ((MaterialCardView) this.x).setTag(null);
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
                    this.z |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 64;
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
        this.y = (n) obj;
        synchronized (this) {
            this.z |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x0100  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        float f3;
        float f4;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVar;
        int i2;
        int i3;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        boolean z;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants;
        o oVar;
        int iIntValue;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVarV0;
        float f5;
        ObservableField observableField;
        ObservableFloat observableFloat;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableBoolean observableBoolean;
        ObservableFloat observableFloat2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        n nVar = (n) this.y;
        long j6 = 511 & j2;
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            if ((j2 & 384) == 0 || nVar == null) {
                i3 = 0;
                iIntValue = 0;
                aVarV0 = null;
            } else {
                iIntValue = ((Number) nVar.S.getF87262a()).intValue();
                aVarV0 = nVar.V0();
                i3 = nVar.Z;
            }
            if ((j2 & 385) != 0) {
                j4 = 448;
                ObservableFloat observableFloat3 = nVar != null ? nVar.U : null;
                R(0, observableFloat3);
                if (observableFloat3 != null) {
                    f2 = observableFloat3.b;
                }
                if ((j2 & 386) == 0) {
                    f5 = 0.0f;
                } else {
                    if (nVar != null) {
                        observableFloat2 = nVar.W;
                    } else {
                        observableFloat2 = null;
                    }
                    R(1, observableFloat2);
                    if (observableFloat2 != null) {
                        f5 = observableFloat2.b;
                    } else {
                        f5 = 0.0f;
                    }
                }
                if ((j2 & 388) != 0) {
                    if (nVar != null) {
                        observableBoolean = nVar.E;
                    } else {
                        observableBoolean = null;
                    }
                    j5 = 416;
                    R(2, observableBoolean);
                    z = observableBoolean != null ? observableBoolean.b : false;
                    if ((j2 & 392) == 0) {
                        lifeCycleVideoViewConstants = null;
                    } else {
                        if (nVar != null) {
                            observableField3 = nVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(3, observableField3);
                        if (observableField3 != null) {
                            lifeCycleVideoViewConstants = (LifeCycleVideoViewConstants) observableField3.e();
                        } else {
                            lifeCycleVideoViewConstants = null;
                        }
                    }
                    if ((j2 & 400) != 0) {
                        if (nVar != null) {
                            observableField2 = nVar.R;
                        } else {
                            observableField2 = null;
                        }
                        j3 = 400;
                        R(4, observableField2);
                        oVar = observableField2 != null ? (o) observableField2.e() : null;
                        if ((j2 & j5) != 0) {
                            if (nVar != null) {
                                observableFloat = nVar.V;
                            } else {
                                observableFloat = null;
                            }
                            R(5, observableFloat);
                            if (observableFloat != null) {
                                f6 = observableFloat.b;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            f3 = f5;
                            i2 = iIntValue;
                            f4 = f6;
                            aVar = aVarV0;
                            exoPlayerCustomVideoModel = null;
                        } else {
                            if (nVar != null) {
                                observableField = nVar.y;
                            } else {
                                observableField = null;
                            }
                            R(6, observableField);
                            if (observableField != null) {
                                f3 = f5;
                                i2 = iIntValue;
                                f4 = f6;
                                exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                                aVar = aVarV0;
                            } else {
                                f3 = f5;
                                i2 = iIntValue;
                                f4 = f6;
                                aVar = aVarV0;
                                exoPlayerCustomVideoModel = null;
                            }
                        }
                    } else {
                        j3 = 400;
                    }
                    if ((j2 & j5) != 0) {
                        if (nVar != null) {
                            observableFloat = nVar.V;
                        } else {
                            observableFloat = null;
                        }
                        R(5, observableFloat);
                        if (observableFloat != null) {
                            f6 = observableFloat.b;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        f3 = f5;
                        i2 = iIntValue;
                        f4 = f6;
                        aVar = aVarV0;
                        exoPlayerCustomVideoModel = null;
                    } else {
                        if (nVar != null) {
                            observableField = nVar.y;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            f3 = f5;
                            i2 = iIntValue;
                            f4 = f6;
                            exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                            aVar = aVarV0;
                        } else {
                            f3 = f5;
                            i2 = iIntValue;
                            f4 = f6;
                            aVar = aVarV0;
                            exoPlayerCustomVideoModel = null;
                        }
                    }
                } else {
                    j5 = 416;
                }
                if ((j2 & 392) == 0) {
                    lifeCycleVideoViewConstants = null;
                } else {
                    if (nVar != null) {
                        observableField3 = nVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(3, observableField3);
                    if (observableField3 != null) {
                        lifeCycleVideoViewConstants = (LifeCycleVideoViewConstants) observableField3.e();
                    } else {
                        lifeCycleVideoViewConstants = null;
                    }
                }
                if ((j2 & 400) != 0) {
                    if (nVar != null) {
                        observableField2 = nVar.R;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 400;
                    R(4, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (nVar != null) {
                            observableFloat = nVar.V;
                        } else {
                            observableFloat = null;
                        }
                        R(5, observableFloat);
                        if (observableFloat != null) {
                            f6 = observableFloat.b;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        f3 = f5;
                        i2 = iIntValue;
                        f4 = f6;
                        aVar = aVarV0;
                        exoPlayerCustomVideoModel = null;
                    } else {
                        if (nVar != null) {
                            observableField = nVar.y;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            f3 = f5;
                            i2 = iIntValue;
                            f4 = f6;
                            exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                            aVar = aVarV0;
                        } else {
                            f3 = f5;
                            i2 = iIntValue;
                            f4 = f6;
                            aVar = aVarV0;
                            exoPlayerCustomVideoModel = null;
                        }
                    }
                } else {
                    j3 = 400;
                }
                if ((j2 & j5) != 0) {
                    if (nVar != null) {
                        observableFloat = nVar.V;
                    } else {
                        observableFloat = null;
                    }
                    R(5, observableFloat);
                    if (observableFloat != null) {
                        f6 = observableFloat.b;
                    }
                }
                if ((j2 & j4) == 0) {
                    f3 = f5;
                    i2 = iIntValue;
                    f4 = f6;
                    aVar = aVarV0;
                    exoPlayerCustomVideoModel = null;
                } else {
                    if (nVar != null) {
                        observableField = nVar.y;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        f3 = f5;
                        i2 = iIntValue;
                        f4 = f6;
                        exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                        aVar = aVarV0;
                    } else {
                        f3 = f5;
                        i2 = iIntValue;
                        f4 = f6;
                        aVar = aVarV0;
                        exoPlayerCustomVideoModel = null;
                    }
                }
            } else {
                j4 = 448;
            }
            f2 = 0.0f;
            if ((j2 & 386) == 0) {
                f5 = 0.0f;
            } else {
                if (nVar != null) {
                    observableFloat2 = nVar.W;
                } else {
                    observableFloat2 = null;
                }
                R(1, observableFloat2);
                if (observableFloat2 != null) {
                    f5 = observableFloat2.b;
                } else {
                    f5 = 0.0f;
                }
            }
            if ((j2 & 388) != 0) {
                if (nVar != null) {
                    observableBoolean = nVar.E;
                } else {
                    observableBoolean = null;
                }
                j5 = 416;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & 392) == 0) {
                    lifeCycleVideoViewConstants = null;
                } else {
                    if (nVar != null) {
                        observableField3 = nVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(3, observableField3);
                    if (observableField3 != null) {
                        lifeCycleVideoViewConstants = (LifeCycleVideoViewConstants) observableField3.e();
                    } else {
                        lifeCycleVideoViewConstants = null;
                    }
                }
                if ((j2 & 400) != 0) {
                    if (nVar != null) {
                        observableField2 = nVar.R;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 400;
                    R(4, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (nVar != null) {
                            observableFloat = nVar.V;
                        } else {
                            observableFloat = null;
                        }
                        R(5, observableFloat);
                        if (observableFloat != null) {
                            f6 = observableFloat.b;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        f3 = f5;
                        i2 = iIntValue;
                        f4 = f6;
                        aVar = aVarV0;
                        exoPlayerCustomVideoModel = null;
                    } else {
                        if (nVar != null) {
                            observableField = nVar.y;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            f3 = f5;
                            i2 = iIntValue;
                            f4 = f6;
                            exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                            aVar = aVarV0;
                        } else {
                            f3 = f5;
                            i2 = iIntValue;
                            f4 = f6;
                            aVar = aVarV0;
                            exoPlayerCustomVideoModel = null;
                        }
                    }
                } else {
                    j3 = 400;
                }
                if ((j2 & j5) != 0) {
                    if (nVar != null) {
                        observableFloat = nVar.V;
                    } else {
                        observableFloat = null;
                    }
                    R(5, observableFloat);
                    if (observableFloat != null) {
                        f6 = observableFloat.b;
                    }
                }
                if ((j2 & j4) == 0) {
                    f3 = f5;
                    i2 = iIntValue;
                    f4 = f6;
                    aVar = aVarV0;
                    exoPlayerCustomVideoModel = null;
                } else {
                    if (nVar != null) {
                        observableField = nVar.y;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        f3 = f5;
                        i2 = iIntValue;
                        f4 = f6;
                        exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                        aVar = aVarV0;
                    } else {
                        f3 = f5;
                        i2 = iIntValue;
                        f4 = f6;
                        aVar = aVarV0;
                        exoPlayerCustomVideoModel = null;
                    }
                }
            } else {
                j5 = 416;
            }
            if ((j2 & 392) == 0) {
                lifeCycleVideoViewConstants = null;
            } else {
                if (nVar != null) {
                    observableField3 = nVar.z;
                } else {
                    observableField3 = null;
                }
                R(3, observableField3);
                if (observableField3 != null) {
                    lifeCycleVideoViewConstants = (LifeCycleVideoViewConstants) observableField3.e();
                } else {
                    lifeCycleVideoViewConstants = null;
                }
            }
            if ((j2 & 400) != 0) {
                if (nVar != null) {
                    observableField2 = nVar.R;
                } else {
                    observableField2 = null;
                }
                j3 = 400;
                R(4, observableField2);
                if (observableField2 != null) {
                }
                if ((j2 & j5) != 0) {
                    if (nVar != null) {
                        observableFloat = nVar.V;
                    } else {
                        observableFloat = null;
                    }
                    R(5, observableFloat);
                    if (observableFloat != null) {
                        f6 = observableFloat.b;
                    }
                }
                if ((j2 & j4) == 0) {
                    f3 = f5;
                    i2 = iIntValue;
                    f4 = f6;
                    aVar = aVarV0;
                    exoPlayerCustomVideoModel = null;
                } else {
                    if (nVar != null) {
                        observableField = nVar.y;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        f3 = f5;
                        i2 = iIntValue;
                        f4 = f6;
                        exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                        aVar = aVarV0;
                    } else {
                        f3 = f5;
                        i2 = iIntValue;
                        f4 = f6;
                        aVar = aVarV0;
                        exoPlayerCustomVideoModel = null;
                    }
                }
            } else {
                j3 = 400;
            }
            if ((j2 & j5) != 0) {
                if (nVar != null) {
                    observableFloat = nVar.V;
                } else {
                    observableFloat = null;
                }
                R(5, observableFloat);
                if (observableFloat != null) {
                    f6 = observableFloat.b;
                }
            }
            if ((j2 & j4) == 0) {
                f3 = f5;
                i2 = iIntValue;
                f4 = f6;
                aVar = aVarV0;
                exoPlayerCustomVideoModel = null;
            } else {
                if (nVar != null) {
                    observableField = nVar.y;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    f3 = f5;
                    i2 = iIntValue;
                    f4 = f6;
                    exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                    aVar = aVarV0;
                } else {
                    f3 = f5;
                    i2 = iIntValue;
                    f4 = f6;
                    aVar = aVarV0;
                    exoPlayerCustomVideoModel = null;
                }
            }
        } else {
            j3 = 400;
            j4 = 448;
            j5 = 416;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            aVar = null;
            i2 = 0;
            i3 = 0;
            exoPlayerCustomVideoModel = null;
            z = false;
            lifeCycleVideoViewConstants = null;
            oVar = null;
        }
        if ((j2 & 385) != 0) {
            m.j0((DineoutRestaurantListingItemV2) this.w, f2);
        }
        if ((j2 & 386) != 0) {
            m.e0((DineoutRestaurantListingItemV2) this.w, f3);
        }
        if ((j2 & 384) != 0) {
            ((DineoutRestaurantListingItemV2) this.w).setDataModel(aVar);
            ((DineoutRestaurantListingItemV2) this.w).setCardContainerMarginHorizontal(i2);
            if (z.p >= 28) {
                ((MaterialCardView) this.x).setOutlineAmbientShadowColor(i3);
            }
        }
        if ((j2 & 388) != 0) {
            ((DineoutRestaurantListingItemV2) this.w).setFavorite(z);
        }
        if ((j2 & j4) != 0) {
            ((DineoutRestaurantListingItemV2) this.w).setExoPlayerCustomVideoModel(exoPlayerCustomVideoModel);
        }
        if ((j2 & 392) != 0) {
            ((DineoutRestaurantListingItemV2) this.w).setOnExoPlayerCustomVideoViewStateChanged(lifeCycleVideoViewConstants);
        }
        if ((j2 & j5) != 0) {
            ((MaterialCardView) this.x).setCardElevation(f4);
        }
        if ((j2 & j3) != 0) {
            org.slf4j.helpers.g.n0((MaterialCardView) this.x, oVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 256L;
        }
        C();
    }
}
