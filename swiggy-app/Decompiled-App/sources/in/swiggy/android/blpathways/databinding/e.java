package in.swiggy.android.blpathways.databinding;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dash.orderdetails.viewmodels.c0;
import in.swiggy.android.dash.orderdetails.viewmodels.p;
import in.swiggy.android.dash.timeline.list.viewModel.component.j;
import in.swiggy.android.dash.timeline.list.viewModel.component.u;
import in.swiggy.android.discovery.pageviewmodels.k;
import in.swiggy.android.discovery.usecases.o0;
import in.swiggy.android.discovery.viewmodels.r;
import in.swiggy.android.discovery.viewmodels.y;
import in.swiggy.android.discovery.views.EventsDropDownFilter;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.digitalmenu.ui.DOFavoriteDigitalMenuPager;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.mvvm.viewmodels.q;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.dls.common_component_kit.model.n;
import in.swiggy.dls.common_component_kit.radialfilterwidget.ui.RadialFiltersWidget;
import in.swiggy.dls.componentkit.addressSelector.ImAddressSelectorItem;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import in.swiggy.dls.im.componentkit.stackedWidget.ThemedImageWithTextBelowTabStrip;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends z {
    public final /* synthetic */ int w;
    public long x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view, int i2) {
        super(3, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                DynamicBottomBar dynamicBottomBar = (DynamicBottomBar) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = dynamicBottomBar;
                this.x = -1L;
                dynamicBottomBar.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX = z.x(gVar, view, 2, null, null);
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
                super(4, view, gVar);
                this.y = dLSLottieAnimationView;
                this.x = -1L;
                dLSLottieAnimationView.setTag(null);
                ((LinearLayout) objArrX[0]).setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX2 = z.x(gVar, view, 2, null, null);
                super(4, view, gVar);
                this.x = -1L;
                ((LinearLayout) objArrX2[0]).setTag(null);
                SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX2[1];
                this.z = swiggyTextView;
                swiggyTextView.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX3 = z.x(gVar, view, 2, null, null);
                CroutonView croutonView = (CroutonView) objArrX3[1];
                super(0, view, gVar);
                this.y = croutonView;
                this.x = -1L;
                croutonView.setTag(null);
                ((FrameLayout) objArrX3[0]).setTag(null);
                K(view);
                t();
                break;
            case 5:
                ConstraintLayout constraintLayout = (ConstraintLayout) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = constraintLayout;
                this.x = -1L;
                constraintLayout.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX4 = z.x(gVar, view, 1, null, null);
                super(2, view, gVar);
                this.x = -1L;
                View view2 = (View) objArrX4[0];
                this.y = view2;
                view2.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX5 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                FrameLayout frameLayout = (FrameLayout) objArrX5[0];
                this.z = frameLayout;
                frameLayout.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX6 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX6[0];
                this.z = swiggyTextView2;
                swiggyTextView2.setTag(null);
                K(view);
                t();
                break;
            case 9:
                DlsTextView dlsTextView = (DlsTextView) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = dlsTextView;
                this.x = -1L;
                dlsTextView.setTag(null);
                K(view);
                t();
                break;
            case 10:
                View view3 = (View) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = view3;
                this.x = -1L;
                view3.setTag(null);
                K(view);
                t();
                break;
            case 11:
                Object[] objArrX7 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                DlsTextView dlsTextView2 = (DlsTextView) objArrX7[0];
                this.z = dlsTextView2;
                dlsTextView2.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX8 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                TabsComponent tabsComponent = (TabsComponent) objArrX8[0];
                this.z = tabsComponent;
                tabsComponent.setTag(null);
                K(view);
                t();
                break;
            case 13:
                ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip = (ThemedImageWithTextBelowTabStrip) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = themedImageWithTextBelowTabStrip;
                this.x = -1L;
                themedImageWithTextBelowTabStrip.setTag(null);
                K(view);
                t();
                break;
            case 14:
                RadialFiltersWidget radialFiltersWidget = (RadialFiltersWidget) z.x(gVar, view, 1, null, null)[0];
                super(5, view, gVar);
                this.y = radialFiltersWidget;
                this.x = -1L;
                radialFiltersWidget.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX9 = z.x(gVar, view, 2, null, null);
                super(1, view, gVar);
                this.x = -1L;
                ((ConstraintLayout) objArrX9[0]).setTag(null);
                DlsTextView dlsTextView3 = (DlsTextView) objArrX9[1];
                this.z = dlsTextView3;
                dlsTextView3.setTag(null);
                K(view);
                t();
                break;
            case 16:
                ImageView imageView = (ImageView) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = imageView;
                this.x = -1L;
                imageView.setTag(null);
                K(view);
                t();
                break;
            case 17:
                Object[] objArrX10 = z.x(gVar, view, 2, null, null);
                RecyclerView recyclerView = (RecyclerView) objArrX10[1];
                super(1, view, gVar);
                this.y = recyclerView;
                this.x = -1L;
                recyclerView.setTag(null);
                ((ConstraintLayout) objArrX10[0]).setTag(null);
                K(view);
                t();
                break;
            case 18:
                Object[] objArrX11 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                TextView textView = (TextView) objArrX11[0];
                this.z = textView;
                textView.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object[] objArrX12 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                DlsTextView dlsTextView4 = (DlsTextView) objArrX12[0];
                this.z = dlsTextView4;
                dlsTextView4.setTag(null);
                K(view);
                t();
                break;
            case 20:
                Object[] objArrX13 = z.x(gVar, view, 2, null, null);
                RecyclerView recyclerView2 = (RecyclerView) objArrX13[1];
                super(1, view, gVar);
                this.y = recyclerView2;
                this.x = -1L;
                recyclerView2.setTag(null);
                ((ConstraintLayout) objArrX13[0]).setTag(null);
                K(view);
                t();
                break;
            case 21:
                DlsTextView dlsTextView5 = (DlsTextView) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = dlsTextView5;
                this.x = -1L;
                dlsTextView5.setTag(null);
                K(view);
                t();
                break;
            case 22:
                Object[] objArrX14 = z.x(gVar, view, 1, null, null);
                super(2, view, gVar);
                this.x = -1L;
                FrameLayout frameLayout2 = (FrameLayout) objArrX14[0];
                this.z = frameLayout2;
                frameLayout2.setTag(null);
                K(view);
                t();
                break;
            case 23:
                DOFavoriteDigitalMenuPager dOFavoriteDigitalMenuPager = (DOFavoriteDigitalMenuPager) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = dOFavoriteDigitalMenuPager;
                this.x = -1L;
                dOFavoriteDigitalMenuPager.setTag(null);
                K(view);
                t();
                break;
            case 24:
                Object[] objArrX15 = z.x(gVar, view, 1, null, null);
                super(5, view, gVar);
                this.x = -1L;
                EventsDropDownFilter eventsDropDownFilter = (EventsDropDownFilter) objArrX15[0];
                this.z = eventsDropDownFilter;
                eventsDropDownFilter.setTag(null);
                K(view);
                t();
                break;
            case 25:
                Object[] objArrX16 = z.x(gVar, view, 2, null, null);
                ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) objArrX16[1];
                super(2, view, gVar);
                this.y = exoPlayerCustomVideoView;
                this.x = -1L;
                exoPlayerCustomVideoView.setTag(null);
                ((LinearLayout) objArrX16[0]).setTag(null);
                K(view);
                t();
                break;
            case 26:
                ImAddressSelectorItem imAddressSelectorItem = (ImAddressSelectorItem) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = imAddressSelectorItem;
                this.x = -1L;
                imAddressSelectorItem.setTag(null);
                K(view);
                t();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Object[] objArrX17 = z.x(gVar, view, 2, null, null);
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX17[1];
                super(4, view, gVar);
                this.y = dLSLottieAnimationView2;
                this.x = -1L;
                dLSLottieAnimationView2.setTag(null);
                ((LinearLayout) objArrX17[0]).setTag(null);
                K(view);
                t();
                break;
            case 28:
                ImageCard imageCard = (ImageCard) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = imageCard;
                this.x = -1L;
                imageCard.setTag(null);
                K(view);
                t();
                break;
            case 29:
                WebView webView = (WebView) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = webView;
                this.x = -1L;
                webView.setTag(null);
                K(view);
                t();
                break;
            default:
                View view4 = (View) z.x(gVar, view, 1, null, null)[0];
                this.y = view4;
                this.x = -1L;
                view4.setTag(null);
                K(view);
                t();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0147  */
    /* JADX WARN: Code duplicated, block: B:89:0x014d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0151  */
    /* JADX WARN: Code duplicated, block: B:94:0x0163  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v0, types: [androidx.databinding.z, in.swiggy.android.blpathways.databinding.e] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v19 */
    private final void Z() {
        long j2;
        char c2;
        boolean z;
        boolean z2;
        boolean z3;
        n nVar;
        ?? r4;
        ?? r0;
        List list;
        ?? r5;
        ?? r1;
        RadialFiltersWidget radialFiltersWidget;
        in.swiggy.android.dinersone.dineoutHalfCard.e eVar;
        float f2;
        float f3;
        RadialFiltersWidget radialFiltersWidget2;
        boolean z4;
        ?? r6;
        ?? r7;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        o0 o0Var = (o0) this.z;
        char c3 = 1;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                z4 = false;
            } else {
                ObservableBoolean observableBoolean2 = o0Var != null ? o0Var.u3 : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & 126) != 0) {
                ObservableField observableField2 = o0Var != null ? o0Var.C2 : null;
                R(2, observableField2);
                y yVar = observableField2 != null ? (y) observableField2.e() : null;
                n nVarR2 = ((j2 & 100) == 0 || yVar == null) ? null : yVar.r2();
                if ((j2 & 102) != 0) {
                    c2 = 0;
                    ObservableBoolean observableBoolean3 = yVar != null ? yVar.h3 : null;
                    R(1, observableBoolean3);
                    if (observableBoolean3 != null) {
                        r6 = observableBoolean3.b;
                    }
                    if ((j2 & 108) == 0) {
                        r7 = c2;
                    } else {
                        if (yVar != null) {
                            observableBoolean = yVar.g3;
                        } else {
                            observableBoolean = null;
                        }
                        R(3, observableBoolean);
                        if (observableBoolean != null) {
                            r7 = observableBoolean.b;
                        } else {
                            r7 = c2;
                        }
                    }
                    if ((j2 & 116) != 0) {
                        if (yVar != null) {
                            observableField = yVar.f3;
                        } else {
                            observableField = null;
                        }
                        c3 = 1;
                        R(4, observableField);
                        if (observableField != null) {
                            z3 = z4;
                            list = (List) observableField.e();
                            r1 = r7;
                            nVar = nVarR2;
                            r5 = r6;
                        }
                    } else {
                        c3 = 1;
                    }
                    r0 = r7;
                    z3 = z4;
                    nVar = nVarR2;
                    r4 = r6;
                    list = null;
                    r1 = r0;
                    r5 = r4;
                } else {
                    c2 = 0;
                }
                r6 = c2;
                if ((j2 & 108) == 0) {
                    r7 = c2;
                } else {
                    if (yVar != null) {
                        observableBoolean = yVar.g3;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        r7 = observableBoolean.b;
                    } else {
                        r7 = c2;
                    }
                }
                if ((j2 & 116) != 0) {
                    if (yVar != null) {
                        observableField = yVar.f3;
                    } else {
                        observableField = null;
                    }
                    c3 = 1;
                    R(4, observableField);
                    if (observableField != null) {
                        z3 = z4;
                        list = (List) observableField.e();
                        r1 = r7;
                        nVar = nVarR2;
                        r5 = r6;
                    }
                } else {
                    c3 = 1;
                }
                r0 = r7;
                z3 = z4;
                nVar = nVarR2;
                r4 = r6;
                list = null;
                r1 = r0;
                r5 = r4;
            } else {
                c2 = 0;
                z3 = z4;
                z = false;
                z2 = false;
            }
            if ((j2 & 100) != 0) {
                RadialFiltersWidget radialFiltersWidget3 = (RadialFiltersWidget) this.y;
                radialFiltersWidget3.getClass();
                radialFiltersWidget3.setDataModel(nVar);
            }
            if ((j2 & 108) != 0) {
                ((RadialFiltersWidget) this.y).f79752f = r1;
            }
            if ((j2 & 102) != 0) {
                radialFiltersWidget2 = (RadialFiltersWidget) this.y;
                if (r5 != 0) {
                    radialFiltersWidget2.a();
                } else {
                    radialFiltersWidget2.getClass();
                }
            }
            if ((j2 & 97) != 0) {
                RadialFiltersWidget radialFiltersWidget4 = (RadialFiltersWidget) this.y;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f3 = 400.0f;
                if (z3) {
                    f3 = 0.0f;
                    f2 = 400.0f;
                }
                float[] fArr = new float[2];
                fArr[c2] = f2;
                fArr[c3] = f3;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                valueAnimatorOfFloat.setDuration(valueAnimatorOfFloat.getDuration());
                valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(radialFiltersWidget4, 3));
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.start();
            }
            if ((j2 & 116) != 0) {
                radialFiltersWidget = (RadialFiltersWidget) this.y;
                if (list != null) {
                    radialFiltersWidget.getClass();
                    return;
                }
                eVar = radialFiltersWidget.f79751e;
                if (eVar != null) {
                    eVar.f41544e = list;
                    eVar.h();
                }
                radialFiltersWidget.f79750d = list.size();
                radialFiltersWidget.c();
                radialFiltersWidget.d();
            }
        }
        c2 = 0;
        z = false;
        z2 = false;
        z3 = false;
        nVar = null;
        r0 = z;
        r4 = z2;
        list = null;
        r1 = r0;
        r5 = r4;
        if ((j2 & 100) != 0) {
            RadialFiltersWidget radialFiltersWidget5 = (RadialFiltersWidget) this.y;
            radialFiltersWidget5.getClass();
            radialFiltersWidget5.setDataModel(nVar);
        }
        if ((j2 & 108) != 0) {
            ((RadialFiltersWidget) this.y).f79752f = r1;
        }
        if ((j2 & 102) != 0) {
            radialFiltersWidget2 = (RadialFiltersWidget) this.y;
            if (r5 != 0) {
                radialFiltersWidget2.a();
            } else {
                radialFiltersWidget2.getClass();
            }
        }
        if ((j2 & 97) != 0) {
            RadialFiltersWidget radialFiltersWidget6 = (RadialFiltersWidget) this.y;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = 400.0f;
            if (z3) {
                f3 = 0.0f;
                f2 = 400.0f;
            }
            float[] fArr2 = new float[2];
            fArr2[c2] = f2;
            fArr2[c3] = f3;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fArr2);
            valueAnimatorOfFloat2.setDuration(valueAnimatorOfFloat2.getDuration());
            valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat2.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(radialFiltersWidget6, 3));
            valueAnimatorOfFloat2.setDuration(300L);
            valueAnimatorOfFloat2.start();
        }
        if ((j2 & 116) != 0) {
            radialFiltersWidget = (RadialFiltersWidget) this.y;
            if (list != null) {
                radialFiltersWidget.getClass();
                return;
            }
            eVar = radialFiltersWidget.f79751e;
            if (eVar != null) {
                eVar.f41544e = list;
                eVar.h();
            }
            radialFiltersWidget.f79750d = list.size();
            radialFiltersWidget.c();
            radialFiltersWidget.d();
        }
    }

    private final void a0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        u uVar = (u) this.z;
        long j3 = 4 & j2;
        ObservableArrayList observableArrayList = null;
        HashMap mapA = j3 != 0 ? in.swiggy.android.dash.binding.c.a() : null;
        long j4 = j2 & 7;
        if (j4 != 0) {
            observableArrayList = uVar != null ? uVar.f41114f : null;
            T(0, observableArrayList);
        }
        if (j3 != 0) {
            androidx.camera.core.impl.utils.executor.i.W((RecyclerView) this.y, mapA);
            androidx.camera.core.impl.utils.executor.i.d0((RecyclerView) this.y, false);
        }
        if (j4 != 0) {
            androidx.camera.core.impl.utils.executor.i.b0((RecyclerView) this.y, observableArrayList);
        }
    }

    private final void c0() {
        long j2;
        String str;
        int i2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.dash.orderdetails.viewmodels.d dVar = (in.swiggy.android.dash.orderdetails.viewmodels.d) this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || dVar == null) {
            str = null;
            i2 = 0;
        } else {
            str = dVar.f40891a;
            i2 = dVar.b;
        }
        if (j3 != 0) {
            ((TextView) this.z).setTextColor(i2);
            com.bumptech.glide.d.y0((TextView) this.z, str);
        }
    }

    private final void d0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.dash.tracking.cards.viewmodels.e eVar = (in.swiggy.android.dash.tracking.cards.viewmodels.e) this.y;
        long j3 = j2 & 3;
        String str = (j3 == 0 || eVar == null) ? null : eVar.f41227a;
        if (j3 != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.z, str);
        }
    }

    private final void e0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.dash.orderdetails.viewmodels.c cVar = (in.swiggy.android.dash.orderdetails.viewmodels.c) this.z;
        long j3 = 4 & j2;
        ObservableArrayList observableArrayList = null;
        HashMap mapA = j3 != 0 ? in.swiggy.android.dash.binding.c.a() : null;
        long j4 = j2 & 7;
        if (j4 != 0) {
            observableArrayList = cVar != null ? cVar.f40889a : null;
            T(0, observableArrayList);
        }
        if (j3 != 0) {
            androidx.camera.core.impl.utils.executor.i.W((RecyclerView) this.y, mapA);
            androidx.camera.core.impl.utils.executor.i.d0((RecyclerView) this.y, false);
        }
        if (j4 != 0) {
            androidx.camera.core.impl.utils.executor.i.b0((RecyclerView) this.y, observableArrayList);
        }
    }

    private final void f0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        p pVar = (p) this.z;
        long j3 = j2 & 3;
        String str = (j3 == 0 || pVar == null) ? null : pVar.f40907a;
        if (j3 != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.y, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    private final void i0() {
        long j2;
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        c0 c0Var = (c0) this.y;
        int i4 = 0;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = c0Var != null ? c0Var.b : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableInt observableInt2 = c0Var != null ? c0Var.f40890a : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                }
            }
            i2 = i4;
            i4 = i3;
        } else {
            i2 = 0;
        }
        if ((13 & j2) != 0) {
            m.X((FrameLayout) this.z, i4);
        }
        if ((j2 & 14) != 0) {
            m.c0(i2, (FrameLayout) this.z);
        }
    }

    private final void j0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.menu.category.b bVar = (in.swiggy.android.menu.category.b) this.z;
        long j3 = j2 & 3;
        in.swiggy.android.menu.model.a aVar = (j3 == 0 || bVar == null) ? null : new in.swiggy.android.menu.model.a(bVar.f55666e);
        if (j3 != 0) {
            ((DOFavoriteDigitalMenuPager) this.y).setDataModel(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    private final void l0() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        in.swiggy.android.dinersone.dataModels.a aVar;
        String str;
        String str2;
        boolean z3;
        in.swiggy.android.dinersone.dataModels.a aVar2;
        in.swiggy.android.dinersone.dataModels.a aVar3;
        EventsDropDownFilter eventsDropDownFilter;
        in.swiggy.android.dinersone.dataModels.a aVarR2;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        r rVar = (r) this.y;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean2 = rVar != null ? rVar.l3 : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 98) == 0) {
                z3 = false;
            } else {
                ObservableBoolean observableBoolean3 = rVar != null ? rVar.k3 : null;
                R(1, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 100) != 0) {
                ObservableField observableField2 = rVar != null ? rVar.n3 : null;
                j4 = 112;
                R(2, observableField2);
                String str3 = observableField2 != null ? (String) observableField2.e() : null;
                if ((j2 & 96) != 0 || rVar == null) {
                    aVarR2 = null;
                } else {
                    aVarR2 = rVar.r2();
                }
                if ((j2 & 104) != 0) {
                    if (rVar != null) {
                        observableField = rVar.d3;
                    } else {
                        observableField = null;
                    }
                    j3 = 104;
                    R(3, observableField);
                    str2 = observableField != null ? (String) observableField.e() : null;
                    if ((j2 & j4) == 0) {
                        z = false;
                    } else {
                        if (rVar != null) {
                            observableBoolean = rVar.j3;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                    str = str3;
                    aVar = aVarR2;
                } else {
                    j3 = 104;
                }
                if ((j2 & j4) == 0) {
                    z = false;
                } else {
                    if (rVar != null) {
                        observableBoolean = rVar.j3;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                str = str3;
                aVar = aVarR2;
            } else {
                j4 = 112;
            }
            if ((j2 & 96) != 0) {
                aVarR2 = null;
            } else {
                aVarR2 = null;
            }
            if ((j2 & 104) != 0) {
                if (rVar != null) {
                    observableField = rVar.d3;
                } else {
                    observableField = null;
                }
                j3 = 104;
                R(3, observableField);
                if (observableField != null) {
                }
                if ((j2 & j4) == 0) {
                    z = false;
                } else {
                    if (rVar != null) {
                        observableBoolean = rVar.j3;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                str = str3;
                aVar = aVarR2;
            } else {
                j3 = 104;
            }
            if ((j2 & j4) == 0) {
                z = false;
            } else {
                if (rVar != null) {
                    observableBoolean = rVar.j3;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            str = str3;
            aVar = aVarR2;
        } else {
            j3 = 104;
            j4 = 112;
            z = false;
            z2 = false;
            aVar = null;
            str = null;
            str2 = null;
            z3 = false;
        }
        if ((j2 & 96) != 0) {
            ((EventsDropDownFilter) this.z).setDataModel(aVar);
        }
        if ((j2 & 97) != 0) {
            ((EventsDropDownFilter) this.z).n(z2);
        }
        if ((j2 & 100) != 0 && (eventsDropDownFilter = (EventsDropDownFilter) this.z) != null) {
            eventsDropDownFilter.setFilterDropDownCountText(str);
        }
        if ((j2 & 98) != 0) {
            EventsDropDownFilter eventsDropDownFilter2 = (EventsDropDownFilter) this.z;
            if (!z3) {
                eventsDropDownFilter2.getClass();
            } else if (!eventsDropDownFilter2.f43331d && (aVar3 = eventsDropDownFilter2.f43330c) != null && aVar3.f41540i.b) {
                eventsDropDownFilter2.q();
            }
        }
        if ((j2 & j4) != 0) {
            EventsDropDownFilter eventsDropDownFilter3 = (EventsDropDownFilter) this.z;
            if (!z) {
                eventsDropDownFilter3.getClass();
            } else if (eventsDropDownFilter3.f43331d && (aVar2 = eventsDropDownFilter3.f43330c) != null && aVar2.f41540i.b) {
                eventsDropDownFilter3.q();
            }
        }
        if ((j2 & j3) != 0) {
            EventsDropDownFilter eventsDropDownFilter4 = (EventsDropDownFilter) this.z;
            eventsDropDownFilter4.f43329a = str2;
            eventsDropDownFilter4.p(Boolean.FALSE, str2);
        }
    }

    private final void m0() {
        long j2;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.feature.fullscreenvideo.e eVar = (in.swiggy.android.feature.fullscreenvideo.e) this.z;
        long j3 = 7 & j2;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants = null;
        if (j3 != 0) {
            ObservableField observableField = eVar != null ? eVar.P : null;
            R(1, observableField);
            LifeCycleVideoViewConstants lifeCycleVideoViewConstants2 = observableField != null ? (LifeCycleVideoViewConstants) observableField.e() : null;
            if ((j2 & 5) == 0 || eVar == null) {
                exoPlayerCustomVideoModel = null;
            } else {
                exoPlayerCustomVideoModel = eVar.O;
                if (exoPlayerCustomVideoModel == null) {
                    Intrinsics.l("exoPlayerCustomVideoModel");
                    throw null;
                }
            }
            lifeCycleVideoViewConstants = lifeCycleVideoViewConstants2;
        } else {
            exoPlayerCustomVideoModel = null;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.I((ExoPlayerCustomVideoView) this.y, lifeCycleVideoViewConstants);
        }
        if ((j2 & 5) != 0) {
            ((ExoPlayerCustomVideoView) this.y).bindViewModel(exoPlayerCustomVideoModel);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    private final void n0() {
        long j2;
        in.swiggy.dls.componentkit.addressSelector.datamodel.h hVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        k kVar = (k) this.z;
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = null;
        if ((31 & j2) != 0) {
            ObservableField observableField = kVar != null ? kVar.M2 : null;
            R(2, observableField);
            in.swiggy.android.discovery.viewmodels.i iVar = observableField != null ? (in.swiggy.android.discovery.viewmodels.i) observableField.e() : null;
            if ((j2 & 29) == 0) {
                hVar = null;
            } else {
                ObservableField observableField2 = iVar != null ? iVar.n0 : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    hVar = (in.swiggy.dls.componentkit.addressSelector.datamodel.h) observableField2.e();
                } else {
                    hVar = null;
                }
            }
            if ((j2 & 30) != 0) {
                ObservableField observableField3 = iVar != null ? iVar.m0 : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    aVar = (in.swiggy.dls.componentkit.addressSelector.datamodel.a) observableField3.e();
                }
            }
        } else {
            hVar = null;
        }
        if ((30 & j2) != 0) {
            ((ImAddressSelectorItem) this.y).setDataModel(aVar);
        }
        if ((j2 & 29) != 0) {
            ImAddressSelectorItem imAddressSelectorItem = (ImAddressSelectorItem) this.y;
            imAddressSelectorItem.getClass();
            if (hVar != null) {
                imAddressSelectorItem.q(hVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec A[PHI: r23
  0x00ec: PHI (r23v3 java.lang.String) = (r23v2 java.lang.String), (r23v5 java.lang.String) binds: [B:59:0x00ca, B:68:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x011c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    private final void p0() {
        long j2;
        long j3;
        ObservableField observableFieldE;
        String str;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        String str2;
        long j4;
        boolean z4;
        int length;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.c0 c0Var = (in.swiggy.android.discovery.pageviewmodels.c0) this.z;
        in.swiggy.android.clusterwidget.themedrop.c cVar = null;
        cVar = null;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = c0Var != null ? c0Var.t3 : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 62) != 0) {
                in.swiggy.android.clusterwidget.themedrop.c cVarA4 = c0Var != null ? c0Var.A4() : null;
                long j5 = j2 & 54;
                if (j5 != 0) {
                    ObservableBoolean observableBooleanC = cVarA4 != null ? cVarA4.c() : null;
                    R(1, observableBooleanC);
                    z = observableBooleanC != null ? observableBooleanC.b : false;
                    if (j5 != 0) {
                        j2 = z ? j2 | 128 : j2 | 64;
                    }
                } else {
                    z = false;
                }
                if ((j2 & 52) != 0) {
                    observableFieldE = cVarA4 != null ? cVarA4.e() : null;
                    R(2, observableFieldE);
                    str = observableFieldE != null ? (String) observableFieldE.e() : null;
                } else {
                    observableFieldE = null;
                    str = null;
                }
                if ((j2 & 56) != 0) {
                    j3 = 56;
                    ObservableInt observableIntF = cVarA4 != null ? cVarA4.f() : null;
                    R(3, observableIntF);
                    if (observableIntF != null) {
                        i2 = observableIntF.b;
                        cVar = cVarA4;
                    }
                    if ((128 & j2) == 0) {
                        if (cVar != null) {
                            observableFieldE = cVar.e();
                        }
                        R(2, observableFieldE);
                        if (observableFieldE != null) {
                            str = (String) observableFieldE.e();
                        }
                        if (str != null) {
                            length = str.length();
                        } else {
                            length = 0;
                        }
                        z3 = length > 0;
                    }
                    str2 = str;
                    j4 = j2 & 54;
                    if (j4 == 0 && z) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                    if ((j2 & j3) != 0 && z.p >= 11) {
                        ((DLSLottieAnimationView) this.y).setTranslationY(i2);
                    }
                    if (j4 != 0) {
                        com.facebook.appevents.c.z0((DLSLottieAnimationView) this.y, z4);
                    }
                    if ((j2 & 49) != 0) {
                        ((DLSLottieAnimationView) this.y).setIsInForeground(z2);
                    }
                    if ((j2 & 52) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.u.y(str2, (DLSLottieAnimationView) this.y, "HomeDiscoveryFragmentViewModel");
                    }
                }
                j3 = 56;
                cVar = cVarA4;
            } else {
                j3 = 56;
                observableFieldE = null;
                str = null;
                z = false;
            }
        } else {
            j3 = 56;
            observableFieldE = null;
            str = null;
            z = false;
            z2 = false;
        }
        i2 = 0;
        if ((128 & j2) == 0) {
            if (cVar != null) {
                observableFieldE = cVar.e();
            }
            R(2, observableFieldE);
            if (observableFieldE != null) {
                str = (String) observableFieldE.e();
            }
            if (str != null) {
                length = str.length();
            } else {
                length = 0;
            }
            if (length > 0) {
            }
        }
        str2 = str;
        j4 = j2 & 54;
        if (j4 == 0) {
            z4 = false;
        } else {
            z4 = false;
        }
        if ((j2 & j3) != 0) {
            ((DLSLottieAnimationView) this.y).setTranslationY(i2);
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0((DLSLottieAnimationView) this.y, z4);
        }
        if ((j2 & 49) != 0) {
            ((DLSLottieAnimationView) this.y).setIsInForeground(z2);
        }
        if ((j2 & 52) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.y(str2, (DLSLottieAnimationView) this.y, "HomeDiscoveryFragmentViewModel");
        }
    }

    private final void q0() {
        long j2;
        in.swiggy.android.commonsui.utils.dls.h hVar;
        in.swiggy.android.commonsui.utils.dls.a aVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.feature.search.srp.improductdescription.c cVar = (in.swiggy.android.feature.search.srp.improductdescription.c) this.z;
        long j3 = j2 & 3;
        String str = null;
        if (j3 == 0 || cVar == null) {
            hVar = null;
            aVar = null;
        } else {
            hVar = cVar.z;
            if (hVar == null) {
                Intrinsics.l("imageLoader");
                throw null;
            }
            aVar = cVar.y;
            if (aVar == null) {
                Intrinsics.l("imageUrlBuilder");
                throw null;
            }
            str = cVar.v;
        }
        if (j3 != 0) {
            in.swiggy.android.instamart_widgets.di.a.u((ImageCard) this.y, hVar, aVar, str);
        }
    }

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
            case 3:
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
            case 4:
                return false;
            case 5:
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
                }
                return false;
            case 9:
                return false;
            case 10:
                return false;
            case 11:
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
            case 14:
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
            case 15:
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
            case 16:
                return false;
            case 17:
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
            case 18:
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return false;
            case 20:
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
            case 21:
                return false;
            case 22:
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
            case 23:
                return false;
            case 24:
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
            case 25:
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
            case 26:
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
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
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
            case 28:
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
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.blpathways.viewmodel.d) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                w wVar = (w) obj;
                R(1, wVar);
                this.z = wVar;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.discovery.usecases.y) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                q qVar = (q) obj;
                R(1, qVar);
                this.y = qVar;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (111 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.home.bookinghud.c) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(111);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.listing.viewmodel.a) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mvvm.viewmodels.p) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.discovery.viewmodels.p) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.locationhalfcard.viewmodels.h) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.search.presearchquery.i) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.rating.viewmodel.k) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.feature.search.collections.g) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.mxn.feature.stackedwidget.tabs.r) obj;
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
                this.z = (in.swiggy.android.mxn.feature.stackedwidget.tabs.r) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (130 != i2) {
                    return false;
                }
                this.z = (o0) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(130);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.y = (j) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dash.timeline.list.viewModel.component.b) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.z = (u) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dash.orderdetails.viewmodels.d) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dash.tracking.cards.viewmodels.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 20:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dash.orderdetails.viewmodels.c) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 21:
                if (225 != i2) {
                    return false;
                }
                this.z = (p) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.y = (c0) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.menu.category.b) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 24:
                if (225 != i2) {
                    return false;
                }
                this.y = (r) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 25:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.feature.fullscreenvideo.e eVar = (in.swiggy.android.feature.fullscreenvideo.e) obj;
                R(0, eVar);
                this.z = eVar;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 26:
                if (225 != i2) {
                    return false;
                }
                this.z = (k) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.discovery.pageviewmodels.c0) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 28:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.feature.search.srp.improductdescription.c cVar = (in.swiggy.android.feature.search.srp.improductdescription.c) obj;
                R(0, cVar);
                this.z = cVar;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.discovery.pageviewmodels.m) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:246:0x0309  */
    /* JADX WARN: Code duplicated, block: B:430:0x0690  */
    /* JADX WARN: Code duplicated, block: B:478:0x0724  */
    /* JADX WARN: Code duplicated, block: B:510:0x0784 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:511:0x0786  */
    /* JADX WARN: Code duplicated, block: B:512:0x0791  */
    /* JADX WARN: Code duplicated, block: B:515:0x0799  */
    /* JADX WARN: Code duplicated, block: B:517:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:524:0x07c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:525:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:528:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:530:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:531:0x07de  */
    /* JADX WARN: Code duplicated, block: B:534:0x07e2 A[PHI: r13
  0x07e2: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v4 java.lang.String) binds: [B:523:0x07c1, B:532:0x07df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:539:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:546:0x0803  */
    /* JADX WARN: Code duplicated, block: B:549:0x0810  */
    /* JADX WARN: Code duplicated, block: B:551:0x081b  */
    /* JADX WARN: Code duplicated, block: B:553:0x0826  */
    /* JADX WARN: Code duplicated, block: B:554:0x082f  */
    /* JADX WARN: Code duplicated, block: B:555:0x083a  */
    /* JADX WARN: Code duplicated, block: B:558:0x0843  */
    /* JADX WARN: Code duplicated, block: B:584:0x088e A[PHI: r6
  0x088e: PHI (r6v4 int) = (r6v41 int), (r6v6 int), (r6v6 int) binds: [B:567:0x0860, B:577:0x0879, B:582:0x0884] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:608:0x08da  */
    /* JADX WARN: Code duplicated, block: B:700:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        int i2;
        ColorDrawable colorDrawable;
        ColorDrawable colorDrawable2;
        long j3;
        in.swiggy.android.bottombar.e eVar;
        long j4;
        long j5;
        boolean z;
        int i3;
        boolean z2;
        in.swiggy.android.clusterwidget.themedrop.c cVarF4;
        String str;
        ObservableField observableFieldE;
        boolean z3;
        long j6;
        DLSLottieAnimationView dLSLottieAnimationView;
        x xVar;
        ObservableField observableField;
        int length;
        boolean z4;
        ObservableField observableFieldE2;
        ObservableInt observableIntF;
        long j7;
        String str2;
        long j8;
        float bottom;
        int i4;
        Drawable drawableMutate;
        long j9;
        int i5;
        long j10;
        float f2;
        float f3;
        long j11;
        int i6;
        long j12;
        long j13;
        in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar;
        String str3;
        long j14;
        long j15;
        long j16;
        in.swiggy.dls.componentkit.tabs.h hVar;
        int i7;
        boolean z5;
        long j17;
        long j18;
        long j19;
        int i8;
        long j20;
        boolean z6;
        boolean z7;
        String str4;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        int i9 = this.w;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        ObservableInt observableInt = null;
        String str5 = null;
        String str6 = null;
        str = null;
        String str7 = null;
        in.swiggy.dls.im.componentkit.stackedWidget.m mVar = null;
        in.swiggy.android.listingkit.f fVar = null;
        String str8 = null;
        String str9 = null;
        function0 = null;
        function0 = null;
        Function0 function0 = null;
        str = null;
        str = null;
        String str10 = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int iF = 0;
        int i14 = 0;
        i = 0;
        i = 0;
        int i15 = 0;
        int i16 = 0;
        iF = 0;
        int iF2 = 0;
        i = 0;
        i = 0;
        int i17 = 0;
        i10 = 0;
        i10 = 0;
        switch (i9) {
            case 0:
                synchronized (this) {
                    j2 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.blpathways.viewmodel.d dVar = (in.swiggy.android.blpathways.viewmodel.d) this.z;
                if ((j2 & 31) != 0) {
                    if ((j2 & 25) == 0) {
                        colorDrawable2 = null;
                    } else {
                        ObservableField observableField2 = dVar != null ? dVar.f30760k : null;
                        R(0, observableField2);
                        if (observableField2 != null) {
                            colorDrawable2 = (ColorDrawable) observableField2.e();
                        } else {
                            colorDrawable2 = null;
                        }
                    }
                    if ((j2 & 26) != 0) {
                        ObservableFloat observableFloat = dVar != null ? dVar.f30759j : null;
                        R(1, observableFloat);
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        }
                    }
                    i2 = ((j2 & 24) == 0 || dVar == null) ? 0 : dVar.f30757h;
                    if ((j2 & 28) != 0) {
                        ObservableInt observableInt2 = dVar != null ? dVar.f30758i : null;
                        R(2, observableInt2);
                        if (observableInt2 != null) {
                            i10 = observableInt2.b;
                        }
                    }
                    colorDrawable = colorDrawable2;
                } else {
                    i2 = 0;
                    colorDrawable = null;
                }
                if ((28 & j2) != 0) {
                    com.facebook.appevents.c.k0((View) this.y, i10);
                }
                if ((j2 & 24) != 0) {
                    m.j0((View) this.y, i2);
                }
                if ((j2 & 26) != 0) {
                    ((View) this.y).setAlpha(f4);
                }
                if ((j2 & 25) != 0) {
                    ((View) this.y).setBackground(colorDrawable);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j3 = this.x;
                    this.x = 0L;
                    break;
                }
                w wVar = (w) this.z;
                if ((j3 & 15) == 0) {
                    eVar = null;
                } else {
                    if ((j3 & 11) != 0) {
                        ObservableInt observableInt3 = wVar != null ? wVar.S3 : null;
                        R(0, observableInt3);
                        if (observableInt3 != null) {
                            i17 = observableInt3.b;
                        }
                    }
                    if ((j3 & 14) == 0) {
                        eVar = null;
                    } else {
                        ObservableField observableField3 = wVar != null ? wVar.W3 : null;
                        R(2, observableField3);
                        if (observableField3 != null) {
                            eVar = (in.swiggy.android.bottombar.e) observableField3.e();
                        } else {
                            eVar = null;
                        }
                    }
                }
                if ((11 & j3) != 0) {
                    m.d((DynamicBottomBar) this.y, i17);
                }
                if ((j3 & 14) != 0) {
                    ((DynamicBottomBar) this.y).setDataModel(eVar);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j4 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.discovery.usecases.y yVar = (in.swiggy.android.discovery.usecases.y) this.z;
                long j21 = 52;
                if ((63 & j4) != 0) {
                    if ((j4 & 49) == 0) {
                        z2 = false;
                    } else {
                        ObservableBoolean observableBoolean3 = yVar != null ? yVar.V1 : null;
                        R(0, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z2 = observableBoolean3.b;
                        } else {
                            z2 = false;
                        }
                    }
                    if ((j4 & 62) != 0) {
                        cVarF4 = yVar != null ? yVar.f4() : null;
                        long j22 = j4 & 54;
                        if (j22 != 0) {
                            ObservableBoolean observableBooleanC = cVarF4 != null ? cVarF4.c() : null;
                            R(1, observableBooleanC);
                            z4 = observableBooleanC != null ? observableBooleanC.b : false;
                            if (j22 != 0) {
                                j4 = z4 ? j4 | 128 : j4 | 64;
                            }
                        } else {
                            z4 = false;
                        }
                        if ((j4 & 52) != 0) {
                            observableFieldE2 = cVarF4 != null ? cVarF4.e() : null;
                            j5 = 56;
                            R(2, observableFieldE2);
                            str = observableFieldE2 != null ? (String) observableFieldE2.e() : null;
                            if ((j4 & j5) != 0) {
                                if (cVarF4 != null) {
                                    observableIntF = cVarF4.f();
                                    j21 = 52;
                                } else {
                                    j21 = 52;
                                    observableIntF = null;
                                }
                                R(3, observableIntF);
                                if (observableIntF != null) {
                                    i3 = observableIntF.b;
                                    z = z4;
                                }
                                observableFieldE = observableFieldE2;
                            } else {
                                j21 = 52;
                            }
                            z = z4;
                            i3 = 0;
                            observableFieldE = observableFieldE2;
                        } else {
                            j5 = 56;
                            observableFieldE2 = null;
                        }
                        if ((j4 & j5) != 0) {
                            if (cVarF4 != null) {
                                observableIntF = cVarF4.f();
                                j21 = 52;
                            } else {
                                j21 = 52;
                                observableIntF = null;
                            }
                            R(3, observableIntF);
                            if (observableIntF != null) {
                                i3 = observableIntF.b;
                                z = z4;
                            }
                            observableFieldE = observableFieldE2;
                        } else {
                            j21 = 52;
                        }
                        z = z4;
                        i3 = 0;
                        observableFieldE = observableFieldE2;
                    } else {
                        j5 = 56;
                        z = false;
                        i3 = 0;
                    }
                    if ((j4 & 128) == 0) {
                        if (cVarF4 != null) {
                            observableFieldE = cVarF4.e();
                        }
                        observableField = observableFieldE;
                        R(2, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        }
                        if (str != null) {
                            length = str.length();
                        } else {
                            length = 0;
                        }
                        z3 = length > 0;
                    }
                    j6 = j4 & 54;
                    if (j6 != 0 || !z) {
                        z3 = false;
                    }
                    if ((j4 & j5) != 0 && z.p >= 11) {
                        ((DLSLottieAnimationView) this.y).setTranslationY(i3);
                    }
                    if (j6 != 0) {
                        com.facebook.appevents.c.z0((DLSLottieAnimationView) this.y, z3);
                    }
                    if ((j4 & 49) != 0) {
                        dLSLottieAnimationView = (DLSLottieAnimationView) this.y;
                        int i18 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                        dLSLottieAnimationView.getClass();
                        if (z2) {
                            xVar = new x(dLSLottieAnimationView, 0);
                            if (dLSLottieAnimationView.getComposition() == null) {
                                dLSLottieAnimationView.d(new in.swiggy.android.mxn.bindingadapters.z(xVar, 0));
                            } else {
                                dLSLottieAnimationView.post(new in.swiggy.android.imOverlay.ui.b(xVar, 10));
                            }
                        } else {
                            dLSLottieAnimationView.i();
                        }
                    }
                    if ((j4 & j21) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.u.y(str, (DLSLottieAnimationView) this.y, "DiscoveryLandingUseCase");
                        return;
                    }
                    return;
                }
                j5 = 56;
                z = false;
                i3 = 0;
                z2 = false;
                cVarF4 = null;
                str = null;
                observableFieldE = null;
                if ((j4 & 128) == 0) {
                    if (cVarF4 != null) {
                        observableFieldE = cVarF4.e();
                    }
                    observableField = observableFieldE;
                    R(2, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    }
                    if (str != null) {
                        length = str.length();
                    } else {
                        length = 0;
                    }
                    if (length > 0) {
                    }
                }
                j6 = j4 & 54;
                if (j6 != 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if ((j4 & j5) != 0) {
                    ((DLSLottieAnimationView) this.y).setTranslationY(i3);
                }
                if (j6 != 0) {
                    com.facebook.appevents.c.z0((DLSLottieAnimationView) this.y, z3);
                }
                if ((j4 & 49) != 0) {
                    dLSLottieAnimationView = (DLSLottieAnimationView) this.y;
                    int i19 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                    dLSLottieAnimationView.getClass();
                    if (z2) {
                        xVar = new x(dLSLottieAnimationView, 0);
                        if (dLSLottieAnimationView.getComposition() == null) {
                            dLSLottieAnimationView.d(new in.swiggy.android.mxn.bindingadapters.z(xVar, 0));
                        } else {
                            dLSLottieAnimationView.post(new in.swiggy.android.imOverlay.ui.b(xVar, 10));
                        }
                    } else {
                        dLSLottieAnimationView.i();
                    }
                }
                if ((j4 & j21) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.y(str, (DLSLottieAnimationView) this.y, "DiscoveryLandingUseCase");
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j7 = this.x;
                    this.x = 0L;
                    break;
                }
                q qVar = (q) this.y;
                if ((31 & j7) != 0) {
                    if ((j7 & 19) == 0) {
                        str2 = null;
                    } else {
                        MutableLiveData mutableLiveData = qVar != null ? qVar.w : null;
                        O(0, mutableLiveData);
                        if (mutableLiveData != null) {
                            str2 = (String) mutableLiveData.getValue();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j7 & 22) != 0) {
                        ObservableField observableField4 = qVar != null ? qVar.v : null;
                        R(2, observableField4);
                        iF2 = z.F(observableField4 != null ? (Integer) observableField4.e() : null);
                    }
                    if ((j7 & 26) != 0) {
                        MutableLiveData mutableLiveData2 = qVar != null ? qVar.x : null;
                        O(3, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            str10 = (String) mutableLiveData2.getValue();
                        }
                    }
                } else {
                    str2 = null;
                }
                if ((j7 & 26) != 0 && z.p >= 4) {
                    ((SwiggyTextView) this.z).setContentDescription(str10);
                }
                if ((j7 & 19) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.z, str2);
                }
                if ((j7 & 22) != 0) {
                    m.d((SwiggyTextView) this.z, iF2);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j8 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.home.bookinghud.c cVar = (in.swiggy.android.feature.home.bookinghud.c) this.z;
                long j23 = j8 & 3;
                if ((2 & j8) != 0) {
                    in.swiggy.android.utils.m.j((CroutonView) this.y);
                }
                if (j23 != 0) {
                    CroutonView croutonView = (CroutonView) this.y;
                    croutonView.getClass();
                    if (cVar == null) {
                        return;
                    }
                    croutonView.setDataModel(cVar.f48988a);
                    Drawable background = croutonView.getBinding().y.getBackground();
                    Drawable drawableMutate2 = background != null ? background.mutate() : null;
                    GradientDrawable gradientDrawableD = drawableMutate2 instanceof GradientDrawable ? (GradientDrawable) drawableMutate2 : null;
                    if (gradientDrawableD == null) {
                        gradientDrawableD = x0.d(1);
                    }
                    Context context = croutonView.getContext();
                    context.getClass();
                    gradientDrawableD.setColor(in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBackgroundTertiary));
                    croutonView.getBinding().y.setBackground(gradientDrawableD);
                    String str11 = cVar.f48993g;
                    in.swiggy.android.feature.collection.compose.b bVar = cVar.f48992f;
                    if (bVar != null) {
                        if (str11 == null || Intrinsics.e(croutonView.getTag(croutonView.getId()), str11)) {
                            if (str11 == null) {
                                if (croutonView.isAttachedToWindow()) {
                                    bVar.invoke();
                                } else {
                                    croutonView.addOnAttachStateChangeListener(new in.swiggy.android.commonsui.bindingadapters.p(2, croutonView, bVar));
                                }
                            }
                        } else if (!croutonView.isAttachedToWindow()) {
                            croutonView.addOnAttachStateChangeListener(new in.swiggy.android.feature.home.bookinghud.d(croutonView, croutonView, str11, bVar));
                        } else if (!Intrinsics.e(croutonView.getTag(croutonView.getId()), str11)) {
                            croutonView.setTag(croutonView.getId(), str11);
                            bVar.invoke();
                        }
                    }
                    if (cVar.f48988a.f80040f == null) {
                        ConstraintLayout constraintLayout = croutonView.getBinding().f80507l;
                        constraintLayout.setMinimumHeight(0);
                        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                        layoutParams.height = constraintLayout.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_60dp);
                        constraintLayout.setLayoutParams(layoutParams);
                    }
                    croutonView.setLayerType(1, null);
                    String str12 = cVar.f48990d;
                    Drawable background2 = croutonView.getBinding().f80507l.getBackground();
                    if (background2 != null && (drawableMutate = background2.mutate()) != null) {
                        float dimension = croutonView.getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
                        int iB = kotlin.math.c.b(4.0f);
                        Context context2 = croutonView.getContext();
                        context2.getClass();
                        int iG0 = in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorBackgroundQuaternary);
                        try {
                            iG0 = Color.parseColor(str12);
                            break;
                        } catch (Exception unused) {
                        }
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(iG0);
                        gradientDrawable.setCornerRadius(dimension);
                        ConstraintLayout constraintLayout2 = croutonView.getBinding().f80507l;
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawableMutate, gradientDrawable});
                        layerDrawable.setLayerInset(1, iB, iB, iB, iB);
                        constraintLayout2.setBackground(layerDrawable);
                    }
                    WidgetBorderStyle widgetBorderStyle = cVar.f48989c;
                    if (widgetBorderStyle != null) {
                        float f5 = croutonView.getResources().getDisplayMetrics().density;
                        ViewGroup.LayoutParams layoutParams2 = croutonView.getBinding().f80506k.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                        if (marginLayoutParams != null) {
                            WidgetBorder left = widgetBorderStyle.getLeft();
                            Integer numY = com.facebook.appevents.j.Y(left != null ? Float.valueOf(left.getHeight()) : null, f5);
                            if (numY != null) {
                                marginLayoutParams.setMarginStart(numY.intValue());
                            }
                            WidgetBorder top = widgetBorderStyle.getTop();
                            Integer numY2 = com.facebook.appevents.j.Y(top != null ? Float.valueOf(top.getHeight()) : null, f5);
                            if (numY2 != null) {
                                marginLayoutParams.topMargin = numY2.intValue();
                            }
                            WidgetBorder right = widgetBorderStyle.getRight();
                            Integer numY3 = com.facebook.appevents.j.Y(right != null ? Float.valueOf(right.getHeight()) : null, f5);
                            if (numY3 != null) {
                                marginLayoutParams.setMarginEnd(numY3.intValue());
                            }
                            croutonView.getBinding().f80506k.setLayoutParams(marginLayoutParams);
                        }
                    }
                    float f6 = croutonView.getResources().getDisplayMetrics().density;
                    if (cVar.b != null || cVar.f48991e) {
                        ViewGroup.LayoutParams layoutParams3 = croutonView.getBinding().f80507l.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                        if (marginLayoutParams2 != null) {
                            Padding padding = cVar.b;
                            if (padding != null) {
                                marginLayoutParams2.leftMargin = kotlin.math.c.b(padding.getLeft() * f6);
                                marginLayoutParams2.rightMargin = kotlin.math.c.b(padding.getRight() * f6);
                                marginLayoutParams2.topMargin = kotlin.math.c.b(padding.getTop() * f6);
                            }
                            croutonView.getBinding().f80507l.setLayoutParams(marginLayoutParams2);
                            if (cVar.f48991e) {
                                bottom = 6.0f;
                            } else {
                                Padding padding2 = cVar.b;
                                bottom = padding2 != null ? padding2.getBottom() : 0.0f;
                            }
                            ConstraintLayout constraintLayout3 = croutonView.getBinding().f80507l;
                            int iB2 = kotlin.math.c.b(bottom * f6);
                            ViewGroup.LayoutParams layoutParams4 = constraintLayout3.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                            if (marginLayoutParams3 != null && (i4 = marginLayoutParams3.bottomMargin) != iB2) {
                                if (constraintLayout3.isLaidOut()) {
                                    constraintLayout3.animate().cancel();
                                    marginLayoutParams3.bottomMargin = iB2;
                                    constraintLayout3.setLayoutParams(marginLayoutParams3);
                                    constraintLayout3.setTranslationY(constraintLayout3.getTranslationY() + (iB2 - i4));
                                    constraintLayout3.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(220L).setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f)).start();
                                } else {
                                    marginLayoutParams3.bottomMargin = iB2;
                                    constraintLayout3.setLayoutParams(marginLayoutParams3);
                                }
                            }
                        }
                    }
                    z3 = cVar.f48988a.f80040f != null;
                    int dimensionPixelSize = croutonView.getResources().getDimensionPixelSize(z3 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_86dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_60dp);
                    ConstraintLayout constraintLayout4 = croutonView.getBinding().f80507l;
                    constraintLayout4.setMinimumHeight(z3 ? dimensionPixelSize : 0);
                    ViewGroup.LayoutParams layoutParams5 = constraintLayout4.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                    if (marginLayoutParams4 != null) {
                        marginLayoutParams4.height = dimensionPixelSize;
                        constraintLayout4.setLayoutParams(marginLayoutParams4);
                    } else {
                        ViewGroup.LayoutParams layoutParams6 = constraintLayout4.getLayoutParams();
                        layoutParams6.height = dimensionPixelSize;
                        constraintLayout4.setLayoutParams(layoutParams6);
                    }
                    ViewGroup.LayoutParams layoutParams7 = croutonView.getLayoutParams();
                    layoutParams7.height = -2;
                    croutonView.setLayoutParams(layoutParams7);
                    ViewParent parent = croutonView.getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams8 = view.getLayoutParams();
                        layoutParams8.height = -1;
                        view.setLayoutParams(layoutParams8);
                    }
                    constraintLayout4.requestLayout();
                    croutonView.requestLayout();
                    croutonView.post(new androidx.activity.q(constraintLayout4, croutonView, dimensionPixelSize, 13));
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j9 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.listing.viewmodel.a aVar2 = (in.swiggy.android.feature.listing.viewmodel.a) this.z;
                long j24 = j9 & 3;
                if (j24 == 0 || aVar2 == null) {
                    i5 = 0;
                } else {
                    i16 = aVar2.f49534a;
                    i5 = aVar2.b;
                }
                if (j24 != 0) {
                    m.k0(i16, (ConstraintLayout) this.y);
                    m.c0(i5, (ConstraintLayout) this.y);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j10 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mvvm.viewmodels.p pVar = (in.swiggy.android.mvvm.viewmodels.p) this.z;
                if ((j10 & 15) != 0) {
                    if ((j10 & 13) == 0) {
                        f3 = 0.0f;
                    } else {
                        ObservableFloat observableFloat2 = pVar != null ? pVar.f58192g : null;
                        R(0, observableFloat2);
                        if (observableFloat2 != null) {
                            f3 = observableFloat2.b;
                        } else {
                            f3 = 0.0f;
                        }
                    }
                    if ((j10 & 14) != 0) {
                        ObservableFloat observableFloat3 = pVar != null ? pVar.f58193h : null;
                        R(1, observableFloat3);
                        if (observableFloat3 != null) {
                            f4 = observableFloat3.b;
                        }
                    }
                    f2 = f4;
                    f4 = f3;
                } else {
                    f2 = 0.0f;
                }
                if ((j10 & 13) != 0) {
                    m.j0((View) this.y, f4);
                }
                if ((j10 & 14) != 0) {
                    m.e0((View) this.y, f2);
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j11 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.discovery.viewmodels.p pVar2 = (in.swiggy.android.discovery.viewmodels.p) this.y;
                long j25 = j11 & 7;
                if (j25 != 0) {
                    ObservableInt observableInt4 = pVar2 != null ? pVar2.f43290e : null;
                    R(0, observableInt4);
                    i6 = observableInt4 != null ? observableInt4.b : 0;
                    if ((j11 & 6) != 0 && pVar2 != null) {
                        i15 = pVar2.f43289d;
                    }
                } else {
                    i6 = 0;
                }
                if ((j11 & 6) != 0) {
                    ((FrameLayout) this.z).setBackgroundColor(i15);
                }
                if (j25 != 0) {
                    com.facebook.appevents.c.k0((FrameLayout) this.z, i6);
                    return;
                }
                return;
            case 8:
                synchronized (this) {
                    j12 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.locationhalfcard.viewmodels.h hVar2 = (in.swiggy.android.locationhalfcard.viewmodels.h) this.y;
                long j26 = j12 & 7;
                if (j26 != 0) {
                    ObservableInt observableInt5 = hVar2 != null ? hVar2.f55571e : null;
                    R(0, observableInt5);
                    i14 = observableInt5 != null ? observableInt5.b : 0;
                    if ((j12 & 6) != 0 && hVar2 != null) {
                        function0 = hVar2.f55570d;
                    }
                }
                if (j26 != 0) {
                    m.X((SwiggyTextView) this.z, i14);
                }
                if ((j12 & 6) != 0) {
                    com.facebook.appevents.c.o0((SwiggyTextView) this.z, function0);
                    return;
                }
                return;
            case 9:
                synchronized (this) {
                    j13 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.search.presearchquery.i iVar = (in.swiggy.android.feature.search.presearchquery.i) this.z;
                long j27 = j13 & 3;
                if (j27 == 0 || iVar == null) {
                    aVar = null;
                    str3 = null;
                } else {
                    in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar3 = iVar.E;
                    String str13 = iVar.F;
                    str3 = iVar.z;
                    aVar = aVar3;
                    str9 = str13;
                }
                if (j27 != 0) {
                    if (z.p >= 4) {
                        ((DlsTextView) this.y).setContentDescription(str9);
                    }
                    com.bumptech.glide.d.y0((DlsTextView) this.y, str3);
                    androidx.transition.h.S((DlsTextView) this.y, Haptic.Weak, aVar);
                }
                if ((j13 & 2) != 0) {
                    DlsTextView dlsTextView = (DlsTextView) this.y;
                    com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(in.swiggy.android.searchlanding.p.action_search_again_content_description), null, null, null, "android.widget.Button");
                    return;
                }
                return;
            case 10:
                synchronized (this) {
                    j14 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.rating.viewmodel.k kVar = (in.swiggy.android.feature.rating.viewmodel.k) this.z;
                long j28 = j14 & 3;
                if (j28 != 0 && kVar != null) {
                    f4 = kVar.f50046a;
                }
                if (j28 != 0) {
                    m.j0((View) this.y, f4);
                    return;
                }
                return;
            case 11:
                synchronized (this) {
                    j15 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.search.collections.g gVar = (in.swiggy.android.feature.search.collections.g) this.y;
                long j29 = j15 & 7;
                if (j29 != 0) {
                    String str14 = ((j15 & 6) == 0 || gVar == null) ? null : gVar.f50224e;
                    ObservableField observableField5 = gVar != null ? gVar.f50225f : null;
                    R(0, observableField5);
                    iF = z.F(observableField5 != null ? (Integer) observableField5.e() : null);
                    str8 = str14;
                }
                if (j29 != 0) {
                    m.j0((DlsTextView) this.z, iF);
                }
                if ((j15 & 6) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str8);
                    return;
                }
                return;
            case 12:
                synchronized (this) {
                    j16 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.stackedwidget.tabs.r rVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.r) this.y;
                long j30 = j16 & 3;
                if (j30 == 0 || rVar == null) {
                    hVar = null;
                    i7 = 0;
                    z5 = false;
                } else {
                    z5 = rVar.F;
                    fVar = rVar.e1;
                    hVar = rVar.U;
                    i7 = rVar.C0;
                }
                if (j30 != 0) {
                    m.j0((TabsComponent) this.z, i7);
                    TabsComponent tabsComponent = (TabsComponent) this.z;
                    tabsComponent.getClass();
                    fVar.getClass();
                    in.swiggy.android.commonsui.bindingadapters.g.p0(0, tabsComponent.getRecyclerView(), fVar);
                    ((TabsComponent) this.z).setDataModel(hVar);
                    com.facebook.appevents.c.z0((TabsComponent) this.z, z5);
                    return;
                }
                return;
            case 13:
                synchronized (this) {
                    j17 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.stackedwidget.tabs.r rVar2 = (in.swiggy.android.mxn.feature.stackedwidget.tabs.r) this.z;
                long j31 = j17 & 7;
                if (j31 != 0) {
                    in.swiggy.dls.im.componentkit.stackedWidget.m mVar2 = ((j17 & 6) == 0 || rVar2 == null) ? null : (in.swiggy.dls.im.componentkit.stackedWidget.m) rVar2.Q.getF87262a();
                    ObservableInt observableInt6 = rVar2 != null ? rVar2.I : null;
                    R(0, observableInt6);
                    i13 = observableInt6 != null ? observableInt6.b : 0;
                    mVar = mVar2;
                }
                if (j31 != 0) {
                    ((ThemedImageWithTextBelowTabStrip) this.y).setThemedSelectedIndex(i13);
                }
                if ((j17 & 6) != 0) {
                    ((ThemedImageWithTextBelowTabStrip) this.y).setThemedTabStripModel(mVar);
                    return;
                }
                return;
            case 14:
                Z();
                return;
            case 15:
                synchronized (this) {
                    j18 = this.x;
                    this.x = 0L;
                    break;
                }
                j jVar = (j) this.y;
                long j32 = j18 & 7;
                if (j32 != 0) {
                    ObservableField observableField6 = jVar != null ? jVar.f41059c : null;
                    R(0, observableField6);
                    if (observableField6 != null) {
                        str7 = (String) observableField6.e();
                    }
                }
                if (j32 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str7);
                    return;
                }
                return;
            case 16:
                synchronized (this) {
                    j19 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dash.timeline.list.viewModel.component.b bVar2 = (in.swiggy.android.dash.timeline.list.viewModel.component.b) this.z;
                long j33 = j19 & 3;
                if (j33 == 0 || bVar2 == null) {
                    i8 = 0;
                } else {
                    i12 = bVar2.f41007c;
                    str6 = bVar2.f41006a;
                    i8 = bVar2.b;
                }
                if (j33 != 0) {
                    androidx.camera.core.impl.utils.executor.i.Z((ImageView) this.y, i12);
                    androidx.camera.core.impl.utils.executor.i.e0((ImageView) this.y, i8);
                    l.K((ImageView) this.y, str6, BucketKey$BucketKeyValue.AGGRESSIVE);
                    return;
                }
                return;
            case 17:
                a0();
                return;
            case 18:
                c0();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                d0();
                return;
            case 20:
                e0();
                return;
            case 21:
                f0();
                return;
            case 22:
                i0();
                return;
            case 23:
                j0();
                return;
            case 24:
                l0();
                return;
            case 25:
                m0();
                return;
            case 26:
                n0();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                p0();
                return;
            case 28:
                q0();
                return;
            default:
                synchronized (this) {
                    j20 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.discovery.pageviewmodels.m mVar3 = (in.swiggy.android.discovery.pageviewmodels.m) this.z;
                long j34 = j20 & 31;
                if (j34 != 0) {
                    if (mVar3 != null) {
                        observableInt = mVar3.w;
                        observableBoolean = mVar3.y;
                        observableBoolean2 = mVar3.x;
                        str4 = mVar3.u;
                    } else {
                        str4 = null;
                        observableBoolean = null;
                        observableBoolean2 = null;
                    }
                    R(0, observableInt);
                    R(1, observableBoolean);
                    R(2, observableBoolean2);
                    int i20 = observableInt != null ? observableInt.b : 0;
                    z7 = observableBoolean != null ? observableBoolean.b : false;
                    str5 = str4;
                    z6 = observableBoolean2 != null ? observableBoolean2.b : false;
                    i11 = i20;
                } else {
                    z6 = false;
                    z7 = false;
                }
                if (j34 != 0) {
                    m.n0((WebView) this.y, str5, i11, z7, z6);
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
            case 14:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            case 20:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
            case 21:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th22) {
                        throw th22;
                    }
                }
            case 22:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th23) {
                        throw th23;
                    }
                }
            case 23:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th24) {
                        throw th24;
                    }
                }
            case 24:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th25) {
                        throw th25;
                    }
                }
            case 25:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th26) {
                        throw th26;
                    }
                }
            case 26:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th28) {
                        throw th28;
                    }
                }
            case 28:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th29) {
                        throw th29;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th30) {
                        throw th30;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.x = 16L;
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
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.x = 4L;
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
            case 14:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 24:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 25:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 26:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 28:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
        }
    }
}
