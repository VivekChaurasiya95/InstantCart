package in.swiggy.android.mxn.databinding;

import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.LargeEntityTileWidget;
import in.swiggy.android.mxn.view.RemoteLottieOrImageView;
import in.swiggy.android.tejas.commons.listing.grid.model.BackgroundInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.reels.v2.BytesDetailOverlayLayout;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends androidx.databinding.z {
    public Object A;
    public Object B;
    public final /* synthetic */ int w;
    public long x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view, int i2) {
        super(4, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
                View view2 = (View) objArrX[3];
                View view3 = (View) objArrX[2];
                super(5, view, gVar);
                this.y = view2;
                this.z = view3;
                this.x = -1L;
                view2.setTag(null);
                ((FrameLayout) objArrX[0]).setTag(null);
                ImageView imageView = (ImageView) objArrX[1];
                this.B = imageView;
                imageView.setTag(null);
                view3.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView = (DlsTextView) objArrX2[2];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX2[1];
                LinearLayout linearLayout = (LinearLayout) objArrX2[0];
                super(2, view, gVar);
                this.y = dlsTextView;
                this.z = dlsTextView2;
                this.A = linearLayout;
                this.x = -1L;
                dlsTextView.setTag(null);
                dlsTextView2.setTag(null);
                linearLayout.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX3 = androidx.databinding.z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView3 = (DlsTextView) objArrX3[2];
                LinearLayout linearLayout2 = (LinearLayout) objArrX3[0];
                DlsTextView dlsTextView4 = (DlsTextView) objArrX3[1];
                super(1, view, gVar);
                this.y = dlsTextView3;
                this.z = linearLayout2;
                this.A = dlsTextView4;
                this.x = -1L;
                dlsTextView3.setTag(null);
                linearLayout2.setTag(null);
                dlsTextView4.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX4 = androidx.databinding.z.x(gVar, view, 2, null, null);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX4[0];
                RemoteLottieOrImageView remoteLottieOrImageView = (RemoteLottieOrImageView) objArrX4[1];
                super(0, view, gVar);
                this.A = constraintLayout;
                this.y = remoteLottieOrImageView;
                this.x = -1L;
                constraintLayout.setTag(null);
                remoteLottieOrImageView.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX5 = androidx.databinding.z.x(gVar, view, 3, null, null);
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX5[1];
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX5[2];
                super(3, view, gVar);
                this.z = dLSLottieAnimationView;
                this.A = dLSLottieAnimationView2;
                this.x = -1L;
                FrameLayout frameLayout = (FrameLayout) objArrX5[0];
                this.y = frameLayout;
                frameLayout.setTag(null);
                dLSLottieAnimationView.setTag(null);
                dLSLottieAnimationView2.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX6 = androidx.databinding.z.x(gVar, view, 2, null, null);
                super(3, view, gVar);
                this.x = -1L;
                MaterialCardView materialCardView = (MaterialCardView) objArrX6[0];
                this.z = materialCardView;
                materialCardView.setTag(null);
                LargeEntityTileWidget largeEntityTileWidget = (LargeEntityTileWidget) objArrX6[1];
                this.A = largeEntityTileWidget;
                largeEntityTileWidget.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX7 = androidx.databinding.z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView5 = (DlsTextView) objArrX7[2];
                super(4, view, gVar);
                this.y = dlsTextView5;
                this.x = -1L;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX7[0];
                this.A = constraintLayout2;
                constraintLayout2.setTag(null);
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX7[1];
                this.B = shimmerFrameLayout;
                shimmerFrameLayout.setTag(null);
                dlsTextView5.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX8 = androidx.databinding.z.x(gVar, view, 4, null, null);
                DlsTextView dlsTextView6 = (DlsTextView) objArrX8[1];
                SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX8[3];
                super(5, view, gVar);
                this.y = dlsTextView6;
                this.z = swiggyTextView;
                this.x = -1L;
                dlsTextView6.setTag(null);
                swiggyTextView.setTag(null);
                ((RelativeLayout) objArrX8[0]).setTag(null);
                SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX8[2];
                this.B = swiggyTextView2;
                swiggyTextView2.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX9 = androidx.databinding.z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView7 = (DlsTextView) objArrX9[2];
                DlsTextView dlsTextView8 = (DlsTextView) objArrX9[1];
                super(1, view, gVar);
                this.y = dlsTextView7;
                this.z = dlsTextView8;
                this.x = -1L;
                ((ConstraintLayout) objArrX9[0]).setTag(null);
                dlsTextView7.setTag(null);
                dlsTextView8.setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX10 = androidx.databinding.z.x(gVar, view, 3, null, null);
                LinearLayout linearLayout3 = (LinearLayout) objArrX10[0];
                DlsTextView dlsTextView9 = (DlsTextView) objArrX10[2];
                DlsTextView dlsTextView10 = (DlsTextView) objArrX10[1];
                super(7, view, gVar);
                this.y = linearLayout3;
                this.z = dlsTextView9;
                this.A = dlsTextView10;
                this.x = -1L;
                linearLayout3.setTag(null);
                dlsTextView9.setTag(null);
                dlsTextView10.setTag(null);
                K(view);
                t();
                break;
            case 11:
                Object[] objArrX11 = androidx.databinding.z.x(gVar, view, 4, null, null);
                ImageView imageView2 = (ImageView) objArrX11[1];
                DlsTextView dlsTextView11 = (DlsTextView) objArrX11[2];
                DlsTextView dlsTextView12 = (DlsTextView) objArrX11[3];
                super(0, view, gVar);
                this.y = imageView2;
                this.z = dlsTextView11;
                this.A = dlsTextView12;
                this.x = -1L;
                imageView2.setTag(null);
                dlsTextView11.setTag(null);
                ((LinearLayout) objArrX11[0]).setTag(null);
                dlsTextView12.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX12 = androidx.databinding.z.x(gVar, view, 4, null, null);
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX12[3];
                DlsTextView dlsTextView13 = (DlsTextView) objArrX12[2];
                super(0, view, gVar);
                this.y = swiggyCommonRecyclerView;
                this.z = dlsTextView13;
                this.x = -1L;
                swiggyCommonRecyclerView.setTag(null);
                dlsTextView13.setTag(null);
                ((LinearLayout) objArrX12[0]).setTag(null);
                CardContainer cardContainer = (CardContainer) objArrX12[1];
                this.B = cardContainer;
                cardContainer.setTag(null);
                K(view);
                t();
                break;
            case 13:
                Object[] objArrX13 = androidx.databinding.z.x(gVar, view, 3, null, null);
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX13[1];
                DlsTextView dlsTextView14 = (DlsTextView) objArrX13[2];
                MaterialCardView materialCardView2 = (MaterialCardView) objArrX13[0];
                super(1, view, gVar);
                this.y = appCompatImageView;
                this.z = dlsTextView14;
                this.A = materialCardView2;
                this.x = -1L;
                appCompatImageView.setTag(null);
                dlsTextView14.setTag(null);
                materialCardView2.setTag(null);
                K(view);
                t();
                break;
            case 14:
                Object[] objArrX14 = androidx.databinding.z.x(gVar, view, 3, null, null);
                super(7, view, gVar);
                this.x = -1L;
                FrameLayout frameLayout2 = (FrameLayout) objArrX14[0];
                this.y = frameLayout2;
                frameLayout2.setTag(null);
                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) objArrX14[1];
                this.A = circularProgressIndicator;
                circularProgressIndicator.setTag(null);
                DlsTextView dlsTextView15 = (DlsTextView) objArrX14[2];
                this.B = dlsTextView15;
                dlsTextView15.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX15 = androidx.databinding.z.x(gVar, view, 4, null, null);
                FrameLayout frameLayout3 = (FrameLayout) objArrX15[2];
                this.y = frameLayout3;
                this.x = -1L;
                ((MaterialCardView) objArrX15[0]).setTag(null);
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX15[1];
                this.A = constraintLayout3;
                constraintLayout3.setTag(null);
                BytesDetailOverlayLayout bytesDetailOverlayLayout = (BytesDetailOverlayLayout) objArrX15[3];
                this.B = bytesDetailOverlayLayout;
                bytesDetailOverlayLayout.setTag(null);
                frameLayout3.setTag(null);
                K(view);
                t();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0178  */
    /* JADX WARN: Code duplicated, block: B:110:0x0192  */
    /* JADX WARN: Code duplicated, block: B:113:0x019f  */
    /* JADX WARN: Code duplicated, block: B:115:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:92:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0155  */
    /* JADX WARN: Code duplicated, block: B:94:0x0157  */
    /* JADX WARN: Code duplicated, block: B:97:0x015e  */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        int i2;
        ObservableField observableField;
        String str;
        int i3;
        String string;
        SpannableString spannableString;
        boolean z;
        String str2;
        String str3;
        String string2;
        String string3;
        long j5;
        long j6;
        ObservableField observableField2;
        int length;
        ObservableInt observableInt;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.orderdetails.viewmodel.j jVar = (in.swiggy.android.orderdetails.viewmodel.j) this.A;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt2 = jVar != null ? jVar.f61241e : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 98) != 0) {
                observableField = jVar != null ? jVar.f61239c : null;
                R(1, observableField);
                str2 = observableField != null ? (String) observableField.e() : null;
                if ((j2 & 100) != 0) {
                    if (jVar != null) {
                        observableField3 = jVar.f61238a;
                    } else {
                        observableField3 = null;
                    }
                    j3 = 128;
                    R(2, observableField3);
                    str = observableField3 != null ? (String) observableField3.e() : null;
                    if ((j2 & 104) == 0) {
                        i3 = 0;
                    } else {
                        if (jVar != null) {
                            observableInt = jVar.f61240d;
                        } else {
                            observableInt = null;
                        }
                        R(3, observableInt);
                        if (observableInt != null) {
                            i3 = observableInt.b;
                        } else {
                            i3 = 0;
                        }
                    }
                    j6 = j2 & 114;
                    if (j6 != 0) {
                        j4 = 256;
                        if (jVar != null) {
                            observableField2 = jVar.b;
                        } else {
                            observableField2 = null;
                        }
                        R(4, observableField2);
                        if (observableField2 != null) {
                            spannableString = (SpannableString) observableField2.e();
                        } else {
                            spannableString = null;
                        }
                        if (spannableString != null) {
                            length = spannableString.length();
                        } else {
                            length = 0;
                        }
                        if (length > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j6 != 0) {
                            if (z) {
                                j2 |= 256;
                            } else {
                                j2 |= j3;
                            }
                        }
                        if ((j2 & 112) != 0) {
                            string = ((SwiggyTextView) this.B).getResources().getString(in.swiggy.android.orderdetails.i.original_price_content_description, spannableString);
                        } else {
                            string = null;
                        }
                    } else {
                        j4 = 256;
                        string = null;
                        spannableString = null;
                        z = false;
                    }
                } else {
                    j3 = 128;
                }
                if ((j2 & 104) == 0) {
                    i3 = 0;
                } else {
                    if (jVar != null) {
                        observableInt = jVar.f61240d;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                }
                j6 = j2 & 114;
                if (j6 != 0) {
                    j4 = 256;
                    if (jVar != null) {
                        observableField2 = jVar.b;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        spannableString = (SpannableString) observableField2.e();
                    } else {
                        spannableString = null;
                    }
                    if (spannableString != null) {
                        length = spannableString.length();
                    } else {
                        length = 0;
                    }
                    if (length > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (j6 != 0) {
                        if (z) {
                            j2 |= 256;
                        } else {
                            j2 |= j3;
                        }
                    }
                    if ((j2 & 112) != 0) {
                        string = ((SwiggyTextView) this.B).getResources().getString(in.swiggy.android.orderdetails.i.original_price_content_description, spannableString);
                    } else {
                        string = null;
                    }
                } else {
                    j4 = 256;
                    string = null;
                    spannableString = null;
                    z = false;
                }
            } else {
                observableField = null;
            }
            if ((j2 & 100) != 0) {
                if (jVar != null) {
                    observableField3 = jVar.f61238a;
                } else {
                    observableField3 = null;
                }
                j3 = 128;
                R(2, observableField3);
                if (observableField3 != null) {
                }
                if ((j2 & 104) == 0) {
                    i3 = 0;
                } else {
                    if (jVar != null) {
                        observableInt = jVar.f61240d;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                }
                j6 = j2 & 114;
                if (j6 != 0) {
                    j4 = 256;
                    if (jVar != null) {
                        observableField2 = jVar.b;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        spannableString = (SpannableString) observableField2.e();
                    } else {
                        spannableString = null;
                    }
                    if (spannableString != null) {
                        length = spannableString.length();
                    } else {
                        length = 0;
                    }
                    if (length > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (j6 != 0) {
                        if (z) {
                            j2 |= 256;
                        } else {
                            j2 |= j3;
                        }
                    }
                    if ((j2 & 112) != 0) {
                        string = ((SwiggyTextView) this.B).getResources().getString(in.swiggy.android.orderdetails.i.original_price_content_description, spannableString);
                    } else {
                        string = null;
                    }
                } else {
                    j4 = 256;
                    string = null;
                    spannableString = null;
                    z = false;
                }
            } else {
                j3 = 128;
            }
            if ((j2 & 104) == 0) {
                i3 = 0;
            } else {
                if (jVar != null) {
                    observableInt = jVar.f61240d;
                } else {
                    observableInt = null;
                }
                R(3, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            j6 = j2 & 114;
            if (j6 != 0) {
                j4 = 256;
                if (jVar != null) {
                    observableField2 = jVar.b;
                } else {
                    observableField2 = null;
                }
                R(4, observableField2);
                if (observableField2 != null) {
                    spannableString = (SpannableString) observableField2.e();
                } else {
                    spannableString = null;
                }
                if (spannableString != null) {
                    length = spannableString.length();
                } else {
                    length = 0;
                }
                if (length > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j6 != 0) {
                    if (z) {
                        j2 |= 256;
                    } else {
                        j2 |= j3;
                    }
                }
                if ((j2 & 112) != 0) {
                    string = ((SwiggyTextView) this.B).getResources().getString(in.swiggy.android.orderdetails.i.original_price_content_description, spannableString);
                } else {
                    string = null;
                }
            } else {
                j4 = 256;
                string = null;
                spannableString = null;
                z = false;
            }
        } else {
            j3 = 128;
            j4 = 256;
            i2 = 0;
            observableField = null;
            str = null;
            i3 = 0;
            string = null;
            spannableString = null;
            z = false;
            str2 = null;
        }
        if ((384 & j2) != 0) {
            if (jVar != null) {
                observableField = jVar.f61239c;
            }
            R(1, observableField);
            if (observableField != null) {
                str2 = (String) observableField.e();
            }
            string2 = (j2 & j3) != 0 ? ((SwiggyTextView) this.z).getResources().getString(in.swiggy.android.orderdetails.i.price_content_description, str2) : null;
            if ((j2 & j4) != 0) {
                string3 = ((SwiggyTextView) this.z).getResources().getString(in.swiggy.android.orderdetails.i.discounted_price_content_description, str2);
                str3 = str2;
            } else {
                str3 = str2;
            }
            j5 = j2 & 114;
            if (j5 != 0) {
                string2 = null;
            } else if (z) {
                string2 = string3;
            }
            if ((j2 & 100) != 0) {
                com.bumptech.glide.d.y0((DlsTextView) this.y, str);
            }
            if ((j2 & 98) != 0) {
                com.bumptech.glide.d.y0((SwiggyTextView) this.z, str3);
            }
            if ((j2 & 104) != 0) {
                ((SwiggyTextView) this.z).setTextColor(i3);
            }
            if (j5 != 0 && androidx.databinding.z.p >= 4) {
                ((SwiggyTextView) this.z).setContentDescription(string2);
            }
            if ((j2 & 97) != 0) {
                ((SwiggyTextView) this.B).setTextColor(i2);
            }
            if ((j2 & 112) != 0) {
                com.bumptech.glide.d.y0((SwiggyTextView) this.B, spannableString);
                if (androidx.databinding.z.p >= 4) {
                    ((SwiggyTextView) this.B).setContentDescription(string);
                }
            }
        }
        str3 = str2;
        string2 = null;
        string3 = null;
        j5 = j2 & 114;
        if (j5 != 0) {
            string2 = null;
        } else if (z) {
            string2 = string3;
        }
        if ((j2 & 100) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.y, str);
        }
        if ((j2 & 98) != 0) {
            com.bumptech.glide.d.y0((SwiggyTextView) this.z, str3);
        }
        if ((j2 & 104) != 0) {
            ((SwiggyTextView) this.z).setTextColor(i3);
        }
        if (j5 != 0) {
            ((SwiggyTextView) this.z).setContentDescription(string2);
        }
        if ((j2 & 97) != 0) {
            ((SwiggyTextView) this.B).setTextColor(i2);
        }
        if ((j2 & 112) != 0) {
            com.bumptech.glide.d.y0((SwiggyTextView) this.B, spannableString);
            if (androidx.databinding.z.p >= 4) {
                ((SwiggyTextView) this.B).setContentDescription(string);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x009a  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:81:0x0100  */
    /* JADX WARN: Code duplicated, block: B:84:0x0108  */
    private final void a0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.span.e eVar2;
        TextStyleV2 textStyleV2;
        String str;
        String str2;
        TextStyleV2 textStyleV3;
        int i2;
        int i3;
        int iF;
        int iF2;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        Integer num;
        ObservableField observableField4;
        ObservableField observableField5;
        Integer num2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.searchresults.didyoumean.a aVar = (in.swiggy.android.searchresults.didyoumean.a) this.B;
        String str3 = null;
        if ((511 & j2) != 0) {
            if ((j2 & 384) == 0 || aVar == null) {
                j4 = 448;
                eVar = null;
                eVar2 = null;
            } else {
                eVar = aVar.f64004h;
                j4 = 448;
                eVar2 = aVar.f64005i;
            }
            if ((j2 & 385) == 0) {
                textStyleV2 = null;
            } else {
                ObservableField observableField6 = aVar != null ? aVar.f64009m : null;
                R(0, observableField6);
                if (observableField6 != null) {
                    textStyleV2 = (TextStyleV2) observableField6.e();
                } else {
                    textStyleV2 = null;
                }
            }
            if ((j2 & 386) != 0) {
                ObservableInt observableInt = aVar != null ? aVar.f64008l : null;
                j5 = 416;
                R(1, observableInt);
                int i4 = observableInt != null ? observableInt.b : 0;
                if ((j2 & 388) != 0) {
                    if (aVar != null) {
                        observableField5 = aVar.q;
                    } else {
                        observableField5 = null;
                    }
                    R(2, observableField5);
                    if (observableField5 != null) {
                        num2 = (Integer) observableField5.e();
                    } else {
                        num2 = null;
                    }
                    iF2 = androidx.databinding.z.F(num2);
                } else {
                    iF2 = 0;
                }
                if ((j2 & 392) != 0) {
                    if (aVar != null) {
                        observableField4 = aVar.f64007k;
                    } else {
                        observableField4 = null;
                    }
                    j6 = 400;
                    R(3, observableField4);
                    if (observableField4 != null) {
                        str2 = (String) observableField4.e();
                    }
                    if ((j2 & j6) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.r;
                        } else {
                            observableField3 = null;
                        }
                        R(4, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableField2 = aVar.n;
                        } else {
                            observableField2 = null;
                        }
                        j3 = 392;
                        R(5, observableField2);
                        if (observableField2 != null) {
                            textStyleV3 = (TextStyleV2) observableField2.e();
                        }
                        if ((j2 & j4) != 0) {
                            if (aVar != null) {
                                observableField = aVar.f64006j;
                            } else {
                                observableField = null;
                            }
                            R(6, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                            }
                        }
                        i2 = i4;
                        i3 = iF2;
                        str = str3;
                    } else {
                        j3 = 392;
                    }
                    textStyleV3 = null;
                    if ((j2 & j4) != 0) {
                        if (aVar != null) {
                            observableField = aVar.f64006j;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                        }
                    }
                    i2 = i4;
                    i3 = iF2;
                    str = str3;
                } else {
                    j6 = 400;
                }
                str2 = null;
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.r;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.n;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 392;
                    R(5, observableField2);
                    if (observableField2 != null) {
                        textStyleV3 = (TextStyleV2) observableField2.e();
                    }
                    if ((j2 & j4) != 0) {
                        if (aVar != null) {
                            observableField = aVar.f64006j;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                        }
                    }
                    i2 = i4;
                    i3 = iF2;
                    str = str3;
                } else {
                    j3 = 392;
                }
                textStyleV3 = null;
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableField = aVar.f64006j;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    }
                }
                i2 = i4;
                i3 = iF2;
                str = str3;
            } else {
                j5 = 416;
            }
            if ((j2 & 388) != 0) {
                if (aVar != null) {
                    observableField5 = aVar.q;
                } else {
                    observableField5 = null;
                }
                R(2, observableField5);
                if (observableField5 != null) {
                    num2 = (Integer) observableField5.e();
                } else {
                    num2 = null;
                }
                iF2 = androidx.databinding.z.F(num2);
            } else {
                iF2 = 0;
            }
            if ((j2 & 392) != 0) {
                if (aVar != null) {
                    observableField4 = aVar.f64007k;
                } else {
                    observableField4 = null;
                }
                j6 = 400;
                R(3, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.e();
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.r;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.n;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 392;
                    R(5, observableField2);
                    if (observableField2 != null) {
                        textStyleV3 = (TextStyleV2) observableField2.e();
                    }
                    if ((j2 & j4) != 0) {
                        if (aVar != null) {
                            observableField = aVar.f64006j;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                        }
                    }
                    i2 = i4;
                    i3 = iF2;
                    str = str3;
                } else {
                    j3 = 392;
                }
                textStyleV3 = null;
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableField = aVar.f64006j;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    }
                }
                i2 = i4;
                i3 = iF2;
                str = str3;
            } else {
                j6 = 400;
            }
            str2 = null;
            if ((j2 & j6) != 0) {
                if (aVar != null) {
                    observableField3 = aVar.r;
                } else {
                    observableField3 = null;
                }
                R(4, observableField3);
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & j5) != 0) {
                if (aVar != null) {
                    observableField2 = aVar.n;
                } else {
                    observableField2 = null;
                }
                j3 = 392;
                R(5, observableField2);
                if (observableField2 != null) {
                    textStyleV3 = (TextStyleV2) observableField2.e();
                }
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableField = aVar.f64006j;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    }
                }
                i2 = i4;
                i3 = iF2;
                str = str3;
            } else {
                j3 = 392;
            }
            textStyleV3 = null;
            if ((j2 & j4) != 0) {
                if (aVar != null) {
                    observableField = aVar.f64006j;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                }
            }
            i2 = i4;
            i3 = iF2;
            str = str3;
        } else {
            j3 = 392;
            j4 = 448;
            j5 = 416;
            j6 = 400;
            eVar = null;
            eVar2 = null;
            textStyleV2 = null;
            str = null;
            str2 = null;
            textStyleV3 = null;
            i2 = 0;
            i3 = 0;
            iF = 0;
        }
        if ((j2 & 388) != 0) {
            in.swiggy.android.network.interceptors.v.F((LinearLayout) this.y, i3);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.U((DlsTextView) this.z, textStyleV3);
        }
        if ((j2 & 384) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.z, eVar2);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.A, eVar);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.network.interceptors.v.F((DlsTextView) this.z, iF);
        }
        if ((j2 & j3) != 0 && androidx.databinding.z.p >= 4) {
            ((DlsTextView) this.z).setContentDescription(str2);
        }
        if ((j2 & 386) != 0) {
            kotlin.jvm.internal.m.d((DlsTextView) this.z, i2);
        }
        if ((j2 & 385) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.U((DlsTextView) this.A, textStyleV2);
        }
        if ((j2 & j4) == 0 || androidx.databinding.z.p < 4) {
            return;
        }
        ((DlsTextView) this.A).setContentDescription(str);
    }

    private final void c0() {
        long j2;
        String str;
        Drawable drawable;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.web.intentChooser.e eVar = (in.swiggy.android.web.intentChooser.e) this.B;
        long j3 = 7 & j2;
        int i2 = 0;
        Drawable drawable2 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || eVar == null) {
                str = null;
                drawable = null;
            } else {
                str = eVar.f68572a;
                drawable = eVar.b;
            }
            ObservableInt observableInt = eVar != null ? eVar.f68574d : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            drawable2 = drawable;
        } else {
            str = null;
        }
        if ((j2 & 6) != 0) {
            ((AppCompatImageView) this.y).setImageDrawable(drawable2);
            com.bumptech.glide.d.y0((DlsTextView) this.z, str);
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.k0(i2, (MaterialCardView) this.A);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 3:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 4:
                return false;
            case 5:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 6:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 7:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 8:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 9:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 10:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 11:
                return false;
            case 12:
                return false;
            case 13:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            default:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.feature.reels.b) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.mxn.grid.nativemxn.u) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.mxn.grid.nativemxn.u) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.mxn.feature.home.textbox.a) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.f) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.mxn.feature.habitforming.p) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.orderdetails.viewmodel.g) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.orderdetails.viewmodel.j) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.searchlanding.recents.c) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.searchresults.didyoumean.a) obj;
                synchronized (this) {
                    this.x |= 128;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.d) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.track.v4.viewmodels.widgetvm.u) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.web.intentChooser.e) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.clustercard.itemwidget.z) obj;
                synchronized (this) {
                    this.x |= 128;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0283  */
    /* JADX WARN: Code duplicated, block: B:177:0x0286  */
    /* JADX WARN: Code duplicated, block: B:180:0x028c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0293  */
    /* JADX WARN: Code duplicated, block: B:207:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:216:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:225:0x030e  */
    /* JADX WARN: Code duplicated, block: B:277:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:286:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:295:0x0412  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:332:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    /* JADX WARN: Code duplicated, block: B:449:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:458:0x0701  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:497:0x079a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:498:0x079c  */
    /* JADX WARN: Code duplicated, block: B:499:0x079f  */
    /* JADX WARN: Code duplicated, block: B:502:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:503:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:506:0x07b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:507:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:508:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:511:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:512:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:515:0x07cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:516:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:517:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:520:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:521:0x07de  */
    /* JADX WARN: Code duplicated, block: B:524:0x07e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:525:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:526:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:529:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:531:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:611:0x095d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d5 A[PHI: r11
  0x00d5: PHI (r11v53 long) = (r11v51 long), (r11v55 long) binds: [B:50:0x00b7, B:63:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ee  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        boolean z;
        in.swiggy.dls.componentkit.reels.v2.c cVar;
        int i3;
        in.swiggy.android.widget.commons.bindingadapters.a aVar;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        String str;
        in.swiggy.android.widget.commons.helpers.a aVar2;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        int i6;
        in.swiggy.android.widget.commons.helpers.a aVar3;
        String str2;
        boolean z4;
        int i7;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        long j4;
        float opacity;
        String str3;
        int i8;
        int i9;
        LayerDrawable layerDrawable;
        boolean enableBlur;
        LayerDrawable layerDrawable2;
        int i10;
        ObservableInt observableInt;
        ObservableField observableField2;
        ObservableInt observableInt2;
        ObservableField observableField3;
        ObservableField observableField4;
        GridLayout gridLayout;
        long j5;
        DoTextInfoV2 doTextInfoV2;
        DoTextInfoV2 doTextInfoV3;
        long j6;
        ThemeType themeType;
        LabelFont labelFont;
        String str4;
        TextColor textColor;
        String str5;
        TextColor textColor2;
        boolean z5;
        LabelFont labelFont2;
        int iF;
        Integer num;
        long j7;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        float f2;
        float f3;
        float f4;
        float f5;
        long j8;
        int i11;
        boolean z6;
        String str6;
        int i12;
        in.swiggy.android.mxn.feature.habitforming.o oVar;
        Drawable drawable;
        String str7;
        in.swiggy.android.menupage.service.a aVar4;
        String str8;
        Pair pair;
        String str9;
        in.swiggy.android.mxn.feature.habitforming.o oVar2;
        String str10;
        Pair pair2;
        int iF2;
        long j9;
        float f6;
        float f7;
        int i13;
        com.google.android.material.shape.o oVar3;
        q1 q1Var;
        in.swiggy.android.mxn.feature.dineout.entityTile.model.a aVar5;
        int iT0;
        int iR0;
        float fFloatValue;
        float fFloatValue2;
        float f8;
        com.google.android.material.shape.o oVar4;
        long j10;
        boolean z7;
        boolean z8;
        String str11;
        long j11;
        String str12;
        String str13;
        c1 c1Var;
        ObservableField observableField5;
        in.swiggy.android.customisationsheets.sheets.ui.f fVar;
        long j12;
        String str14;
        String str15;
        Drawable drawable2;
        long j13;
        String str16;
        ArrayList arrayList;
        in.swiggy.android.dls.cardcontainer.a aVar6;
        long j14;
        long j15;
        long j16;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        String str17;
        int i20;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        long j17 = 49;
        int iF3 = 0;
        int i21 = 1;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.reels.b bVar = (in.swiggy.android.mxn.feature.reels.b) this.z;
                if ((j2 & 63) != 0) {
                    if ((j2 & 50) != 0) {
                        if (bVar != null) {
                            i4 = bVar.K;
                            i6 = bVar.J;
                            aVar3 = bVar.U;
                            str2 = bVar.c1;
                            sharedPreferences2 = bVar.I;
                            j3 = 48;
                            observableField = bVar.W;
                        } else {
                            j3 = 48;
                            sharedPreferences2 = null;
                            i4 = 0;
                            i6 = 0;
                            aVar3 = null;
                            str2 = null;
                            observableField = null;
                        }
                        R(1, observableField);
                        aVar = observableField != null ? (in.swiggy.android.widget.commons.bindingadapters.a) observableField.e() : null;
                    } else {
                        j3 = 48;
                        sharedPreferences2 = null;
                        aVar = null;
                        i4 = 0;
                        i6 = 0;
                        aVar3 = null;
                        str2 = null;
                    }
                    if ((j2 & 49) != 0) {
                        if (bVar != null) {
                            int i22 = bVar.O;
                            observableBoolean2 = bVar.V;
                            i7 = i22;
                        } else {
                            observableBoolean2 = null;
                            i7 = 0;
                        }
                        z4 = false;
                        R(0, observableBoolean2);
                        z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                    } else {
                        z4 = false;
                        z2 = false;
                        i7 = 0;
                    }
                    in.swiggy.dls.componentkit.reels.v2.c cVarJ = ((j2 & j3) == 0 || bVar == null) ? null : bVar.j(z4);
                    if ((j2 & 56) != 0) {
                        if (bVar != null) {
                            int i23 = bVar.Z;
                            observableBoolean = bVar.Y;
                            i5 = i23;
                        } else {
                            observableBoolean = null;
                            i5 = 0;
                        }
                        R(3, observableBoolean);
                        z = observableBoolean != null ? observableBoolean.b : false;
                    } else {
                        j17 = 49;
                        z = false;
                        i5 = 0;
                    }
                    if ((j2 & 52) == 0) {
                        sharedPreferences = sharedPreferences2;
                        i3 = i6;
                        aVar2 = aVar3;
                        str = str2;
                        cVar = cVarJ;
                        i2 = i7;
                        z3 = false;
                    } else {
                        ObservableBoolean observableBoolean3 = bVar != null ? bVar.G : null;
                        R(2, observableBoolean3);
                        if (observableBoolean3 != null) {
                            sharedPreferences = sharedPreferences2;
                            z3 = observableBoolean3.b;
                            i3 = i6;
                            aVar2 = aVar3;
                            str = str2;
                            cVar = cVarJ;
                            i2 = i7;
                        } else {
                            sharedPreferences = sharedPreferences2;
                            i3 = i6;
                            aVar2 = aVar3;
                            str = str2;
                            cVar = cVarJ;
                            i2 = i7;
                            z3 = false;
                        }
                    }
                } else {
                    j17 = 49;
                    j3 = 48;
                    i2 = 0;
                    z = false;
                    cVar = null;
                    i3 = 0;
                    aVar = null;
                    i4 = 0;
                    z2 = false;
                    i5 = 0;
                    z3 = false;
                    str = null;
                    aVar2 = null;
                    sharedPreferences = null;
                }
                if ((j2 & j3) != 0) {
                    kotlin.jvm.internal.m.k0(i3, (ConstraintLayout) this.A);
                    kotlin.jvm.internal.m.c0(i4, (ConstraintLayout) this.A);
                    ((BytesDetailOverlayLayout) this.B).setDataModel(cVar);
                }
                if ((j2 & 56) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.b(i5, (ConstraintLayout) this.A, z);
                }
                if ((j2 & 52) != 0) {
                    BytesDetailOverlayLayout bytesDetailOverlayLayout = (BytesDetailOverlayLayout) this.B;
                    bytesDetailOverlayLayout.getClass();
                    bytesDetailOverlayLayout.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80407g.setIcon(z3 ? Icon.UNMUTE_24_DP : Icon.MUTE_24_DP);
                }
                if ((j2 & 50) != 0) {
                    FrameLayout frameLayout = (FrameLayout) this.y;
                    frameLayout.getClass();
                    aVar.getClass();
                    aVar2.getClass();
                    str.getClass();
                    sharedPreferences.getClass();
                    if (aVar.f69519a) {
                        ViewParent parent = frameLayout.getParent();
                        ViewParent parent2 = parent != null ? parent.getParent() : null;
                        MaterialCardView materialCardView = parent2 instanceof MaterialCardView ? (MaterialCardView) parent2 : null;
                        if (materialCardView != null) {
                            Object tag = materialCardView.getTag(-125);
                            Integer num2 = tag instanceof Integer ? (Integer) tag : null;
                            if (num2 != null && num2.intValue() == aVar.b) {
                                Object tag2 = frameLayout.getTag(in.swiggy.android.commonsui.ui.n.add_item);
                                StyledPlayerView styledPlayerView = tag2 instanceof StyledPlayerView ? (StyledPlayerView) tag2 : null;
                                if (styledPlayerView != null) {
                                    in.swiggy.android.dovoucher.di.a.z(aVar2, str, styledPlayerView, i3, i4, sharedPreferences);
                                } else {
                                    frameLayout.post(new in.swiggy.android.feature.filters.a(frameLayout, aVar2, str, i3, i4, sharedPreferences));
                                }
                            }
                        }
                    }
                }
                if ((j2 & j17) != 0) {
                    in.swiggy.android.dovoucher.di.a.s((FrameLayout) this.y, z2, i2);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j4 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) this.A;
                if ((127 & j4) != 0) {
                    if ((j4 & 97) != 0) {
                        if (uVar != null) {
                            observableField4 = uVar.o3;
                            gridLayout = uVar.T;
                        } else {
                            observableField4 = null;
                            gridLayout = null;
                        }
                        R(0, observableField4);
                        str3 = observableField4 != null ? (String) observableField4.e() : null;
                        BackgroundInfo backGroundInfo = gridLayout != null ? gridLayout.getBackGroundInfo() : null;
                        if (backGroundInfo != null) {
                            enableBlur = backGroundInfo.getEnableBlur();
                            opacity = backGroundInfo.getOpacity();
                        }
                        if ((j4 & 98) == 0) {
                            layerDrawable = null;
                        } else {
                            if (uVar != null) {
                                observableField3 = uVar.t3;
                            } else {
                                observableField3 = null;
                            }
                            R(1, observableField3);
                            if (observableField3 != null) {
                                layerDrawable = (LayerDrawable) observableField3.e();
                            } else {
                                layerDrawable = null;
                            }
                        }
                        if ((j4 & 100) == 0) {
                            i10 = 0;
                        } else {
                            if (uVar != null) {
                                observableInt2 = uVar.s3;
                            } else {
                                observableInt2 = null;
                            }
                            R(2, observableInt2);
                            if (observableInt2 != null) {
                                i10 = observableInt2.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j4 & 104) == 0) {
                            layerDrawable2 = null;
                        } else {
                            if (uVar != null) {
                                observableField2 = uVar.u3;
                            } else {
                                observableField2 = null;
                            }
                            R(3, observableField2);
                            if (observableField2 != null) {
                                layerDrawable2 = (LayerDrawable) observableField2.e();
                            } else {
                                layerDrawable2 = null;
                            }
                        }
                        if ((j4 & 112) == 0) {
                            i8 = 0;
                        } else {
                            if (uVar != null) {
                                observableInt = uVar.r3;
                            } else {
                                observableInt = null;
                            }
                            R(4, observableInt);
                            if (observableInt != null) {
                                i8 = observableInt.b;
                            } else {
                                i8 = 0;
                            }
                        }
                        i9 = i10;
                    } else {
                        str3 = null;
                    }
                    opacity = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    enableBlur = false;
                    if ((j4 & 98) == 0) {
                        layerDrawable = null;
                    } else {
                        if (uVar != null) {
                            observableField3 = uVar.t3;
                        } else {
                            observableField3 = null;
                        }
                        R(1, observableField3);
                        if (observableField3 != null) {
                            layerDrawable = (LayerDrawable) observableField3.e();
                        } else {
                            layerDrawable = null;
                        }
                    }
                    if ((j4 & 100) == 0) {
                        i10 = 0;
                    } else {
                        if (uVar != null) {
                            observableInt2 = uVar.s3;
                        } else {
                            observableInt2 = null;
                        }
                        R(2, observableInt2);
                        if (observableInt2 != null) {
                            i10 = observableInt2.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j4 & 104) == 0) {
                        layerDrawable2 = null;
                    } else {
                        if (uVar != null) {
                            observableField2 = uVar.u3;
                        } else {
                            observableField2 = null;
                        }
                        R(3, observableField2);
                        if (observableField2 != null) {
                            layerDrawable2 = (LayerDrawable) observableField2.e();
                        } else {
                            layerDrawable2 = null;
                        }
                    }
                    if ((j4 & 112) == 0) {
                        i8 = 0;
                    } else {
                        if (uVar != null) {
                            observableInt = uVar.r3;
                        } else {
                            observableInt = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            i8 = observableInt.b;
                        } else {
                            i8 = 0;
                        }
                    }
                    i9 = i10;
                } else {
                    opacity = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    str3 = null;
                    i8 = 0;
                    i9 = 0;
                    layerDrawable = null;
                    enableBlur = false;
                    layerDrawable2 = null;
                }
                if ((104 & j4) != 0) {
                    in.swiggy.android.mxn.bindingadapters.c0.h((View) this.y, layerDrawable2);
                }
                if ((j4 & 100) != 0) {
                    com.facebook.appevents.c.k0((View) this.y, i9);
                }
                if ((j4 & 97) != 0) {
                    ImageView imageView = (ImageView) this.B;
                    Boolean boolValueOf = Boolean.valueOf(enableBlur);
                    int i24 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                    imageView.getClass();
                    if (str3 == null || StringsKt.T(str3)) {
                        imageView.setImageDrawable(null);
                    } else {
                        com.bumptech.glide.l lVarT = com.bumptech.glide.c.d(imageView.getContext()).t(str3);
                        lVarT.getClass();
                        if (boolValueOf.equals(Boolean.TRUE)) {
                            lVarT.G(new in.swiggy.android.commonsui.glide.transformations.blur.a(imageView.getContext(), 15, 3));
                        }
                        imageView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        lVarT.P(imageView);
                        imageView.animate().alpha(opacity).setDuration(900L).start();
                    }
                }
                if ((j4 & 98) != 0) {
                    in.swiggy.android.mxn.bindingadapters.c0.h((View) this.z, layerDrawable);
                }
                if ((j4 & 112) != 0) {
                    com.facebook.appevents.c.k0((View) this.z, i8);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j5 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.grid.nativemxn.u uVar2 = (in.swiggy.android.mxn.grid.nativemxn.u) this.B;
                if ((15 & j5) != 0) {
                    if ((j5 & 13) == 0) {
                        doTextInfoV3 = null;
                    } else {
                        ObservableField observableField6 = uVar2 != null ? uVar2.p3 : null;
                        R(0, observableField6);
                        if (observableField6 != null) {
                            doTextInfoV3 = (DoTextInfoV2) observableField6.e();
                        } else {
                            doTextInfoV3 = null;
                        }
                    }
                    if ((j5 & 14) == 0) {
                        doTextInfoV2 = null;
                    } else {
                        ObservableField observableField7 = uVar2 != null ? uVar2.q3 : null;
                        R(1, observableField7);
                        if (observableField7 != null) {
                            doTextInfoV2 = (DoTextInfoV2) observableField7.e();
                        } else {
                            doTextInfoV2 = null;
                        }
                    }
                } else {
                    doTextInfoV2 = null;
                    doTextInfoV3 = null;
                }
                if ((j5 & 14) != 0) {
                    in.swiggy.android.menupage.fragment.g.F((DlsTextView) this.y, doTextInfoV2);
                }
                if ((j5 & 13) != 0) {
                    in.swiggy.android.menupage.fragment.g.F((DlsTextView) this.z, doTextInfoV3);
                }
                if ((j5 & 8) != 0) {
                    LinearLayout linearLayout = (LinearLayout) this.A;
                    int i25 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                    linearLayout.getClass();
                    linearLayout.post(new com.swiggy.android.dw.renderer.view.utils.video.a(linearLayout, 16));
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j6 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.home.textbox.a aVar7 = (in.swiggy.android.mxn.feature.home.textbox.a) this.B;
                long j18 = j6 & 7;
                if (j18 != 0) {
                    if ((j6 & 6) != 0) {
                        if (aVar7 != null) {
                            labelFont = aVar7.r;
                            str4 = aVar7.o;
                            textColor = aVar7.s;
                            str5 = aVar7.p;
                            textColor2 = aVar7.t;
                            z5 = aVar7.u;
                            labelFont2 = aVar7.q;
                            num = aVar7.v;
                        } else {
                            labelFont = null;
                            str4 = null;
                            textColor = null;
                            str5 = null;
                            textColor2 = null;
                            z5 = false;
                            labelFont2 = null;
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        labelFont = null;
                        str4 = null;
                        textColor = null;
                        str5 = null;
                        textColor2 = null;
                        z5 = false;
                        labelFont2 = null;
                        iF = 0;
                    }
                    ObservableField observableField8 = aVar7 != null ? aVar7.n : null;
                    R(0, observableField8);
                    themeType = observableField8 != null ? (ThemeType) observableField8.e() : null;
                } else {
                    themeType = null;
                    labelFont = null;
                    str4 = null;
                    textColor = null;
                    str5 = null;
                    textColor2 = null;
                    z5 = false;
                    labelFont2 = null;
                    iF = 0;
                }
                if ((j6 & 6) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.y, str5);
                    ((DlsTextView) this.y).setTextColor(textColor2);
                    in.swiggy.android.mvvm.bindingadapters.b.l0((DlsTextView) this.y, labelFont);
                    com.facebook.appevents.c.z0((DlsTextView) this.y, z5);
                    in.swiggy.android.network.interceptors.v.F((LinearLayout) this.z, iF);
                    com.bumptech.glide.d.y0((DlsTextView) this.A, str4);
                    ((DlsTextView) this.A).setTextColor(textColor);
                    in.swiggy.android.mvvm.bindingadapters.b.l0((DlsTextView) this.A, labelFont2);
                }
                if (j18 != 0) {
                    DlsTextView dlsTextView = (DlsTextView) this.y;
                    if (themeType != null && dlsTextView != null) {
                        dlsTextView.C(themeType);
                    }
                    DlsTextView dlsTextView2 = (DlsTextView) this.A;
                    if (themeType == null || dlsTextView2 == null) {
                        return;
                    }
                    dlsTextView2.C(themeType);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j7 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.f fVar2 = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.f) this.z;
                long j19 = j7 & 3;
                if (j19 == 0 || fVar2 == null) {
                    gVar = null;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    float f9 = fVar2.F;
                    in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2 = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.B;
                    if (gVar2 == null) {
                        gVar2 = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(26);
                        this.B = gVar2;
                    }
                    gVar = gVar2;
                    gVar.b = fVar2;
                    f2 = f9;
                    f3 = fVar2.E;
                    f4 = fVar2.D;
                    f5 = fVar2.C;
                }
                if (j19 != 0) {
                    com.facebook.appevents.c.o0((ConstraintLayout) this.A, gVar);
                    androidx.compose.foundation.text.contextmenu.internal.z.N((ConstraintLayout) this.A, f2, f3, f4, f5, 0);
                    RemoteLottieOrImageView remoteLottieOrImageView = (RemoteLottieOrImageView) this.y;
                    int i26 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                    remoteLottieOrImageView.getClass();
                    remoteLottieOrImageView.l(fVar2);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j8 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.habitforming.p pVar = (in.swiggy.android.mxn.feature.habitforming.p) this.B;
                if ((j8 & 31) != 0) {
                    if ((j8 & 24) == 0 || pVar == null) {
                        str9 = null;
                        oVar2 = null;
                        str10 = null;
                        drawable = null;
                        str7 = null;
                        aVar4 = null;
                    } else {
                        str9 = pVar.f58933k;
                        oVar2 = pVar.o;
                        str10 = pVar.f58934l;
                        drawable = (Drawable) pVar.f58929g.getF87262a();
                        str7 = pVar.f58930h;
                        aVar4 = pVar.n;
                    }
                    if ((j8 & 25) == 0) {
                        pair2 = null;
                    } else {
                        ObservableField observableField9 = pVar != null ? pVar.f58935m : null;
                        R(0, observableField9);
                        if (observableField9 != null) {
                            pair2 = (Pair) observableField9.e();
                        } else {
                            pair2 = null;
                        }
                    }
                    if ((j8 & 26) != 0) {
                        ObservableField observableField10 = pVar != null ? pVar.p : null;
                        R(1, observableField10);
                        iF2 = androidx.databinding.z.F(observableField10 != null ? (Integer) observableField10.e() : null);
                    } else {
                        iF2 = 0;
                    }
                    long j20 = j8 & 28;
                    if (j20 != 0) {
                        ObservableBoolean observableBoolean4 = pVar != null ? pVar.f58932j : null;
                        R(2, observableBoolean4);
                        boolean z9 = observableBoolean4 != null ? observableBoolean4.b : false;
                        if (j20 != 0) {
                            j8 |= z9 ? 64L : 32L;
                        }
                        String str18 = str10;
                        oVar = oVar2;
                        i12 = iF2;
                        pair = pair2;
                        str8 = str18;
                        str6 = str9;
                        z6 = z9;
                        i11 = z9 ? 8 : 0;
                    } else {
                        String str19 = str10;
                        oVar = oVar2;
                        i12 = iF2;
                        pair = pair2;
                        str8 = str19;
                        str6 = str9;
                        i11 = 0;
                        z6 = false;
                    }
                } else {
                    i11 = 0;
                    z6 = false;
                    str6 = null;
                    i12 = 0;
                    oVar = null;
                    drawable = null;
                    str7 = null;
                    aVar4 = null;
                    str8 = null;
                    pair = null;
                }
                if ((j8 & 26) != 0) {
                    kotlin.jvm.internal.m.d((FrameLayout) this.y, i12);
                }
                if ((j8 & 24) != 0) {
                    com.facebook.appevents.c.o0((FrameLayout) this.y, oVar);
                    _COROUTINE.a.F((DLSLottieAnimationView) this.z, str6, drawable, str7);
                    DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) this.A;
                    dLSLottieAnimationView.getClass();
                    dLSLottieAnimationView.c(new in.swiggy.android.mvvm.home.services.h(i21, dLSLottieAnimationView, aVar4));
                    _COROUTINE.a.F((DLSLottieAnimationView) this.A, str8, drawable, str7);
                }
                if ((j8 & 28) != 0) {
                    kotlin.jvm.internal.m.d((DLSLottieAnimationView) this.z, i11);
                    com.facebook.appevents.c.z0((DLSLottieAnimationView) this.A, z6);
                }
                if ((j8 & 25) != 0) {
                    _COROUTINE.a.G((DLSLottieAnimationView) this.z, pair);
                    _COROUTINE.a.G((DLSLottieAnimationView) this.A, pair);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j9 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k kVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k) this.y;
                if ((j9 & 31) != 0) {
                    if ((j9 & 24) == 0 || kVar == null) {
                        iT0 = 0;
                        iR0 = 0;
                        fFloatValue2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        q1Var = null;
                        aVar5 = null;
                        fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        fFloatValue2 = ((Number) kVar.J.getF87262a()).floatValue();
                        q1Var = (q1) this.B;
                        if (q1Var == null) {
                            q1Var = new q1(i21);
                            this.B = q1Var;
                        }
                        q1Var.b = kVar;
                        aVar5 = (in.swiggy.android.mxn.feature.dineout.entityTile.model.a) kVar.A0.getF87262a();
                        iT0 = kVar.T0();
                        iR0 = kVar.R0();
                        fFloatValue = ((Number) kVar.K.getF87262a()).floatValue();
                    }
                    if ((j9 & 25) == 0) {
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        ObservableFloat observableFloat = kVar != null ? kVar.c0 : null;
                        R(0, observableFloat);
                        if (observableFloat != null) {
                            f8 = observableFloat.b;
                        } else {
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                    }
                    if ((j9 & 26) == 0) {
                        oVar4 = null;
                    } else {
                        ObservableField observableField11 = kVar != null ? kVar.Y : null;
                        R(1, observableField11);
                        if (observableField11 != null) {
                            oVar4 = (com.google.android.material.shape.o) observableField11.e();
                        } else {
                            oVar4 = null;
                        }
                    }
                    if ((j9 & 28) == 0) {
                        f7 = f8;
                        f6 = fFloatValue2;
                        oVar3 = oVar4;
                        i13 = 0;
                    } else {
                        ObservableInt observableInt5 = kVar != null ? kVar.Z : null;
                        R(2, observableInt5);
                        if (observableInt5 != null) {
                            f7 = f8;
                            f6 = fFloatValue2;
                            oVar3 = oVar4;
                            i13 = observableInt5.b;
                        } else {
                            f7 = f8;
                            f6 = fFloatValue2;
                            oVar3 = oVar4;
                            i13 = 0;
                        }
                    }
                } else {
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i13 = 0;
                    oVar3 = null;
                    q1Var = null;
                    aVar5 = null;
                    iT0 = 0;
                    iR0 = 0;
                    fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j9 & 28) != 0) {
                    ((MaterialCardView) this.z).setCardBackgroundColor(i13);
                }
                if ((j9 & 26) != 0) {
                    org.slf4j.helpers.g.n0((MaterialCardView) this.z, oVar3);
                }
                if ((j9 & 24) != 0) {
                    kotlin.jvm.internal.m.k0(iT0, (LargeEntityTileWidget) this.A);
                    kotlin.jvm.internal.m.c0(iR0, (LargeEntityTileWidget) this.A);
                    kotlin.jvm.internal.m.i0((LargeEntityTileWidget) this.A, f6);
                    kotlin.jvm.internal.m.f0((LargeEntityTileWidget) this.A, f6);
                    kotlin.jvm.internal.m.e0((LargeEntityTileWidget) this.A, fFloatValue);
                    ((LargeEntityTileWidget) this.A).setDataModel(aVar5);
                    ((LargeEntityTileWidget) this.A).setPostMuteIconClick(q1Var);
                    ((LargeEntityTileWidget) this.A).setVm(kVar);
                }
                if ((j9 & 25) != 0) {
                    kotlin.jvm.internal.m.j0((LargeEntityTileWidget) this.A, f7);
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j10 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.orderdetails.viewmodel.g gVar3 = (in.swiggy.android.orderdetails.viewmodel.g) this.z;
                if ((63 & j10) != 0) {
                    if ((j10 & 49) == 0) {
                        str11 = null;
                    } else {
                        ObservableField observableField12 = gVar3 != null ? gVar3.f61222a : null;
                        R(0, observableField12);
                        if (observableField12 != null) {
                            str11 = (String) observableField12.e();
                        } else {
                            str11 = null;
                        }
                    }
                    if ((j10 & 50) == 0) {
                        z8 = false;
                    } else {
                        ObservableBoolean observableBoolean5 = gVar3 != null ? gVar3.f61223c : null;
                        R(1, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z8 = observableBoolean5.b;
                        } else {
                            z8 = false;
                        }
                    }
                    if ((j10 & 52) == 0) {
                        z7 = false;
                    } else {
                        ObservableBoolean observableBoolean6 = gVar3 != null ? gVar3.f61224d : null;
                        R(2, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z7 = observableBoolean6.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j10 & 56) != 0) {
                        ObservableField observableField13 = gVar3 != null ? gVar3.b : null;
                        R(3, observableField13);
                        iF3 = androidx.databinding.z.F(observableField13 != null ? (Integer) observableField13.e() : null);
                    }
                } else {
                    z7 = false;
                    z8 = false;
                    str11 = null;
                }
                if ((j10 & 56) != 0) {
                    kotlin.jvm.internal.m.X((ConstraintLayout) this.A, iF3);
                }
                if ((j10 & 49) != 0) {
                    if (androidx.databinding.z.p >= 4) {
                        ((ConstraintLayout) this.A).setContentDescription(str11);
                    }
                    ((DlsTextView) this.y).setText(str11);
                }
                if ((j10 & 50) != 0) {
                    ((ShimmerFrameLayout) this.B).setContentLoading(z8);
                }
                if ((j10 & 52) != 0) {
                    ((ShimmerFrameLayout) this.B).setClearAnimationListeners(z7);
                    return;
                }
                return;
            case 8:
                Z();
                return;
            case 9:
                synchronized (this) {
                    j11 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.searchlanding.recents.c cVar2 = (in.swiggy.android.searchlanding.recents.c) this.A;
                long j21 = j11 & 7;
                if (j21 != 0) {
                    if ((j11 & 6) != 0) {
                        if (cVar2 != null) {
                            str13 = cVar2.f63736d;
                            fVar = cVar2.f63738f;
                        } else {
                            str13 = null;
                            fVar = null;
                        }
                        if (fVar != null) {
                            c1Var = (c1) this.B;
                            if (c1Var == null) {
                                c1Var = new c1(22);
                                this.B = c1Var;
                            }
                            c1Var.b = fVar;
                        }
                        if (cVar2 != null) {
                            observableField5 = cVar2.f63737e;
                        } else {
                            observableField5 = null;
                        }
                        R(0, observableField5);
                        if (observableField5 != null) {
                            str12 = (String) observableField5.e();
                        } else {
                            str12 = null;
                        }
                    } else {
                        str13 = null;
                    }
                    c1Var = null;
                    if (cVar2 != null) {
                        observableField5 = cVar2.f63737e;
                    } else {
                        observableField5 = null;
                    }
                    R(0, observableField5);
                    if (observableField5 != null) {
                        str12 = (String) observableField5.e();
                    } else {
                        str12 = null;
                    }
                } else {
                    str12 = null;
                    str13 = null;
                    c1Var = null;
                }
                if ((j11 & 6) != 0) {
                    com.facebook.appevents.c.o0((DlsTextView) this.y, c1Var);
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str13);
                }
                if (j21 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.y, str12);
                    return;
                }
                return;
            case 10:
                a0();
                return;
            case 11:
                synchronized (this) {
                    j12 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.d dVar = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.d) this.B;
                long j22 = j12 & 3;
                if (j22 == 0 || dVar == null) {
                    str14 = null;
                    str15 = null;
                    drawable2 = null;
                } else {
                    String str20 = dVar.f65843a;
                    Drawable drawable3 = dVar.f65844c;
                    str15 = dVar.b;
                    str14 = str20;
                    drawable2 = drawable3;
                }
                if (j22 != 0) {
                    ((ImageView) this.y).setImageDrawable(drawable2);
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str14);
                    com.bumptech.glide.d.y0((DlsTextView) this.A, str15);
                    return;
                }
                return;
            case 12:
                synchronized (this) {
                    j13 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.track.v4.viewmodels.widgetvm.u uVar3 = (in.swiggy.android.track.v4.viewmodels.widgetvm.u) this.A;
                long j23 = j13 & 3;
                if (j23 == 0 || uVar3 == null) {
                    str16 = null;
                    arrayList = null;
                    aVar6 = null;
                } else {
                    arrayList = uVar3.f67797h;
                    aVar6 = uVar3.f67800k;
                    str16 = uVar3.f67796g;
                }
                long j24 = j13 & 2;
                HashMap map = j24 != 0 ? (HashMap) in.swiggy.android.track.q.b.getF87262a() : null;
                if (j23 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.y, arrayList);
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str16);
                    ((CardContainer) this.B).setDataModel(aVar6);
                }
                if (j24 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.y, map, true, false, null, null, 0, 0, null, false, null);
                    return;
                }
                return;
            case 13:
                c0();
                return;
            default:
                synchronized (this) {
                    j14 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.clustercard.itemwidget.z zVar = (in.swiggy.android.widget.clustercard.itemwidget.z) this.z;
                if ((511 & j14) != 0) {
                    if ((j14 & 417) != 0) {
                        if (zVar != null) {
                            observableInt3 = zVar.h2;
                            j15 = 448;
                            observableInt4 = zVar.g2;
                        } else {
                            j15 = 448;
                            observableInt3 = null;
                            observableInt4 = null;
                        }
                        R(0, observableInt3);
                        R(5, observableInt4);
                        i15 = observableInt3 != null ? observableInt3.b : 0;
                        i18 = observableInt4 != null ? observableInt4.b : 0;
                    } else {
                        j15 = 448;
                        i15 = 0;
                        i18 = 0;
                    }
                    if ((j14 & 386) == 0) {
                        i19 = 0;
                    } else {
                        ObservableInt observableInt6 = zVar != null ? zVar.e2 : null;
                        R(1, observableInt6);
                        if (observableInt6 != null) {
                            i19 = observableInt6.b;
                        } else {
                            i19 = 0;
                        }
                    }
                    j16 = 400;
                    if ((j14 & 388) == 0) {
                        i17 = 0;
                    } else {
                        ObservableInt observableInt7 = zVar != null ? zVar.d2 : null;
                        R(2, observableInt7);
                        if (observableInt7 != null) {
                            i17 = observableInt7.b;
                        } else {
                            i17 = 0;
                        }
                    }
                    if ((j14 & 392) == 0) {
                        str17 = null;
                    } else {
                        ObservableField observableField14 = zVar != null ? zVar.c2 : null;
                        R(3, observableField14);
                        if (observableField14 != null) {
                            str17 = (String) observableField14.e();
                        } else {
                            str17 = null;
                        }
                    }
                    long j25 = j14 & 400;
                    if (j25 != 0) {
                        ObservableBoolean observableBoolean7 = zVar != null ? zVar.b2 : null;
                        R(4, observableBoolean7);
                        boolean z10 = observableBoolean7 != null ? observableBoolean7.b : false;
                        if (j25 != 0) {
                            j14 |= z10 ? FileUtils.ONE_KB : 512L;
                        }
                        i20 = z10 ? 0 : 8;
                    }
                    if ((j14 & j15) == 0) {
                        i14 = 0;
                    } else {
                        ObservableInt observableInt8 = zVar != null ? zVar.f2 : null;
                        R(6, observableInt8);
                        if (observableInt8 != null) {
                            i14 = observableInt8.b;
                        } else {
                            i14 = 0;
                        }
                    }
                    i16 = i20;
                } else {
                    j15 = 448;
                    j16 = 400;
                    i14 = 0;
                    i15 = 0;
                    i16 = 0;
                    i17 = 0;
                    i18 = 0;
                    i19 = 0;
                    str17 = null;
                }
                if ((j14 & j16) != 0) {
                    kotlin.jvm.internal.m.d((FrameLayout) this.y, i16);
                }
                if ((j14 & 386) != 0) {
                    FrameLayout frameLayout2 = (FrameLayout) this.y;
                    frameLayout2.getClass();
                    Drawable background = frameLayout2.getBackground();
                    ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
                    Integer numValueOf = colorDrawable != null ? Integer.valueOf(colorDrawable.getColor()) : null;
                    if (numValueOf == null || numValueOf.intValue() != i19) {
                        frameLayout2.setBackgroundColor(i19);
                    }
                }
                if ((j14 & j15) != 0) {
                    CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) this.A;
                    circularProgressIndicator.getClass();
                    circularProgressIndicator.a(i14, true);
                }
                if ((j14 & 417) != 0) {
                    CircularProgressIndicator circularProgressIndicator2 = (CircularProgressIndicator) this.A;
                    circularProgressIndicator2.getClass();
                    if (circularProgressIndicator2.getTrackColor() != i15) {
                        circularProgressIndicator2.setTrackColor(i15);
                    }
                    int[] indicatorColor = circularProgressIndicator2.getIndicatorColor();
                    indicatorColor.getClass();
                    Integer numValueOf2 = indicatorColor.length == 0 ? null : Integer.valueOf(indicatorColor[0]);
                    if (numValueOf2 == null || numValueOf2.intValue() != i18) {
                        circularProgressIndicator2.setIndicatorColor(i18);
                    }
                }
                if ((j14 & 392) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str17);
                }
                if ((j14 & 388) != 0) {
                    DlsTextView dlsTextView3 = (DlsTextView) this.B;
                    dlsTextView3.getClass();
                    dlsTextView3.setTextColor(i17);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.x = 256L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.x = 256L;
                    break;
                }
                C();
                return;
        }
    }
}
