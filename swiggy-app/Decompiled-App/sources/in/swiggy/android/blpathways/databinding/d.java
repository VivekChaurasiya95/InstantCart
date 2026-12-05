package in.swiggy.android.blpathways.databinding;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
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
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.textview.MaterialTextView;
import com.google.android.play.core.splitinstall.l;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.blpathways.view.BlPathwaysView;
import in.swiggy.android.blpathways.view.VerticalBlPathwaysView;
import in.swiggy.android.commonapp.databinding.j0;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.commonsui.view.video.ExoPlayerHandler;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dash.timeline.list.viewModel.component.s;
import in.swiggy.android.dash.timeline.list.viewModel.x;
import in.swiggy.android.discovery.usecases.o;
import in.swiggy.android.discovery.usecases.o0;
import in.swiggy.android.dish.pdp.views.FinalPriceView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.filterchip.inline.CompactInlineChip;
import in.swiggy.android.dls.filterchip.inline.p;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dochatbot.viewmodels.q;
import in.swiggy.android.feature.landing.viewmodel.a0;
import in.swiggy.android.feature.landing.viewmodel.w;
import in.swiggy.android.feature.rating.viewmodel.j;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.mxn.feature.stackedwidget.tabs.r;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.feature.restaurant.model.k;
import in.swiggy.android.tejas.feature.restaurant.model.t;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.android.view.filtergroup.FilterGroup;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends z {
    public Object A;
    public final /* synthetic */ int w;
    public Object x;
    public long y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view, int i2) {
        super(1, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                VerticalBlPathwaysView verticalBlPathwaysView = (VerticalBlPathwaysView) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.z = verticalBlPathwaysView;
                this.y = -1L;
                verticalBlPathwaysView.setTag(null);
                K(view);
                t();
                break;
            case 2:
                AppCompatImageView appCompatImageView = (AppCompatImageView) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.z = appCompatImageView;
                this.y = -1L;
                appCompatImageView.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX = z.x(gVar, view, 2, null, null);
                CroutonView croutonView = (CroutonView) objArrX[1];
                super(2, view, gVar);
                this.z = croutonView;
                this.y = -1L;
                croutonView.setTag(null);
                FrameLayout frameLayout = (FrameLayout) objArrX[0];
                this.A = frameLayout;
                frameLayout.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX2 = z.x(gVar, view, 2, null, null);
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX2[0];
                super(8, view, gVar);
                this.z = linearLayoutCompat;
                this.y = -1L;
                linearLayoutCompat.setTag(null);
                FilterGroup filterGroup = (FilterGroup) objArrX2[1];
                this.A = filterGroup;
                filterGroup.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX3 = z.x(gVar, view, 2, null, null);
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX3[1];
                super(4, view, gVar);
                this.z = dLSLottieAnimationView;
                this.y = -1L;
                ((FrameLayout) objArrX3[0]).setTag(null);
                dLSLottieAnimationView.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX4 = z.x(gVar, view, 3, null, null);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX4[0];
                DlsTextView dlsTextView = (DlsTextView) objArrX4[1];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX4[2];
                super(0, view, gVar);
                this.z = dlsTextView;
                this.x = swiggyCommonRecyclerView;
                this.y = -1L;
                constraintLayout.setTag(null);
                dlsTextView.setTag(null);
                swiggyCommonRecyclerView.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX5 = z.x(gVar, view, 3, null, null);
                SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX5[1];
                SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX5[2];
                super(0, view, gVar);
                this.z = swiggyTextView;
                this.x = swiggyTextView2;
                this.y = -1L;
                ((LinearLayout) objArrX5[0]).setTag(null);
                swiggyTextView.setTag(null);
                swiggyTextView2.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX6 = z.x(gVar, view, 2, null, null);
                ComposeView composeView = (ComposeView) objArrX6[1];
                RelativeLayout relativeLayout = (RelativeLayout) objArrX6[0];
                super(0, view, gVar);
                this.z = composeView;
                this.x = relativeLayout;
                this.y = -1L;
                composeView.setTag(null);
                relativeLayout.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX7 = z.x(gVar, view, 2, null, null);
                super(3, view, gVar);
                this.y = -1L;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX7[0];
                this.x = constraintLayout2;
                constraintLayout2.setTag(null);
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX7[1];
                this.A = dLSLottieAnimationView2;
                dLSLottieAnimationView2.setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX8 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.y = -1L;
                CompactInlineChip compactInlineChip = (CompactInlineChip) objArrX8[0];
                this.x = compactInlineChip;
                compactInlineChip.setTag(null);
                K(view);
                t();
                break;
            case 11:
                Object[] objArrX9 = z.x(gVar, view, 2, null, null);
                FrameLayout frameLayout2 = (FrameLayout) objArrX9[0];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX9[1];
                super(1, view, gVar);
                this.z = frameLayout2;
                this.x = dlsTextView2;
                this.y = -1L;
                frameLayout2.setTag(null);
                dlsTextView2.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX10 = z.x(gVar, view, 2, null, null);
                SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = (SwiggyCommonRecyclerView) objArrX10[1];
                FrameLayout frameLayout3 = (FrameLayout) objArrX10[0];
                super(2, view, gVar);
                this.z = swiggyCommonRecyclerView2;
                this.x = frameLayout3;
                this.y = -1L;
                swiggyCommonRecyclerView2.setTag(null);
                frameLayout3.setTag(null);
                K(view);
                t();
                break;
            case 13:
                Object[] objArrX11 = z.x(gVar, view, 3, null, null);
                ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) objArrX11[1];
                IconTextView iconTextView = (IconTextView) objArrX11[2];
                super(6, view, gVar);
                this.z = exoPlayerCustomVideoView;
                this.x = iconTextView;
                this.y = -1L;
                exoPlayerCustomVideoView.setTag(null);
                iconTextView.setTag(null);
                ((FrameLayout) objArrX11[0]).setTag(null);
                K(view);
                t();
                break;
            case 14:
                Object[] objArrX12 = z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView3 = (DlsTextView) objArrX12[1];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX12[0];
                super(1, view, gVar);
                this.z = dlsTextView3;
                this.y = -1L;
                RecyclerView recyclerView = (RecyclerView) objArrX12[2];
                this.A = recyclerView;
                recyclerView.setTag(null);
                dlsTextView3.setTag(null);
                constraintLayout3.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX13 = z.x(gVar, view, 2, null, null);
                super(7, view, gVar);
                this.y = -1L;
                CardView cardView = (CardView) objArrX13[0];
                this.x = cardView;
                cardView.setTag(null);
                ImageView imageView = (ImageView) objArrX13[1];
                this.A = imageView;
                imageView.setTag(null);
                K(view);
                t();
                break;
            case 16:
                Object[] objArrX14 = z.x(gVar, view, 3, null, null);
                RecyclerView recyclerView2 = (RecyclerView) objArrX14[1];
                ImageView imageView2 = (ImageView) objArrX14[2];
                super(4, view, gVar);
                this.z = recyclerView2;
                this.x = imageView2;
                this.y = -1L;
                recyclerView2.setTag(null);
                imageView2.setTag(null);
                ((FrameLayout) objArrX14[0]).setTag(null);
                K(view);
                t();
                break;
            case 17:
                Object[] objArrX15 = z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView4 = (DlsTextView) objArrX15[2];
                super(2, view, gVar);
                this.z = dlsTextView4;
                this.y = -1L;
                ((ConstraintLayout) objArrX15[0]).setTag(null);
                DlsTextView dlsTextView5 = (DlsTextView) objArrX15[1];
                this.A = dlsTextView5;
                dlsTextView5.setTag(null);
                dlsTextView4.setTag(null);
                K(view);
                t();
                break;
            case 18:
                Object[] objArrX16 = z.x(gVar, view, 2, null, null);
                super(2, view, gVar);
                this.y = -1L;
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX16[0];
                this.x = constraintLayout4;
                constraintLayout4.setTag(null);
                DlsTextView dlsTextView6 = (DlsTextView) objArrX16[1];
                this.A = dlsTextView6;
                dlsTextView6.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object[] objArrX17 = z.x(gVar, view, 3, null, null);
                super(0, view, gVar);
                this.y = -1L;
                ((LinearLayout) objArrX17[0]).setTag(null);
                ImageView imageView3 = (ImageView) objArrX17[1];
                this.x = imageView3;
                imageView3.setTag(null);
                DlsTextView dlsTextView7 = (DlsTextView) objArrX17[2];
                this.A = dlsTextView7;
                dlsTextView7.setTag(null);
                K(view);
                t();
                break;
            case 20:
                Object[] objArrX18 = z.x(gVar, view, 3, null, null);
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrX18[0];
                SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX18[1];
                super(0, view, gVar);
                this.z = swiggyImageView;
                this.y = -1L;
                constraintLayout5.setTag(null);
                swiggyImageView.setTag(null);
                DlsTextView dlsTextView8 = (DlsTextView) objArrX18[2];
                this.A = dlsTextView8;
                dlsTextView8.setTag(null);
                K(view);
                t();
                break;
            case 21:
                Object[] objArrX19 = z.x(gVar, view, 3, null, null);
                LinearLayout linearLayout = (LinearLayout) objArrX19[0];
                TextView textView = (TextView) objArrX19[1];
                TextView textView2 = (TextView) objArrX19[2];
                super(1, view, gVar);
                this.z = textView;
                this.x = textView2;
                this.y = -1L;
                linearLayout.setTag(null);
                textView.setTag(null);
                textView2.setTag(null);
                K(view);
                t();
                break;
            case 22:
                Object[] objArrX20 = z.x(gVar, view, 2, null, null);
                ComposeView composeView2 = (ComposeView) objArrX20[1];
                RelativeLayout relativeLayout2 = (RelativeLayout) objArrX20[0];
                super(0, view, gVar);
                this.z = composeView2;
                this.x = relativeLayout2;
                this.y = -1L;
                composeView2.setTag(null);
                relativeLayout2.setTag(null);
                K(view);
                t();
                break;
            case 23:
                MaterialTextView materialTextView = (MaterialTextView) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.z = materialTextView;
                this.y = -1L;
                materialTextView.setTag(null);
                K(view);
                t();
                break;
            case 24:
                Object[] objArrX21 = z.x(gVar, view, 2, null, null);
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrX21[0];
                DishTagItem dishTagItem = (DishTagItem) objArrX21[1];
                super(0, view, gVar);
                this.z = constraintLayout6;
                this.x = dishTagItem;
                this.y = -1L;
                constraintLayout6.setTag(null);
                dishTagItem.setTag(null);
                K(view);
                t();
                break;
            case 25:
                Object[] objArrX22 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.y = -1L;
                FullWidthButton fullWidthButton = (FullWidthButton) objArrX22[0];
                this.x = fullWidthButton;
                fullWidthButton.setTag(null);
                K(view);
                t();
                break;
            case 26:
                Object[] objArrX23 = z.x(gVar, view, 2, null, null);
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrX23[0];
                DlsTextView dlsTextView9 = (DlsTextView) objArrX23[1];
                super(1, view, gVar);
                this.z = constraintLayout7;
                this.x = dlsTextView9;
                this.y = -1L;
                constraintLayout7.setTag(null);
                dlsTextView9.setTag(null);
                K(view);
                t();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Object[] objArrX24 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.y = -1L;
                FinalPriceView finalPriceView = (FinalPriceView) objArrX24[0];
                this.A = finalPriceView;
                finalPriceView.setTag(null);
                K(view);
                t();
                break;
            case 28:
                Object[] objArrX25 = z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView10 = (DlsTextView) objArrX25[2];
                ImageView imageView4 = (ImageView) objArrX25[1];
                super(0, view, gVar);
                this.z = dlsTextView10;
                this.x = imageView4;
                this.y = -1L;
                dlsTextView10.setTag(null);
                ((ConstraintLayout) objArrX25[0]).setTag(null);
                imageView4.setTag(null);
                K(view);
                t();
                break;
            case 29:
                Object[] objArrX26 = z.x(gVar, view, 2, null, null);
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrX26[0];
                DlsTextView dlsTextView11 = (DlsTextView) objArrX26[1];
                super(2, view, gVar);
                this.z = constraintLayout8;
                this.x = dlsTextView11;
                this.y = -1L;
                constraintLayout8.setTag(null);
                dlsTextView11.setTag(null);
                K(view);
                t();
                break;
            default:
                BlPathwaysView blPathwaysView = (BlPathwaysView) z.x(gVar, view, 1, null, null)[0];
                this.z = blPathwaysView;
                this.y = -1L;
                blPathwaysView.setTag(null);
                K(view);
                t();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0142 A[PHI: r27
  0x0142: PHI (r27v2 in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel) = 
  (r27v1 in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel)
  (r27v3 in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel)
 binds: [B:69:0x0107, B:83:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        ObservableField<ExoPlayerCustomVideoModel> exoPlayerCustomVideoModel;
        Float f2;
        MutableLiveData mutableLiveDataR3;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants;
        in.swiggy.android.accounts.components.ui.header.c cVar;
        ExoPlayerHandler exoPlayerHandler;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2;
        boolean zG;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel3;
        boolean z;
        ObservableField<LifeCycleVideoViewConstants> onExoPlayerCustomVideoViewState;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.commonsui.ui.view.fullscreenvideo.b bVar = (in.swiggy.android.commonsui.ui.view.fullscreenvideo.b) this.A;
        boolean z2 = true;
        if ((255 & j2) != 0) {
            long j5 = j2 & 235;
            j4 = 192;
            if (j5 != 0) {
                MutableLiveData mutableLiveData = bVar != null ? bVar.f32496h : null;
                O(0, mutableLiveData);
                zG = z.G(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
                if (j5 != 0) {
                    j2 = zG ? j2 | 512 : j2 | 256;
                }
            } else {
                zG = false;
            }
            if ((j2 & 196) == 0) {
                f2 = null;
            } else {
                MutableLiveData mutableLiveData2 = bVar != null ? bVar.f32495g : null;
                O(2, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    f2 = (Float) mutableLiveData2.getValue();
                } else {
                    f2 = null;
                }
            }
            if ((j2 & 218) != 0) {
                mutableLiveDataR3 = bVar != null ? bVar.R3() : null;
                O(3, mutableLiveDataR3);
                exoPlayerHandler = mutableLiveDataR3 != null ? (ExoPlayerHandler) mutableLiveDataR3.getValue() : null;
                if ((j2 & 202) != 0) {
                    exoPlayerCustomVideoModel = exoPlayerHandler != null ? exoPlayerHandler.getExoPlayerCustomVideoModel() : null;
                    R(1, exoPlayerCustomVideoModel);
                    exoPlayerCustomVideoModel2 = exoPlayerCustomVideoModel != null ? (ExoPlayerCustomVideoModel) exoPlayerCustomVideoModel.e() : null;
                } else {
                    exoPlayerCustomVideoModel = null;
                    exoPlayerCustomVideoModel2 = null;
                }
                if ((j2 & 216) != 0) {
                    if (exoPlayerHandler != null) {
                        onExoPlayerCustomVideoViewState = exoPlayerHandler.getOnExoPlayerCustomVideoViewState();
                        j3 = 216;
                    } else {
                        j3 = 216;
                        onExoPlayerCustomVideoViewState = null;
                    }
                    R(4, onExoPlayerCustomVideoViewState);
                    if (onExoPlayerCustomVideoViewState != null) {
                        lifeCycleVideoViewConstants = (LifeCycleVideoViewConstants) onExoPlayerCustomVideoViewState.e();
                    }
                } else {
                    j3 = 216;
                }
                lifeCycleVideoViewConstants = null;
            } else {
                j3 = 216;
                exoPlayerCustomVideoModel = null;
                mutableLiveDataR3 = null;
                lifeCycleVideoViewConstants = null;
                exoPlayerHandler = null;
                exoPlayerCustomVideoModel2 = null;
            }
            cVar = ((j2 & 192) == 0 || bVar == null) ? null : bVar.f32493e;
        } else {
            j3 = 216;
            j4 = 192;
            exoPlayerCustomVideoModel = null;
            f2 = null;
            mutableLiveDataR3 = null;
            lifeCycleVideoViewConstants = null;
            cVar = null;
            exoPlayerHandler = null;
            exoPlayerCustomVideoModel2 = null;
            zG = false;
        }
        if ((j2 & 256) == 0) {
            exoPlayerCustomVideoModel3 = exoPlayerCustomVideoModel2;
            z = false;
        } else {
            if (bVar != null) {
                mutableLiveDataR3 = bVar.R3();
            }
            O(3, mutableLiveDataR3);
            if (mutableLiveDataR3 != null) {
                exoPlayerHandler = (ExoPlayerHandler) mutableLiveDataR3.getValue();
            }
            if (exoPlayerHandler != null) {
                exoPlayerCustomVideoModel = exoPlayerHandler.getExoPlayerCustomVideoModel();
            }
            R(1, exoPlayerCustomVideoModel);
            if (exoPlayerCustomVideoModel != null) {
                exoPlayerCustomVideoModel2 = (ExoPlayerCustomVideoModel) exoPlayerCustomVideoModel.e();
            }
            ObservableBoolean overlayIsShown = exoPlayerCustomVideoModel2 != null ? exoPlayerCustomVideoModel2.getOverlayIsShown() : null;
            R(5, overlayIsShown);
            if (overlayIsShown != null) {
                z = overlayIsShown.b;
                exoPlayerCustomVideoModel3 = exoPlayerCustomVideoModel2;
            } else {
                exoPlayerCustomVideoModel3 = exoPlayerCustomVideoModel2;
                z = false;
            }
        }
        long j6 = j2 & 235;
        if (j6 == 0) {
            z2 = false;
        } else if (!zG) {
            z2 = z;
        }
        if ((j2 & 196) != 0) {
            ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) this.z;
            exoPlayerCustomVideoView.getClass();
            exoPlayerCustomVideoView.setAspectRatio(f2);
        }
        if ((j2 & 202) != 0) {
            ((ExoPlayerCustomVideoView) this.z).bindViewModel(exoPlayerCustomVideoModel3);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.I((ExoPlayerCustomVideoView) this.z, lifeCycleVideoViewConstants);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.o0((IconTextView) this.x, cVar);
        }
        if (j6 != 0) {
            m.e((IconTextView) this.x, Boolean.valueOf(z2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    private final void a0() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        float f3;
        float f4;
        int i2;
        int i3;
        int i4;
        in.swiggy.android.compose.cartcrouton.f fVar;
        String str;
        String str2;
        float f5;
        int i5;
        ObservableInt observableInt;
        ObservableFloat observableFloat;
        ObservableInt observableInt2;
        ObservableFloat observableFloat2;
        ObservableFloat observableFloat3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        x xVar = (x) this.z;
        long j6 = 511 & j2;
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            fVar = ((j2 & 384) == 0 || xVar == null) ? null : xVar.f41202i;
            if ((j2 & 385) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt3 = xVar != null ? xVar.f41200g : null;
                R(0, observableInt3);
                if (observableInt3 != null) {
                    i4 = observableInt3.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 386) != 0) {
                ObservableField observableField = xVar != null ? xVar.f41201h : null;
                j4 = 448;
                R(1, observableField);
                str2 = observableField != null ? (String) observableField.e() : null;
                if ((j2 & 388) == 0) {
                    f5 = 0.0f;
                } else {
                    if (xVar != null) {
                        observableFloat3 = xVar.f41197d;
                    } else {
                        observableFloat3 = null;
                    }
                    R(2, observableFloat3);
                    if (observableFloat3 != null) {
                        f5 = observableFloat3.b;
                    } else {
                        f5 = 0.0f;
                    }
                }
                if ((j2 & 392) != 0) {
                    if (xVar != null) {
                        observableFloat2 = xVar.f41203j;
                    } else {
                        observableFloat2 = null;
                    }
                    j5 = 416;
                    R(3, observableFloat2);
                    if (observableFloat2 != null) {
                        f2 = observableFloat2.b;
                    }
                    if ((j2 & 400) == 0) {
                        i5 = 0;
                    } else {
                        if (xVar != null) {
                            observableInt2 = xVar.f41204k;
                        } else {
                            observableInt2 = null;
                        }
                        R(4, observableInt2);
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (xVar != null) {
                            observableFloat = xVar.f41198e;
                        } else {
                            observableFloat = null;
                        }
                        j3 = 400;
                        R(5, observableFloat);
                        if (observableFloat != null) {
                            f6 = observableFloat.b;
                        }
                    } else {
                        j3 = 400;
                    }
                    if ((j2 & j4) == 0) {
                        float f7 = f5;
                        str = str2;
                        i3 = i5;
                        f3 = f7;
                        f4 = f6;
                        i2 = 0;
                    } else {
                        if (xVar != null) {
                            observableInt = xVar.f41199f;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            float f8 = f5;
                            str = str2;
                            i3 = i5;
                            f3 = f8;
                            f4 = f6;
                        } else {
                            float f9 = f5;
                            str = str2;
                            i3 = i5;
                            f3 = f9;
                            f4 = f6;
                            i2 = 0;
                        }
                    }
                } else {
                    j5 = 416;
                }
                f2 = 0.0f;
                if ((j2 & 400) == 0) {
                    i5 = 0;
                } else {
                    if (xVar != null) {
                        observableInt2 = xVar.f41204k;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (xVar != null) {
                        observableFloat = xVar.f41198e;
                    } else {
                        observableFloat = null;
                    }
                    j3 = 400;
                    R(5, observableFloat);
                    if (observableFloat != null) {
                        f6 = observableFloat.b;
                    }
                } else {
                    j3 = 400;
                }
                if ((j2 & j4) == 0) {
                    float f10 = f5;
                    str = str2;
                    i3 = i5;
                    f3 = f10;
                    f4 = f6;
                    i2 = 0;
                } else {
                    if (xVar != null) {
                        observableInt = xVar.f41199f;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        float f11 = f5;
                        str = str2;
                        i3 = i5;
                        f3 = f11;
                        f4 = f6;
                    } else {
                        float f12 = f5;
                        str = str2;
                        i3 = i5;
                        f3 = f12;
                        f4 = f6;
                        i2 = 0;
                    }
                }
            } else {
                j4 = 448;
            }
            if ((j2 & 388) == 0) {
                f5 = 0.0f;
            } else {
                if (xVar != null) {
                    observableFloat3 = xVar.f41197d;
                } else {
                    observableFloat3 = null;
                }
                R(2, observableFloat3);
                if (observableFloat3 != null) {
                    f5 = observableFloat3.b;
                } else {
                    f5 = 0.0f;
                }
            }
            if ((j2 & 392) != 0) {
                if (xVar != null) {
                    observableFloat2 = xVar.f41203j;
                } else {
                    observableFloat2 = null;
                }
                j5 = 416;
                R(3, observableFloat2);
                if (observableFloat2 != null) {
                    f2 = observableFloat2.b;
                }
                if ((j2 & 400) == 0) {
                    i5 = 0;
                } else {
                    if (xVar != null) {
                        observableInt2 = xVar.f41204k;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (xVar != null) {
                        observableFloat = xVar.f41198e;
                    } else {
                        observableFloat = null;
                    }
                    j3 = 400;
                    R(5, observableFloat);
                    if (observableFloat != null) {
                        f6 = observableFloat.b;
                    }
                } else {
                    j3 = 400;
                }
                if ((j2 & j4) == 0) {
                    float f13 = f5;
                    str = str2;
                    i3 = i5;
                    f3 = f13;
                    f4 = f6;
                    i2 = 0;
                } else {
                    if (xVar != null) {
                        observableInt = xVar.f41199f;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        float f14 = f5;
                        str = str2;
                        i3 = i5;
                        f3 = f14;
                        f4 = f6;
                    } else {
                        float f15 = f5;
                        str = str2;
                        i3 = i5;
                        f3 = f15;
                        f4 = f6;
                        i2 = 0;
                    }
                }
            } else {
                j5 = 416;
            }
            f2 = 0.0f;
            if ((j2 & 400) == 0) {
                i5 = 0;
            } else {
                if (xVar != null) {
                    observableInt2 = xVar.f41204k;
                } else {
                    observableInt2 = null;
                }
                R(4, observableInt2);
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & j5) != 0) {
                if (xVar != null) {
                    observableFloat = xVar.f41198e;
                } else {
                    observableFloat = null;
                }
                j3 = 400;
                R(5, observableFloat);
                if (observableFloat != null) {
                    f6 = observableFloat.b;
                }
            } else {
                j3 = 400;
            }
            if ((j2 & j4) == 0) {
                float f16 = f5;
                str = str2;
                i3 = i5;
                f3 = f16;
                f4 = f6;
                i2 = 0;
            } else {
                if (xVar != null) {
                    observableInt = xVar.f41199f;
                } else {
                    observableInt = null;
                }
                R(6, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    float f17 = f5;
                    str = str2;
                    i3 = i5;
                    f3 = f17;
                    f4 = f6;
                } else {
                    float f18 = f5;
                    str = str2;
                    i3 = i5;
                    f3 = f18;
                    f4 = f6;
                    i2 = 0;
                }
            }
        } else {
            j3 = 400;
            j4 = 448;
            j5 = 416;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            fVar = null;
            str = null;
        }
        if ((j2 & 392) != 0) {
            ((CardView) this.x).setRadius(f2);
        }
        if ((j2 & 388) != 0) {
            m.i0((ImageView) this.A, f3);
        }
        if ((j2 & j5) != 0) {
            m.f0((ImageView) this.A, f4);
        }
        if ((j2 & j3) != 0) {
            m.X((ImageView) this.A, i3);
        }
        if ((j2 & 384) != 0) {
            com.facebook.appevents.c.o0((ImageView) this.A, fVar);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.k0((ImageView) this.A, i2);
        }
        if ((j2 & 385) != 0) {
            ImageView imageView = (ImageView) this.A;
            imageView.getClass();
            imageView.getLayoutParams().width = i4;
            imageView.requestLayout();
        }
        if ((j2 & 386) != 0) {
            l.K((ImageView) this.A, str, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    private final void c0() {
        long j2;
        long j3;
        int iF;
        int iF2;
        String str;
        ObservableArrayList observableArrayList;
        String str2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dash.timeline.list.viewModel.component.c cVar = (in.swiggy.android.dash.timeline.list.viewModel.component.c) this.A;
        long j4 = 32 & j2;
        HashMap map = j4 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.n.getF87262a() : null;
        if ((63 & j2) != 0) {
            if ((j2 & 49) != 0) {
                ObservableField observableField = cVar != null ? cVar.f41010e : null;
                R(0, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 50) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = cVar != null ? cVar.f41009d : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 52) != 0) {
                ObservableField observableField3 = cVar != null ? cVar.f41011f : null;
                j3 = 56;
                R(2, observableField3);
                iF2 = z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                j3 = 56;
                iF2 = 0;
            }
            if ((j2 & j3) != 0) {
                ObservableArrayList observableArrayList2 = cVar != null ? cVar.f41008c : null;
                T(3, observableArrayList2);
                String str3 = str2;
                observableArrayList = observableArrayList2;
                str = str3;
            } else {
                str = str2;
            }
            if ((j2 & 49) != 0) {
                m.d((RecyclerView) this.z, iF);
            }
            if (j4 != 0) {
                androidx.camera.core.impl.utils.executor.i.W((RecyclerView) this.z, map);
                androidx.camera.core.impl.utils.executor.i.d0((RecyclerView) this.z, false);
            }
            if ((j2 & j3) != 0) {
                androidx.camera.core.impl.utils.executor.i.b0((RecyclerView) this.z, observableArrayList);
            }
            if ((j2 & 52) != 0) {
                m.d((ImageView) this.x, iF2);
            }
            if ((j2 & 50) != 0) {
                l.K((ImageView) this.x, str, BucketKey$BucketKeyValue.AGGRESSIVE);
            }
        }
        j3 = 56;
        iF = 0;
        iF2 = 0;
        str = null;
        observableArrayList = null;
        if ((j2 & 49) != 0) {
            m.d((RecyclerView) this.z, iF);
        }
        if (j4 != 0) {
            androidx.camera.core.impl.utils.executor.i.W((RecyclerView) this.z, map);
            androidx.camera.core.impl.utils.executor.i.d0((RecyclerView) this.z, false);
        }
        if ((j2 & j3) != 0) {
            androidx.camera.core.impl.utils.executor.i.b0((RecyclerView) this.z, observableArrayList);
        }
        if ((j2 & 52) != 0) {
            m.d((ImageView) this.x, iF2);
        }
        if ((j2 & 50) != 0) {
            l.K((ImageView) this.x, str, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    private final void d0() {
        long j2;
        SpannableString spannableString;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        s sVar = (s) this.z;
        int iF = 0;
        SpannableString spannableString2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField = sVar != null ? sVar.f41107c : null;
                R(0, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.e();
                } else {
                    spannableString = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField2 = sVar != null ? sVar.f41108d : null;
                R(1, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            }
            spannableString2 = spannableString;
        }
        if ((j2 & 14) != 0) {
            m.Y((ConstraintLayout) this.x, iF);
        }
        if ((j2 & 13) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.A, spannableString2);
        }
    }

    private final void e0() {
        long j2;
        String str;
        String str2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dash.tracking.cards.subviewmodels.a aVar = (in.swiggy.android.dash.tracking.cards.subviewmodels.a) this.z;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            str = null;
            str2 = null;
        } else {
            str = aVar.f41216a;
            str2 = aVar.b;
        }
        if (j3 != 0) {
            ImageView imageView = (ImageView) this.x;
            l.Q(imageView, str2, com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.commonsui.ui.h.golden_bullet), BucketKey$BucketKeyValue.PASSIVE);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
        }
    }

    private final void f0() {
        long j2;
        String str;
        int iF;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.explicitSignals.viewmodels.a aVar = (in.swiggy.android.feature.explicitSignals.viewmodels.a) this.x;
        long j3 = j2 & 3;
        Integer num = null;
        if (j3 != 0) {
            if (aVar != null) {
                str = aVar.f48676d;
                num = aVar.f48677e;
            } else {
                str = null;
            }
            iF = z.F(num);
        } else {
            str = null;
            iF = 0;
        }
        if (j3 != 0) {
            ((SwiggyImageView) this.z).setImageResource(iF);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
        }
    }

    private final void i0() {
        long j2;
        String str;
        int iIntValue;
        String strK4;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.diagnostics.filestorage.items.a aVar = (in.swiggy.android.feature.diagnostics.filestorage.items.a) this.A;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            str = null;
            iIntValue = 0;
            strK4 = null;
        } else {
            str = aVar.w;
            strK4 = aVar.k4();
            iIntValue = ((Number) aVar.x.getF87262a()).intValue();
        }
        if (j3 != 0) {
            m.i0((TextView) this.z, iIntValue);
            com.bumptech.glide.d.y0((TextView) this.z, str);
            com.bumptech.glide.d.y0((TextView) this.x, strK4);
        }
    }

    private final void j0() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        w wVar = (w) this.A;
        long j3 = 3 & j2;
        k kVar = (j3 == 0 || wVar == null) ? null : wVar.f49448d;
        int i2 = 1;
        if (j3 != 0) {
            ComposeView composeView = (ComposeView) this.z;
            composeView.getClass();
            if (kVar != null) {
                composeView.setViewCompositionStrategy(n2.f8101a);
                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.utils.x(kVar, i2), true, 875381687));
            }
        }
        if ((j2 & 2) != 0) {
            com.facebook.appevents.c.Q((RelativeLayout) this.x, true);
        }
    }

    private final void l0() {
        long j2;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.l lVar = (in.swiggy.android.dish.dishviewmodels.l) this.A;
        long j3 = j2 & 3;
        boolean zBooleanValue = false;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar2 = null;
        if (j3 != 0) {
            if (lVar != null) {
                dVar2 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.d) lVar.f43608f.getF87262a();
                zBooleanValue = ((Boolean) lVar.f43607e.getF87262a()).booleanValue();
                z2 = lVar.b;
            } else {
                z2 = false;
            }
            in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar3 = dVar2;
            z = !zBooleanValue;
            zBooleanValue = z2;
            dVar = dVar3;
        } else {
            dVar = null;
            z = false;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0((ConstraintLayout) this.z, zBooleanValue);
            ((DishTagItem) this.x).setDataModel(dVar);
            com.facebook.appevents.c.z0((DishTagItem) this.x, z);
        }
    }

    private final void m0() {
        long j2;
        h1 h1Var;
        in.swiggy.android.dls.button.c cVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dish.reorder.a aVar = (in.swiggy.android.dish.reorder.a) this.z;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            h1Var = null;
            cVar = null;
        } else {
            h1Var = (h1) this.A;
            if (h1Var == null) {
                h1Var = new h1(22);
                this.A = h1Var;
            }
            h1Var.b = aVar;
            cVar = (in.swiggy.android.dls.button.c) aVar.f43801k.getF87262a();
        }
        if (j3 != 0) {
            ((FullWidthButton) this.x).setDataModel(cVar);
            com.facebook.appevents.c.o0((FullWidthButton) this.x, h1Var);
        }
    }

    private final void n0() {
        long j2;
        float dimension;
        String str;
        TextColor textColor;
        boolean z;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.menucommons.viewmodel.e eVar = (in.swiggy.android.menucommons.viewmodel.e) this.A;
        boolean z2 = false;
        TextColor textColor2 = null;
        if ((j2 & 7) != 0) {
            long j3 = j2 & 6;
            if (j3 != 0) {
                if (eVar != null) {
                    str = eVar.f56181a;
                    textColor = eVar.f56183d;
                    z = eVar.f56182c;
                } else {
                    z = false;
                    str = null;
                    textColor = null;
                }
                if (j3 != 0) {
                    j2 |= z ? 16L : 8L;
                }
                dimension = ((ConstraintLayout) this.z).getResources().getDimension(z ? in.swiggy.android.dls.h.spacing_x_small : in.swiggy.android.dls.h.spacing_small);
            } else {
                textColor = null;
                dimension = 0.0f;
                str = null;
            }
            ObservableBoolean observableBoolean = eVar != null ? eVar.f56184e : null;
            R(0, observableBoolean);
            z2 = observableBoolean != null ? observableBoolean.b : false;
            textColor2 = textColor;
        } else {
            dimension = 0.0f;
            str = null;
        }
        if ((6 & j2) != 0) {
            v.F((ConstraintLayout) this.z, dimension);
            ((DlsTextView) this.x).setTextColor(textColor2);
            com.bumptech.glide.d.y0((DlsTextView) this.x, str);
        }
        if ((j2 & 7) != 0) {
            com.facebook.appevents.c.z0((ConstraintLayout) this.z, z2);
        }
    }

    private final void p0() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        String str = (String) this.x;
        String str2 = (String) this.z;
        long j3 = 5 & j2;
        if ((j2 & 6) != 0) {
            ((FinalPriceView) this.A).setFinalPrice(str2);
        }
        if (j3 != 0) {
            ((FinalPriceView) this.A).setLabelText(str);
        }
    }

    private final void q0() {
        long j2;
        boolean z;
        int iIntValue;
        String str;
        float dimension;
        in.swiggy.android.dochatbot.viewmodels.g gVar;
        String str2;
        Resources resources;
        int i2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dochatbot.viewmodels.g gVar2 = (in.swiggy.android.dochatbot.viewmodels.g) this.A;
        long j3 = j2 & 3;
        String str3 = null;
        if (j3 != 0) {
            if (gVar2 != null) {
                in.swiggy.android.dochatbot.viewmodels.g gVar3 = gVar2.f45644e;
                str2 = gVar2.f45643d;
                iIntValue = ((Number) gVar2.f45647h.getF87262a()).intValue();
                str3 = (String) gVar2.f45648i.getF87262a();
                gVar = gVar3;
            } else {
                iIntValue = 0;
                gVar = null;
                str2 = null;
            }
            boolean zIsEmpty = str3 != null ? str3.isEmpty() : false;
            if (j3 != 0) {
                j2 |= zIsEmpty ? 8L : 4L;
            }
            z = !zIsEmpty;
            DlsTextView dlsTextView = (DlsTextView) this.z;
            if (zIsEmpty) {
                resources = dlsTextView.getResources();
                i2 = in.swiggy.android.dochatbot.b.dimen_16dp;
            } else {
                resources = dlsTextView.getResources();
                i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
            }
            dimension = resources.getDimension(i2);
            String str4 = str2;
            str = str3;
            str3 = str4;
        } else {
            z = false;
            iIntValue = 0;
            str = null;
            dimension = 0.0f;
            gVar = null;
        }
        if ((j2 & 3) != 0) {
            v.F((DlsTextView) this.z, dimension);
            q.c((DlsTextView) this.z, str3, gVar);
            com.facebook.appevents.c.z0((ImageView) this.x, z);
            l.J((ImageView) this.x, str, new ColorDrawable(iIntValue), BucketKey$BucketKeyValue.MODERATE_HIGH);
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
                            this.y |= 1;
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
                            this.y |= 1;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 4:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 7:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 128;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 5:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 6:
                return false;
            case 7:
                return false;
            case 8:
                return false;
            case 9:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 10:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 11:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 12:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 13:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 32;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 15:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 16:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 17:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 18:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return false;
            case 20:
                return false;
            case 21:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 22:
                return false;
            case 23:
                return false;
            case 24:
                return false;
            case 25:
                return false;
            case 26:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return false;
            case 28:
                return false;
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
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
                this.x = (in.swiggy.android.blpathways.viewmodel.c) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.blpathways.viewmodel.c) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 == i2) {
                    this.x = (in.swiggy.android.bottombar.d) obj;
                    synchronized (this) {
                        this.y |= 4;
                        break;
                    }
                    c(225);
                    C();
                    return true;
                }
                if (165 != i2) {
                    return false;
                }
                this.A = (ShimmerFrameLayout) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(165);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.mvvm.viewmodels.c) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.feature.search.facets.f) obj;
                synchronized (this) {
                    this.y |= 256;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj;
                R(2, wVar);
                this.x = wVar;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.feature.landing.viewmodel.l) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.locationhalfcard.viewmodels.g) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.A = (a0) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.discovery.pageviewmodels.k) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.rating.viewmodel.c) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.A = (j) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.A = (r) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.commonsui.ui.view.fullscreenvideo.b) obj;
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.dash.bulletText.b) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.z = (x) obj;
                synchronized (this) {
                    this.y |= 128;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.dash.timeline.list.viewModel.component.c) obj;
                synchronized (this) {
                    this.y |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.dash.timeline.list.viewModel.component.i) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.z = (s) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dash.tracking.cards.subviewmodels.a) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 20:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.feature.explicitSignals.viewmodels.a) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 21:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.feature.diagnostics.filestorage.items.a aVar = (in.swiggy.android.feature.diagnostics.filestorage.items.a) obj;
                R(0, aVar);
                this.A = aVar;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.A = (w) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (62 == i2) {
                    this.x = (String) obj;
                    synchronized (this) {
                        this.y |= 1;
                        break;
                    }
                    c(62);
                    C();
                    return true;
                }
                if (223 != i2) {
                    return false;
                }
                this.A = (Boolean) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(223);
                C();
                return true;
            case 24:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.dish.dishviewmodels.l) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 25:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dish.reorder.a) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 26:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.menucommons.viewmodel.e) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (61 == i2) {
                    this.x = (String) obj;
                    synchronized (this) {
                        this.y |= 1;
                        break;
                    }
                    c(61);
                    C();
                    return true;
                }
                if (60 != i2) {
                    return false;
                }
                this.z = (String) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(60);
                C();
                return true;
            case 28:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.dochatbot.viewmodels.g) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.dochatbot.viewmodels.h) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0233  */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0252  */
    /* JADX WARN: Code duplicated, block: B:182:0x0276  */
    /* JADX WARN: Code duplicated, block: B:198:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:257:0x0399  */
    /* JADX WARN: Code duplicated, block: B:286:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:371:0x0531  */
    /* JADX WARN: Code duplicated, block: B:396:0x058b  */
    /* JADX WARN: Code duplicated, block: B:399:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:402:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:420:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:462:0x0673  */
    /* JADX WARN: Code duplicated, block: B:478:0x069c  */
    /* JADX WARN: Code duplicated, block: B:481:0x06a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:482:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:484:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:487:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:488:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:506:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:508:0x0700  */
    /* JADX WARN: Code duplicated, block: B:511:0x070d  */
    /* JADX WARN: Code duplicated, block: B:514:0x071b  */
    /* JADX WARN: Code duplicated, block: B:517:0x072c  */
    /* JADX WARN: Code duplicated, block: B:520:0x073a  */
    /* JADX WARN: Code duplicated, block: B:522:0x074a  */
    /* JADX WARN: Code duplicated, block: B:525:0x0753  */
    /* JADX WARN: Code duplicated, block: B:528:0x0760  */
    /* JADX WARN: Code duplicated, block: B:531:0x0772  */
    /* JADX WARN: Code duplicated, block: B:600:0x085b  */
    /* JADX WARN: Code duplicated, block: B:722:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:730:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX WARN: Code duplicated, block: B:97:0x0129  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        c cVar;
        long j3;
        c cVar2;
        long j4;
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        in.swiggy.android.dls.imageloading.g gVar;
        int i2;
        int i3;
        ObservableField observableField;
        long j5;
        Drawable drawableQ;
        long j6;
        long j7;
        long j8;
        long j9;
        int i4;
        FilterUiType filterUiTypeT0;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        in.swiggy.android.listingkit.f fVar;
        ObservableArrayList observableArrayList;
        boolean z2;
        boolean z3;
        in.swiggy.android.feature.search.facets.e eVar;
        long j10;
        boolean z4;
        long j11;
        FilterGroup filterGroup;
        int i9;
        int i10;
        int i11;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        long j12;
        int i12;
        int i13;
        Map map;
        j0 j0Var;
        String str2;
        j0 j0Var2;
        long j13;
        String str3;
        ArrayList arrayList;
        long j14;
        Function0 function0;
        Integer num;
        Integer num2;
        long j15;
        in.swiggy.android.feature.landing.viewmodel.i iVar;
        t tVar;
        long j16;
        boolean z5;
        int i14;
        String str4;
        boolean z6;
        int i15;
        String str5;
        long j17;
        com.example.widget_inline_filters.databinding.b bVar;
        p pVar;
        com.example.widget_inline_filters.databinding.b bVar2;
        long j18;
        String str6;
        long j19;
        boolean z7;
        int i16;
        int i17;
        ArrayList arrayList2;
        in.swiggy.android.listingkit.f fVar2;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        int i18;
        ArrayList arrayList3;
        in.swiggy.android.listingkit.f fVar3;
        long j20;
        ObservableArrayList observableArrayList2;
        String str7;
        long j21;
        String str8;
        Function0 function1;
        SpannableString spannableString;
        SpannableString spannableString2;
        long j22;
        long j23;
        String str9;
        String str10;
        int i19 = 1;
        int i20 = 0;
        i = 0;
        i = 0;
        int i21 = 0;
        boolean z8 = 0;
        int i22 = 0;
        boolean z9 = false;
        z = false;
        boolean z10 = false;
        int i23 = 0;
        switch (this.w) {
            case 0:
                in.swiggy.android.blpathways.datamodel.g gVar2 = null;
                synchronized (this) {
                    j2 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.blpathways.viewmodel.c cVar3 = (in.swiggy.android.blpathways.viewmodel.c) this.x;
                long j24 = j2 & 7;
                if (j24 != 0) {
                    if ((j2 & 6) == 0 || cVar3 == null) {
                        cVar = null;
                    } else {
                        cVar = (c) this.A;
                        if (cVar == null) {
                            cVar = new c(0);
                            this.A = cVar;
                        }
                        cVar.b = cVar3;
                    }
                    ObservableField observableField2 = cVar3 != null ? cVar3.w : null;
                    R(0, observableField2);
                    if (observableField2 != null) {
                        gVar2 = (in.swiggy.android.blpathways.datamodel.g) observableField2.e();
                    }
                } else {
                    cVar = null;
                }
                if ((j2 & 6) != 0) {
                    com.facebook.appevents.c.o0((BlPathwaysView) this.z, cVar);
                }
                if (j24 != 0) {
                    ((BlPathwaysView) this.z).setDataModel(gVar2);
                    return;
                }
                return;
            case 1:
                in.swiggy.android.blpathways.datamodel.g gVar3 = null;
                synchronized (this) {
                    j3 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.blpathways.viewmodel.c cVar4 = (in.swiggy.android.blpathways.viewmodel.c) this.x;
                long j25 = j3 & 7;
                if (j25 != 0) {
                    if ((j3 & 6) == 0 || cVar4 == null) {
                        cVar2 = null;
                    } else {
                        cVar2 = (c) this.A;
                        if (cVar2 == null) {
                            cVar2 = new c(1);
                            this.A = cVar2;
                        }
                        cVar2.b = cVar4;
                    }
                    ObservableField observableField3 = cVar4 != null ? cVar4.w : null;
                    R(0, observableField3);
                    if (observableField3 != null) {
                        gVar3 = (in.swiggy.android.blpathways.datamodel.g) observableField3.e();
                    }
                } else {
                    cVar2 = null;
                }
                if ((j3 & 6) != 0) {
                    com.facebook.appevents.c.o0((VerticalBlPathwaysView) this.z, cVar2);
                }
                if (j25 != 0) {
                    ((VerticalBlPathwaysView) this.z).setDataModel(gVar3);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j4 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.bottombar.d dVar = (in.swiggy.android.bottombar.d) this.x;
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) this.A;
                if ((j4 & 31) != 0) {
                    if ((j4 & 21) == 0) {
                        i3 = 0;
                    } else {
                        ObservableInt observableInt6 = dVar != null ? dVar.t : null;
                        R(0, observableInt6);
                        if (observableInt6 != null) {
                            i3 = observableInt6.b;
                        } else {
                            i3 = 0;
                        }
                    }
                    if ((j4 & 30) != 0) {
                        if (dVar != null) {
                            observableField = dVar.f30790e;
                            gVar = dVar.f30792g;
                            hVar = dVar.f30791f;
                        } else {
                            hVar = null;
                            observableField = null;
                            gVar = null;
                        }
                        R(1, observableField);
                        str = observableField != null ? (String) observableField.e() : null;
                    } else {
                        hVar = null;
                        str = null;
                        gVar = null;
                    }
                    i2 = i3;
                } else {
                    hVar = null;
                    str = null;
                    gVar = null;
                    i2 = 0;
                }
                long j26 = j4 & 30;
                if ((j4 & 21) != 0) {
                    in.swiggy.android.widget.clustercard.di.a.G((AppCompatImageView) this.z, i2);
                }
                if (j26 != 0) {
                    com.facebook.appevents.c.G((AppCompatImageView) this.z, str, hVar, gVar, shimmerFrameLayout);
                    return;
                }
                return;
            case 3:
                in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = null;
                synchronized (this) {
                    j5 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.mvvm.viewmodels.c cVar5 = (in.swiggy.android.mvvm.viewmodels.c) this.x;
                if ((j5 & 15) != 0) {
                    long j27 = j5 & 13;
                    if (j27 != 0) {
                        ObservableField observableField4 = cVar5 != null ? cVar5.o : null;
                        R(0, observableField4);
                        boolean zG = z.G(observableField4 != null ? (Boolean) observableField4.e() : null);
                        if (j27 != 0) {
                            j5 = zG ? j5 | 32 : j5 | 16;
                        }
                        drawableQ = com.bumptech.glide.e.q(((FrameLayout) this.A).getContext(), zG ? in.swiggy.dls.componentkit.f.dls_ck_gourmet_crouton_container_bg : in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg);
                    } else {
                        drawableQ = null;
                    }
                    if ((j5 & 14) != 0) {
                        ObservableField observableField5 = cVar5 != null ? cVar5.f58084l : null;
                        R(1, observableField5);
                        if (observableField5 != null) {
                            iVar2 = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField5.e();
                        }
                    }
                } else {
                    drawableQ = null;
                }
                if ((j5 & 8) != 0) {
                    in.swiggy.android.utils.m.j((CroutonView) this.z);
                }
                if ((j5 & 14) != 0) {
                    ((CroutonView) this.z).setDataModel(iVar2);
                }
                if ((j5 & 13) != 0) {
                    in.swiggy.android.utils.m.k((FrameLayout) this.A, drawableQ);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j6 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.feature.search.facets.f fVar4 = (in.swiggy.android.feature.search.facets.f) this.x;
                if ((1023 & j6) != 0) {
                    if ((j6 & 769) == 0) {
                        z = false;
                    } else {
                        ObservableBoolean observableBoolean = fVar4 != null ? fVar4.L : null;
                        R(0, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                    long j28 = j6 & 898;
                    j8 = 832;
                    if (j28 != 0) {
                        observableArrayList = fVar4 != null ? fVar4.K : null;
                        T(1, observableArrayList);
                        boolean zIsEmpty = observableArrayList != null ? observableArrayList.isEmpty() : false;
                        z2 = !zIsEmpty;
                        if (j28 != 0) {
                            j6 = !zIsEmpty ? j6 | 2048 : j6 | FileUtils.ONE_KB;
                        }
                    } else {
                        z2 = false;
                        observableArrayList = null;
                    }
                    if ((j6 & 770) == 0 || fVar4 == null) {
                        j9 = 768;
                        z3 = false;
                        filterUiTypeT0 = null;
                    } else {
                        filterUiTypeT0 = fVar4.T0();
                        j9 = 768;
                        z3 = fVar4.F;
                    }
                    if ((j6 & 804) != 0) {
                        if (fVar4 != null) {
                            observableInt3 = fVar4.X1;
                            observableInt2 = fVar4.W1;
                        } else {
                            observableInt2 = null;
                            observableInt3 = null;
                        }
                        R(2, observableInt3);
                        R(5, observableInt2);
                        i7 = observableInt3 != null ? observableInt3.b : 0;
                        i9 = observableInt2 != null ? observableInt2.b : 0;
                    } else {
                        i9 = 0;
                        i7 = 0;
                    }
                    if ((j6 & 776) == 0) {
                        i10 = 0;
                    } else {
                        ObservableInt observableInt7 = fVar4 != null ? fVar4.E : null;
                        R(3, observableInt7);
                        if (observableInt7 != null) {
                            i10 = observableInt7.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j6 & 784) != 0) {
                        ObservableInt observableInt8 = fVar4 != null ? fVar4.G : null;
                        j7 = 0;
                        R(4, observableInt8);
                        i8 = observableInt8 != null ? observableInt8.b : 0;
                        if ((j6 & j9) != j7 || fVar4 == null) {
                            fVar = null;
                            eVar = null;
                        } else {
                            fVar = fVar4.x1;
                            eVar = fVar4.k2;
                        }
                        if ((j6 & 832) != j7) {
                            if (fVar4 != null) {
                                observableInt = (ObservableInt) fVar4.I.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            i11 = i10;
                            R(6, observableInt);
                            if (observableInt != null) {
                                int i24 = observableInt.b;
                                i6 = i9;
                                i5 = i24;
                                i4 = i11;
                            }
                        } else {
                            i11 = i10;
                        }
                        i6 = i9;
                        i4 = i11;
                        i5 = 0;
                    } else {
                        j7 = 0;
                    }
                    if ((j6 & j9) != j7) {
                        fVar = null;
                        eVar = null;
                    } else {
                        fVar = null;
                        eVar = null;
                    }
                    if ((j6 & 832) != j7) {
                        if (fVar4 != null) {
                            observableInt = (ObservableInt) fVar4.I.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        i11 = i10;
                        R(6, observableInt);
                        if (observableInt != null) {
                            int i25 = observableInt.b;
                            i6 = i9;
                            i5 = i25;
                            i4 = i11;
                        }
                    } else {
                        i11 = i10;
                    }
                    i6 = i9;
                    i4 = i11;
                    i5 = 0;
                } else {
                    j7 = 0;
                    j8 = 832;
                    j9 = 768;
                    i4 = 0;
                    filterUiTypeT0 = null;
                    i5 = 0;
                    i6 = 0;
                    z = false;
                    i7 = 0;
                    i8 = 0;
                    fVar = null;
                    observableArrayList = null;
                    z2 = false;
                    z3 = false;
                    eVar = null;
                }
                if ((j6 & 2048) != j7) {
                    ObservableBoolean observableBoolean2 = fVar4 != null ? fVar4.O : null;
                    j10 = j6;
                    R(7, observableBoolean2);
                    z4 = observableBoolean2 != null ? observableBoolean2.b : false;
                    j11 = j10 & 898;
                    if (j11 != j7 || !z2) {
                        z4 = false;
                    }
                    if (j11 != j7) {
                        com.facebook.appevents.c.z0((LinearLayoutCompat) this.z, z4);
                    }
                    if ((j10 & 776) != j7) {
                        v.F((FilterGroup) this.A, i4);
                    }
                    if ((j10 & 784) != j7) {
                        ((FilterGroup) this.A).b.o.f(i8);
                    }
                    if ((j10 & j8) != j7) {
                        v.A((FilterGroup) this.A, i5);
                    }
                    if ((j10 & j9) != j7) {
                        ((FilterGroup) this.A).setAnalyticsImpressionHandler(fVar);
                        filterGroup = (FilterGroup) this.A;
                        filterGroup.getClass();
                        if (eVar != null) {
                            filterGroup.setOnScrollListener(eVar);
                        }
                    }
                    if ((j10 & 769) != j7) {
                        ((FilterGroup) this.A).setTooltipVisibility(z);
                    }
                    if ((j10 & 770) != j7) {
                        in.swiggy.android.notificationkit.processors.b.G((FilterGroup) this.A, observableArrayList, null, filterUiTypeT0, Boolean.valueOf(z3));
                    }
                    if ((j10 & 804) != j7) {
                        FilterGroup filterGroup2 = (FilterGroup) this.A;
                        filterGroup2.getClass();
                        in.swiggy.android.filtergroup.b bVar3 = filterGroup2.b;
                        bVar3.f50696j.f(i6);
                        bVar3.f50696j.b();
                        bVar3.f50697k.f(i7);
                        return;
                    }
                    return;
                }
                j10 = j6;
                j11 = j10 & 898;
                if (j11 != j7) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if (j11 != j7) {
                    com.facebook.appevents.c.z0((LinearLayoutCompat) this.z, z4);
                }
                if ((j10 & 776) != j7) {
                    v.F((FilterGroup) this.A, i4);
                }
                if ((j10 & 784) != j7) {
                    ((FilterGroup) this.A).b.o.f(i8);
                }
                if ((j10 & j8) != j7) {
                    v.A((FilterGroup) this.A, i5);
                }
                if ((j10 & j9) != j7) {
                    ((FilterGroup) this.A).setAnalyticsImpressionHandler(fVar);
                    filterGroup = (FilterGroup) this.A;
                    filterGroup.getClass();
                    if (eVar != null) {
                        filterGroup.setOnScrollListener(eVar);
                    }
                }
                if ((j10 & 769) != j7) {
                    ((FilterGroup) this.A).setTooltipVisibility(z);
                }
                if ((j10 & 770) != j7) {
                    in.swiggy.android.notificationkit.processors.b.G((FilterGroup) this.A, observableArrayList, null, filterUiTypeT0, Boolean.valueOf(z3));
                }
                if ((j10 & 804) != j7) {
                    FilterGroup filterGroup3 = (FilterGroup) this.A;
                    filterGroup3.getClass();
                    in.swiggy.android.filtergroup.b bVar4 = filterGroup3.b;
                    bVar4.f50696j.f(i6);
                    bVar4.f50696j.b();
                    bVar4.f50697k.f(i7);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j12 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) this.x;
                if ((j12 & 31) != 0) {
                    if ((j12 & 29) == 0) {
                        map = null;
                    } else {
                        ObservableField observableField6 = wVar != null ? wVar.H5 : null;
                        R(0, observableField6);
                        in.swiggy.android.widget.multisizemxn.item.d dVar2 = observableField6 != null ? (in.swiggy.android.widget.multisizemxn.item.d) observableField6.e() : null;
                        ObservableField observableField7 = dVar2 != null ? dVar2.f75923i : null;
                        R(3, observableField7);
                        if (observableField7 != null) {
                            map = (Map) observableField7.e();
                        } else {
                            map = null;
                        }
                    }
                    if ((j12 & 20) == 0 || wVar == null) {
                        j0Var2 = null;
                    } else {
                        j0Var2 = (j0) this.A;
                        if (j0Var2 == null) {
                            j0Var2 = new j0(i19);
                            this.A = j0Var2;
                        }
                        j0Var2.b = wVar;
                    }
                    if ((j12 & 22) != 0) {
                        ObservableField observableField8 = wVar != null ? wVar.G5 : null;
                        R(1, observableField8);
                        in.swiggy.android.mndutils.model.i iVar3 = observableField8 != null ? (in.swiggy.android.mndutils.model.i) observableField8.e() : null;
                        if (iVar3 != null) {
                            i20 = iVar3.b;
                            String str11 = iVar3.f57209a;
                            int i26 = iVar3.f57213f;
                            i12 = iVar3.f57212e;
                            i13 = i26;
                            str2 = str11;
                            j0Var = j0Var2;
                        }
                        if ((j12 & 22) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.R((DLSLottieAnimationView) this.z, i20);
                            u.v((DLSLottieAnimationView) this.z, str2, i12, i13, null, null, null, null, null, null, null, null);
                        }
                        if ((j12 & 20) != 0) {
                            com.facebook.appevents.c.o0((DLSLottieAnimationView) this.z, j0Var);
                        }
                        if ((j12 & 29) != 0) {
                            u.x((DLSLottieAnimationView) this.z, map);
                            return;
                        }
                        return;
                    }
                    i12 = 0;
                    i13 = 0;
                    j0Var = j0Var2;
                } else {
                    i12 = 0;
                    i13 = 0;
                    map = null;
                    j0Var = null;
                }
                str2 = null;
                if ((j12 & 22) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.R((DLSLottieAnimationView) this.z, i20);
                    u.v((DLSLottieAnimationView) this.z, str2, i12, i13, null, null, null, null, null, null, null, null);
                }
                if ((j12 & 20) != 0) {
                    com.facebook.appevents.c.o0((DLSLottieAnimationView) this.z, j0Var);
                }
                if ((j12 & 29) != 0) {
                    u.x((DLSLottieAnimationView) this.z, map);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j13 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.feature.landing.viewmodel.l lVar = (in.swiggy.android.feature.landing.viewmodel.l) this.A;
                long j29 = j13 & 3;
                if (j29 == 0 || lVar == null) {
                    str3 = null;
                    arrayList = null;
                } else {
                    arrayList = lVar.f49401g;
                    str3 = lVar.f49400f;
                }
                long j30 = j13 & 2;
                HashMap map2 = j30 != 0 ? (HashMap) in.swiggy.android.feature.search.a.f50159a.getF87262a() : null;
                if (j29 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str3);
                    in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.x, arrayList);
                }
                if (j30 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.x, map2, true, false, null, null, 0, 0, null, false, null);
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j14 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.locationhalfcard.viewmodels.g gVar4 = (in.swiggy.android.locationhalfcard.viewmodels.g) this.A;
                long j31 = j14 & 3;
                if (j31 == 0 || gVar4 == null) {
                    function0 = null;
                    num = null;
                    num2 = null;
                } else {
                    num2 = gVar4.f55569g;
                    num = gVar4.f55568f;
                    Function0 function2 = gVar4.f55567e;
                    i23 = gVar4.f55566d;
                    function0 = function2;
                }
                if (j31 != 0) {
                    in.swiggy.android.widget.list.label.di.a.F((SwiggyTextView) this.z, num2);
                    in.swiggy.android.widget.list.label.di.a.F((SwiggyTextView) this.x, num);
                    com.facebook.appevents.c.o0((SwiggyTextView) this.x, function0);
                    m.d((SwiggyTextView) this.x, i23);
                    return;
                }
                return;
            case 8:
                synchronized (this) {
                    j15 = this.y;
                    this.y = 0L;
                    break;
                }
                a0 a0Var = (a0) this.A;
                long j32 = j15 & 3;
                if (j32 == 0 || a0Var == null) {
                    iVar = null;
                    tVar = null;
                } else {
                    tVar = a0Var.f49356e;
                    iVar = a0Var.f49358g;
                }
                if (j32 != 0) {
                    in.swiggy.android.widget.clustercard.di.a.E((ComposeView) this.z, tVar, iVar);
                }
                if ((j15 & 2) != 0) {
                    com.facebook.appevents.c.Q((RelativeLayout) this.x, true);
                    return;
                }
                return;
            case 9:
                synchronized (this) {
                    j16 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) this.z;
                if ((j16 & 31) != 0) {
                    o oVarK4 = kVar != null ? kVar.k4() : null;
                    if ((j16 & 26) == 0) {
                        i19 = 0;
                        i15 = 0;
                        str5 = null;
                    } else {
                        ObservableField observableField9 = oVarK4 != null ? oVarK4.e1 : null;
                        R(1, observableField9);
                        in.swiggy.android.lottieloader.j jVar = observableField9 != null ? (in.swiggy.android.lottieloader.j) observableField9.e() : null;
                        if (jVar != null) {
                            str5 = jVar.f55612a;
                            i15 = -1;
                        } else {
                            i19 = 0;
                            i15 = 0;
                            str5 = null;
                        }
                    }
                    long j33 = j16 & 29;
                    if (j33 != 0) {
                        ObservableBoolean observableBoolean3 = oVarK4 != null ? oVarK4.c1 : null;
                        R(2, observableBoolean3);
                        z5 = observableBoolean3 != null ? observableBoolean3.b : false;
                        if (j33 != 0) {
                            j16 = z5 ? j16 | 64 : j16 | 32;
                        }
                    } else {
                        z5 = false;
                    }
                    str4 = str5;
                    i14 = i15;
                } else {
                    z5 = false;
                    i14 = 0;
                    i19 = 0;
                    str4 = null;
                }
                if ((j16 & 64) == 0) {
                    z6 = false;
                } else {
                    o0 o0VarT4 = kVar != null ? kVar.t4() : null;
                    ObservableBoolean observableBoolean4 = o0VarT4 != null ? o0VarT4.v4 : null;
                    R(0, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z6 = observableBoolean4.b;
                    } else {
                        z6 = false;
                    }
                }
                long j34 = j16 & 29;
                if (j34 != 0 && z5) {
                    z10 = z6;
                }
                if (j34 != 0) {
                    com.facebook.appevents.c.z0((ConstraintLayout) this.x, z10);
                }
                if ((j16 & 26) != 0) {
                    DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) this.A;
                    u.v(dLSLottieAnimationView, str4, i14, i19, com.bumptech.glide.e.q(dLSLottieAnimationView.getContext(), in.swiggy.android.commonsui.ui.h.image_placeholder), "LottieFullScreenShimmerViewModel", null, null, null, null, null, Boolean.TRUE);
                    return;
                }
                return;
            case 10:
                synchronized (this) {
                    j17 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.feature.rating.viewmodel.c cVar6 = (in.swiggy.android.feature.rating.viewmodel.c) this.z;
                long j35 = j17 & 7;
                if (j35 != 0) {
                    if ((j17 & 6) == 0 || cVar6 == null) {
                        bVar2 = null;
                        pVar = null;
                    } else {
                        bVar2 = (com.example.widget_inline_filters.databinding.b) this.A;
                        if (bVar2 == null) {
                            bVar2 = new com.example.widget_inline_filters.databinding.b(12);
                            this.A = bVar2;
                        }
                        bVar2.b = cVar6;
                        pVar = cVar6.f50012f;
                    }
                    ObservableBoolean observableBoolean5 = cVar6 != null ? cVar6.f50011e : null;
                    R(0, observableBoolean5);
                    z9 = observableBoolean5 != null ? observableBoolean5.b : false;
                    bVar = bVar2;
                } else {
                    bVar = null;
                    pVar = null;
                }
                if (j35 != 0) {
                    ((CompactInlineChip) this.x).setChecked(z9);
                }
                if ((j17 & 6) != 0) {
                    com.facebook.appevents.c.o0((CompactInlineChip) this.x, bVar);
                    ((CompactInlineChip) this.x).setDataModel(pVar);
                    return;
                }
                return;
            case 11:
                synchronized (this) {
                    j18 = this.y;
                    this.y = 0L;
                    break;
                }
                j jVar2 = (j) this.A;
                long j36 = j18 & 7;
                if (j36 == 0) {
                    str6 = null;
                } else {
                    ObservableField observableField10 = jVar2 != null ? jVar2.f50045a : null;
                    R(0, observableField10);
                    if (observableField10 != null) {
                        str6 = (String) observableField10.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j18 & 4) != 0) {
                    FrameLayout frameLayout = (FrameLayout) this.z;
                    in.swiggy.android.instamart_widgets.di.a.M(frameLayout, frameLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp), ((FrameLayout) this.z).getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp), ((FrameLayout) this.z).getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp), ((FrameLayout) this.z).getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp), z.n((FrameLayout) this.z, in.swiggy.android.grouporder.b.white));
                }
                if (j36 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str6);
                    return;
                }
                return;
            case 12:
                synchronized (this) {
                    j19 = this.y;
                    this.y = 0L;
                    break;
                }
                r rVar = (r) this.A;
                long j37 = 8 & j19;
                HashMap map3 = j37 != 0 ? (HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59452d.getF87262a() : null;
                long j38 = j19 & 15;
                if (j38 != 0) {
                    if (rVar != null) {
                        observableInt4 = rVar.g1;
                        observableInt5 = rVar.p1;
                    } else {
                        observableInt4 = null;
                        observableInt5 = null;
                    }
                    R(0, observableInt4);
                    R(1, observableInt5);
                    i16 = observableInt4 != null ? observableInt4.b : 0;
                    i17 = observableInt5 != null ? observableInt5.b : 0;
                    if ((j19 & 12) != 0) {
                        if (rVar != null) {
                            int i27 = rVar.C0;
                            arrayList3 = rVar.P;
                            boolean z11 = rVar.F;
                            fVar3 = rVar.e1;
                            i18 = i27;
                            z8 = z11;
                        } else {
                            i18 = 0;
                            arrayList3 = null;
                            fVar3 = null;
                        }
                        boolean z12 = !z8;
                        i22 = i18;
                        z7 = z12 ? 1 : 0;
                        arrayList2 = arrayList3;
                        fVar2 = fVar3;
                    } else {
                        z7 = false;
                    }
                    if ((j19 & 12) != 0) {
                        v.F((SwiggyCommonRecyclerView) this.z, i22);
                        in.swiggy.android.commonsui.bindingadapters.g.o0((SwiggyCommonRecyclerView) this.z, fVar2);
                        in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.z, arrayList2);
                        com.facebook.appevents.c.z0((FrameLayout) this.x, z7);
                    }
                    if (j37 != 0) {
                        in.swiggy.android.g.a((SwiggyCommonRecyclerView) this.z);
                        in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.z, map3, false, false, null, null, 0, 0, null, false, null);
                    }
                    if (j38 != 0) {
                        in.swiggy.android.mxn.bindingadapters.w.x((SwiggyCommonRecyclerView) this.z, i16, i17);
                        return;
                    }
                    return;
                }
                z7 = false;
                i16 = 0;
                i17 = 0;
                arrayList2 = null;
                fVar2 = null;
                if ((j19 & 12) != 0) {
                    v.F((SwiggyCommonRecyclerView) this.z, i22);
                    in.swiggy.android.commonsui.bindingadapters.g.o0((SwiggyCommonRecyclerView) this.z, fVar2);
                    in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.z, arrayList2);
                    com.facebook.appevents.c.z0((FrameLayout) this.x, z7);
                }
                if (j37 != 0) {
                    in.swiggy.android.g.a((SwiggyCommonRecyclerView) this.z);
                    in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.z, map3, false, false, null, null, 0, 0, null, false, null);
                }
                if (j38 != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.x((SwiggyCommonRecyclerView) this.z, i16, i17);
                    return;
                }
                return;
            case 13:
                Z();
                return;
            case 14:
                synchronized (this) {
                    j20 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.dash.bulletText.b bVar5 = (in.swiggy.android.dash.bulletText.b) this.x;
                long j39 = j20 & 7;
                if (j39 != 0) {
                    str7 = ((j20 & 6) == 0 || bVar5 == null) ? null : bVar5.f40779a;
                    observableArrayList2 = bVar5 != null ? bVar5.b : null;
                    T(0, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                    str7 = null;
                }
                long j40 = j20 & 4;
                HashMap map4 = j40 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40777m.getF87262a() : null;
                if (j40 != 0) {
                    androidx.camera.core.impl.utils.executor.i.W((RecyclerView) this.A, map4);
                    androidx.camera.core.impl.utils.executor.i.d0((RecyclerView) this.A, true);
                }
                if (j39 != 0) {
                    androidx.camera.core.impl.utils.executor.i.b0((RecyclerView) this.A, observableArrayList2);
                }
                if ((j20 & 6) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str7);
                    return;
                }
                return;
            case 15:
                a0();
                return;
            case 16:
                c0();
                return;
            case 17:
                synchronized (this) {
                    j21 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.dash.timeline.list.viewModel.component.i iVar4 = (in.swiggy.android.dash.timeline.list.viewModel.component.i) this.x;
                if ((j21 & 15) != 0) {
                    if ((j21 & 13) == 0) {
                        spannableString2 = null;
                    } else {
                        ObservableField observableField11 = iVar4 != null ? iVar4.f41056h : null;
                        R(0, observableField11);
                        if (observableField11 != null) {
                            spannableString2 = (SpannableString) observableField11.e();
                        } else {
                            spannableString2 = null;
                        }
                    }
                    function1 = ((j21 & 12) == 0 || iVar4 == null) ? null : iVar4.f41058j;
                    if ((j21 & 14) == 0) {
                        spannableString = spannableString2;
                        str8 = null;
                    } else {
                        ObservableField observableField12 = iVar4 != null ? iVar4.f41057i : null;
                        R(1, observableField12);
                        if (observableField12 != null) {
                            str8 = (String) observableField12.e();
                            spannableString = spannableString2;
                        } else {
                            spannableString = spannableString2;
                            str8 = null;
                        }
                    }
                } else {
                    str8 = null;
                    function1 = null;
                    spannableString = null;
                }
                if ((j21 & 13) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.A, spannableString);
                }
                if ((j21 & 12) != 0) {
                    com.facebook.appevents.c.o0((DlsTextView) this.z, function1);
                }
                if ((j21 & 14) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str8);
                    return;
                }
                return;
            case 18:
                d0();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                e0();
                return;
            case 20:
                f0();
                return;
            case 21:
                i0();
                return;
            case 22:
                j0();
                return;
            case 23:
                synchronized (this) {
                    j22 = this.y;
                    this.y = 0L;
                    break;
                }
                String str12 = (String) this.x;
                Boolean bool = (Boolean) this.A;
                long j41 = 5 & j22;
                long j42 = j22 & 6;
                if (j41 != 0) {
                    com.bumptech.glide.d.y0((MaterialTextView) this.z, str12);
                }
                if (j42 != 0) {
                    m.e((MaterialTextView) this.z, bool);
                    return;
                }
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
                    j23 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.dochatbot.viewmodels.h hVar2 = (in.swiggy.android.dochatbot.viewmodels.h) this.A;
                if ((j23 & 15) != 0) {
                    if ((j23 & 13) == 0) {
                        str10 = null;
                    } else {
                        ObservableField observableField13 = hVar2 != null ? hVar2.f45650c : null;
                        R(0, observableField13);
                        if (observableField13 != null) {
                            str10 = (String) observableField13.e();
                        } else {
                            str10 = null;
                        }
                    }
                    if ((j23 & 14) != 0) {
                        ObservableInt observableInt9 = hVar2 != null ? hVar2.f45651d : null;
                        R(1, observableInt9);
                        if (observableInt9 != null) {
                            i21 = observableInt9.b;
                        }
                    }
                    str9 = str10;
                } else {
                    str9 = null;
                }
                if ((j23 & 14) != 0) {
                    m.c0(i21, (ConstraintLayout) this.z);
                }
                if ((j23 & 13) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str9);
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
                        return this.y != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            case 14:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            case 20:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
            case 21:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th22) {
                        throw th22;
                    }
                }
            case 22:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th23) {
                        throw th23;
                    }
                }
            case 23:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th24) {
                        throw th24;
                    }
                }
            case 24:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th25) {
                        throw th25;
                    }
                }
            case 25:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th26) {
                        throw th26;
                    }
                }
            case 26:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th28) {
                        throw th28;
                    }
                }
            case 28:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th29) {
                        throw th29;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.y != 0;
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
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.y = 512L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.y = 256L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.y = 32L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 24:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 25:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 26:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 28:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
        }
    }
}
