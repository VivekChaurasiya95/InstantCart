package in.swiggy.android.commonsui.ui.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.base.SwiggyBaseDialogFragment;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.commonsui.utils.PaddingComposition;
import in.swiggy.android.commonsui.view.SwiggyFontTextView;
import in.swiggy.android.dls.q;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/commonsui/ui/fragment/CustomDialog;", "Lin/swiggy/android/commonsui/ui/base/SwiggyBaseDialogFragment;", "<init>", "()V", "in/swiggy/android/commonsui/ui/fragment/c", "in/swiggy/android/commonapp/navigator/a", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class CustomDialog extends SwiggyBaseDialogFragment {
    public boolean A0;
    public in.swiggy.android.commonsui.ui.databinding.e Q;
    public int R;
    public String T;
    public String U;
    public String V;
    public String W;
    public String X;
    public Function0 Y;
    public c Z;
    public in.swiggy.android.food.pmm.g c0;
    public boolean p0;
    public int S = -1;
    public AppType C0 = AppType.Swiggy;
    public BusinessLine c1 = BusinessLine.Food;

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        FragmentActivity activity;
        dialogInterface.getClass();
        in.swiggy.android.food.pmm.g gVar = this.c0;
        if (gVar != null) {
            gVar.invoke();
        }
        if (!this.A0 || getActivity() == null || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle bundleV1 = v1();
        if (bundleV1 != null) {
            this.R = bundleV1.getInt("mode");
            bundleV1.getInt("headerBackgroundRid");
            bundleV1.getInt("headerImageRid");
            this.S = bundleV1.getInt("dialogMessageRid");
            this.U = bundleV1.getString("dialogTitleString");
            this.T = bundleV1.getString("dialogMessageString");
            this.V = bundleV1.getString("positiveTextString");
            this.W = bundleV1.getString("negativeTextString");
            this.X = bundleV1.getString("neutralTextString");
            if (bundleV1.containsKey("paddingComposition")) {
                Serializable serializable = bundleV1.getSerializable("paddingComposition");
                if (serializable instanceof PaddingComposition) {
                    androidx.activity.a.z(serializable);
                    throw null;
                }
            }
            if (bundleV1.containsKey("roundedCornerRequired")) {
                this.p0 = bundleV1.getBoolean("roundedCornerRequired");
            }
            if (bundleV1.containsKey("headerMargin")) {
                Serializable serializable2 = bundleV1.getSerializable("headerMargin");
                if (serializable2 instanceof PaddingComposition) {
                    androidx.activity.a.z(serializable2);
                    throw null;
                }
            }
            if (bundleV1.containsKey("finishActivity")) {
                this.A0 = bundleV1.getBoolean("finishActivity");
            }
            if (bundleV1.containsKey("appType")) {
                Serializable serializable3 = bundleV1.getSerializable("appType");
                this.C0 = serializable3 instanceof AppType ? (AppType) serializable3 : null;
            }
            if (bundleV1.containsKey("businessLine")) {
                Serializable serializable4 = bundleV1.getSerializable("businessLine");
                this.c1 = serializable4 instanceof BusinessLine ? (BusinessLine) serializable4 : null;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        Window window;
        Window window2;
        Resources resources;
        super.onResume();
        Context context = getF30397e();
        WindowManager.LayoutParams attributes = null;
        DisplayMetrics displayMetrics = (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics();
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            attributes = window2.getAttributes();
        }
        if (displayMetrics == null || attributes == null) {
            return;
        }
        attributes.width = (displayMetrics.widthPixels / 100) * 90;
        attributes.height = -2;
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setAttributes(attributes);
    }

    @Override // in.swiggy.android.commonsui.ui.base.SwiggyBaseDialogFragment
    public final View u1(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        AppType appType = this.C0;
        if (appType == null) {
            appType = AppType.Swiggy;
        }
        if (appType == AppType.Instamart || this.c1 == BusinessLine.Instamart) {
            i2 = q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appType == AppType.Toing ? q.Theme_Swiggy_Storefront_Toing : q.Theme_Swiggy_Storefront_Light;
        }
        in.swiggy.android.commonsui.ui.databinding.e eVar = (in.swiggy.android.commonsui.ui.databinding.e) androidx.databinding.h.d(layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i2)), l.custom_dialog_layout_new, viewGroup, false, null);
        this.Q = eVar;
        if (eVar != null) {
            return eVar.f10142e;
        }
        return null;
    }

    @Override // in.swiggy.android.commonsui.ui.base.SwiggyBaseDialogFragment
    public final void w1() {
        SwiggyFontTextView swiggyFontTextView;
        SwiggyFontTextView swiggyFontTextView2;
        SwiggyFontTextView swiggyFontTextView3;
        SwiggyFontTextView swiggyFontTextView4;
        ConstraintLayout constraintLayout;
        LinearLayout linearLayout;
        SwiggyFontTextView swiggyFontTextView5;
        Resources resources;
        SwiggyFontTextView swiggyFontTextView6;
        Window window;
        RelativeLayout relativeLayout;
        SwiggyFontTextView swiggyFontTextView7;
        SwiggyFontTextView swiggyFontTextView8;
        SwiggyFontTextView swiggyFontTextView9;
        LinearLayout linearLayout2;
        SwiggyFontTextView swiggyFontTextView10;
        LinearLayout linearLayout3;
        ConstraintLayout constraintLayout2;
        int i2 = this.R;
        in.swiggy.android.commonsui.ui.databinding.e eVar = this.Q;
        final int i3 = 0;
        final int i4 = 1;
        if (i2 == 1) {
            if (eVar != null && (constraintLayout2 = eVar.D) != null) {
                constraintLayout2.setVisibility(8);
            }
            in.swiggy.android.commonsui.ui.databinding.e eVar2 = this.Q;
            if (eVar2 != null && (linearLayout3 = eVar2.C) != null) {
                linearLayout3.setVisibility(0);
            }
            in.swiggy.android.commonsui.ui.databinding.e eVar3 = this.Q;
            if (eVar3 != null && (swiggyFontTextView10 = eVar3.z) != null) {
                swiggyFontTextView10.setText(this.X);
            }
            in.swiggy.android.commonsui.ui.databinding.e eVar4 = this.Q;
            if (eVar4 != null && (linearLayout2 = eVar4.C) != null) {
                linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.commonsui.ui.fragment.b
                    public final /* synthetic */ CustomDialog b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = i3;
                        CustomDialog customDialog = this.b;
                        switch (i5) {
                            case 0:
                                customDialog.dismiss();
                                Function0 function0 = customDialog.Y;
                                if (function0 != null) {
                                }
                                break;
                            case 1:
                                customDialog.dismiss();
                                c cVar = customDialog.Z;
                                if (cVar != null) {
                                    cVar.c();
                                }
                                break;
                            default:
                                customDialog.dismiss();
                                c cVar2 = customDialog.Z;
                                if (cVar2 != null) {
                                    cVar2.e();
                                }
                                break;
                        }
                    }
                });
            }
        } else {
            if (eVar != null && (linearLayout = eVar.C) != null) {
                linearLayout.setVisibility(8);
            }
            in.swiggy.android.commonsui.ui.databinding.e eVar5 = this.Q;
            if (eVar5 != null && (constraintLayout = eVar5.D) != null) {
                constraintLayout.setVisibility(0);
            }
            in.swiggy.android.commonsui.ui.databinding.e eVar6 = this.Q;
            if (eVar6 != null && (swiggyFontTextView4 = eVar6.A) != null) {
                swiggyFontTextView4.setText(this.V);
            }
            in.swiggy.android.commonsui.ui.databinding.e eVar7 = this.Q;
            if (eVar7 != null && (swiggyFontTextView3 = eVar7.A) != null) {
                swiggyFontTextView3.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.commonsui.ui.fragment.b
                    public final /* synthetic */ CustomDialog b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = i4;
                        CustomDialog customDialog = this.b;
                        switch (i5) {
                            case 0:
                                customDialog.dismiss();
                                Function0 function0 = customDialog.Y;
                                if (function0 != null) {
                                }
                                break;
                            case 1:
                                customDialog.dismiss();
                                c cVar = customDialog.Z;
                                if (cVar != null) {
                                    cVar.c();
                                }
                                break;
                            default:
                                customDialog.dismiss();
                                c cVar2 = customDialog.Z;
                                if (cVar2 != null) {
                                    cVar2.e();
                                }
                                break;
                        }
                    }
                });
            }
            in.swiggy.android.commonsui.ui.databinding.e eVar8 = this.Q;
            if (eVar8 != null && (swiggyFontTextView2 = eVar8.y) != null) {
                swiggyFontTextView2.setText(this.W);
            }
            in.swiggy.android.commonsui.ui.databinding.e eVar9 = this.Q;
            if (eVar9 != null && (swiggyFontTextView = eVar9.y) != null) {
                final int i5 = 2;
                swiggyFontTextView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.commonsui.ui.fragment.b
                    public final /* synthetic */ CustomDialog b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i6 = i5;
                        CustomDialog customDialog = this.b;
                        switch (i6) {
                            case 0:
                                customDialog.dismiss();
                                Function0 function0 = customDialog.Y;
                                if (function0 != null) {
                                }
                                break;
                            case 1:
                                customDialog.dismiss();
                                c cVar = customDialog.Z;
                                if (cVar != null) {
                                    cVar.c();
                                }
                                break;
                            default:
                                customDialog.dismiss();
                                c cVar2 = customDialog.Z;
                                if (cVar2 != null) {
                                    cVar2.e();
                                }
                                break;
                        }
                    }
                });
            }
        }
        if (this.S == -1) {
            in.swiggy.android.commonsui.ui.databinding.e eVar10 = this.Q;
            if (eVar10 != null && (swiggyFontTextView9 = eVar10.x) != null) {
                swiggyFontTextView9.setText(this.T);
            }
        } else {
            try {
                k kVar = Result.b;
                in.swiggy.android.commonsui.ui.databinding.e eVar11 = this.Q;
                if (eVar11 != null && (swiggyFontTextView5 = eVar11.x) != null) {
                    FragmentActivity activity = getActivity();
                    swiggyFontTextView5.setText((activity == null || (resources = activity.getResources()) == null) ? null : resources.getString(this.S));
                }
            } catch (Throwable th) {
                k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        String str = this.U;
        in.swiggy.android.commonsui.ui.databinding.e eVar12 = this.Q;
        if (str != null) {
            if (eVar12 != null && (swiggyFontTextView8 = eVar12.B) != null) {
                swiggyFontTextView8.setVisibility(0);
            }
            in.swiggy.android.commonsui.ui.databinding.e eVar13 = this.Q;
            if (eVar13 != null && (swiggyFontTextView7 = eVar13.B) != null) {
                swiggyFontTextView7.setText(this.U);
            }
        } else if (eVar12 != null && (swiggyFontTextView6 = eVar12.B) != null) {
            swiggyFontTextView6.setVisibility(8);
        }
        if (this.p0) {
            in.swiggy.android.commonsui.ui.databinding.e eVar14 = this.Q;
            if (eVar14 != null && (relativeLayout = eVar14.w) != null) {
                relativeLayout.setBackgroundResource(in.swiggy.android.commonsui.ui.h.rectangular_white_rounded_corner_8);
            }
            Dialog dialog = getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return;
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public final void x1(in.swiggy.android.food.pmm.g gVar) {
        this.c0 = gVar;
    }

    public final void y1(Function0 function0) {
        this.Y = function0;
    }

    public final void z1(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar) {
        this.Z = jVar;
    }
}
