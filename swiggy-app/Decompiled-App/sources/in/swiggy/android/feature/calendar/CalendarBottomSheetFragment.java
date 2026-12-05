package in.swiggy.android.feature.calendar;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.dynamite.f;
import com.google.firebase.sessions.settings.RemoteSettings;
import dagger.internal.e;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/feature/calendar/CalendarBottomSheetFragment;", "Lin/swiggy/android/mvvm/view/bottomsheet/CustomBottomSheetDialogFragment;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CalendarBottomSheetFragment extends CustomBottomSheetDialogFragment {
    public static final /* synthetic */ int Y = 0;
    public e W;
    public final Lazy X;

    public CalendarBottomSheetFragment() {
        c cVar = new c(this, q.a(d.class), this);
        Lazy lazy = p.f32020a;
        this.X = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) cVar);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        View view = getView();
        if (view != null) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Strong);
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        f.t0(this);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            d dVarX1 = x1();
            dVarX1.getClass();
            Serializable serializable = arguments.getSerializable("CALENDAR_DATA");
            if (serializable != null) {
                dVarX1.f47815d = (CalendarData) serializable;
            }
            dVarX1.f47816e = arguments.getBoolean("REFRESH_PAGE");
            dVarX1.f47814c = arguments.getLong("SELECTED_DATE");
            String string = arguments.getString("SCREEN_NAME");
            dVarX1.f47817f = string;
            if (string == null || StringsKt.T(string)) {
                dVarX1.f47817f = "-";
            }
        }
        d dVarX2 = x1();
        if (dVarX2.f47815d == null || dVarX2.J3().getCalendarDetail().getStartDate() == 0) {
            dVarX2.f47818g.setValue(Boolean.TRUE);
            return;
        }
        if (dVarX2.f47814c == 0) {
            dVarX2.f47814c = dVarX2.J3().getCalendarDetail().getStartDate();
        }
        dVarX2.f47820i = new in.swiggy.android.feature.calendar.viewmodel.a(dVarX2.J3().getCalendarDetail().getStartDate(), dVarX2.J3().getCalendarDetail().getEndDate(), dVarX2.f47814c, dVarX2.f47822k);
        dVarX2.K3(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final int i2 = 0;
        x1().f47818g.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(19, new Function1(this) { // from class: in.swiggy.android.feature.calendar.a
            public final /* synthetic */ CalendarBottomSheetFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:108:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:113:0x00e2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:39:0x00b9 A[Catch: Exception -> 0x00e5, TryCatch #0 {Exception -> 0x00e5, blocks: (B:37:0x00aa, B:39:0x00b9, B:41:0x00c3, B:43:0x00c9, B:45:0x00cd, B:52:0x00df, B:53:0x00e2), top: B:108:0x00aa }] */
            /* JADX WARN: Code duplicated, block: B:45:0x00cd A[Catch: Exception -> 0x00e5, TryCatch #0 {Exception -> 0x00e5, blocks: (B:37:0x00aa, B:39:0x00b9, B:41:0x00c3, B:43:0x00c9, B:45:0x00cd, B:52:0x00df, B:53:0x00e2), top: B:108:0x00aa }] */
            /* JADX WARN: Code duplicated, block: B:47:0x00d5 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
            /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
            /* JADX WARN: Code duplicated, block: B:62:0x0106  */
            /* JADX WARN: Code duplicated, block: B:65:0x010c  */
            /* JADX WARN: Code duplicated, block: B:66:0x0113  */
            /* JADX WARN: Code duplicated, block: B:69:0x0118  */
            /* JADX WARN: Code duplicated, block: B:72:0x0121  */
            /* JADX WARN: Code duplicated, block: B:73:0x0128  */
            /* JADX WARN: Code duplicated, block: B:76:0x012c  */
            /* JADX WARN: Code duplicated, block: B:79:0x0137  */
            /* JADX WARN: Code duplicated, block: B:81:0x0140 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:82:0x0142  */
            /* JADX WARN: Code duplicated, block: B:83:0x0149  */
            /* JADX WARN: Code duplicated, block: B:87:0x0156  */
            /* JADX WARN: Code duplicated, block: B:88:0x0159  */
            /* JADX WARN: Code duplicated, block: B:91:0x016b  */
            /* JADX WARN: Code duplicated, block: B:92:0x0172  */
            /* JADX WARN: Code duplicated, block: B:94:0x0175  */
            /* JADX WARN: Code duplicated, block: B:95:0x017e  */
            /* JADX WARN: Code duplicated, block: B:98:0x0185  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String strT;
                boolean z;
                HttpUrl httpUrlV;
                int length;
                int iQ;
                int i3;
                int i4;
                char cCharAt;
                ArrayList arrayListL;
                String strQueryParameter;
                String strQueryParameter2;
                long j2;
                String string;
                String strQueryParameter3;
                String string2;
                k0 k0Var;
                String strQueryParameter4;
                List<String> listPathSegments;
                int i5 = i2;
                CalendarBottomSheetFragment calendarBottomSheetFragment = this.b;
                switch (i5) {
                    case 0:
                        int i6 = CalendarBottomSheetFragment.Y;
                        if (((Boolean) obj).booleanValue()) {
                            calendarBottomSheetFragment.dismissAllowingStateLoss();
                        }
                        break;
                    default:
                        String str = (String) obj;
                        int i7 = CalendarBottomSheetFragment.Y;
                        str.getClass();
                        if (!StringsKt.T(str) && (calendarBottomSheetFragment.getActivity() instanceof CollectionActivity)) {
                            FragmentActivity activity = calendarBottomSheetFragment.getActivity();
                            activity.getClass();
                            Fragment fragmentFindFragmentByTag = ((CollectionActivity) activity).getSupportFragmentManager().findFragmentByTag("CollectionFragment");
                            if (fragmentFindFragmentByTag instanceof CollectionFragment) {
                                in.swiggy.android.feature.collection.k0 k0Var2 = (in.swiggy.android.feature.collection.k0) ((CollectionFragment) fragmentFindFragmentByTag).u1();
                                k0Var2.getClass();
                                if (x.x(str, "swiggy://", false)) {
                                    strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                                } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                                    strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                                } else if (x.x(str, "toing://", false)) {
                                    strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
                                } else {
                                    if (x.x(str, "instamart://", false)) {
                                        strT = x.t(str, "instamart://", "https://www.swiggy.com/", false);
                                    } else {
                                        strT = str;
                                        z = false;
                                    }
                                    httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                                    if (!x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                                        try {
                                            length = str.length();
                                            iQ = StringsKt.Q(str, ':', 0, 6);
                                            i3 = iQ + 2;
                                            if (length > i3 && str.charAt(iQ + 1) == '/' && str.charAt(i3) == '/') {
                                                int i8 = iQ + 3;
                                                for (i4 = i8; i4 < length; i4++) {
                                                    cCharAt = str.charAt(i4);
                                                    if (cCharAt != '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                                        str.substring(i8, i4);
                                                    }
                                                    break;
                                                }
                                                str.substring(i8, i4);
                                            }
                                            break;
                                        } catch (Exception unused) {
                                        }
                                    } else if (httpUrlV != null) {
                                        httpUrlV.getHost();
                                    }
                                    if (httpUrlV != null) {
                                        httpUrlV.query();
                                    }
                                    if (httpUrlV != null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                                        arrayListL = a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                    } else {
                                        arrayListL = new ArrayList(listPathSegments);
                                    }
                                    if (httpUrlV != null) {
                                        httpUrlV.encodedPath();
                                    }
                                    if (httpUrlV != null) {
                                        strQueryParameter = httpUrlV.queryParameter("delivery_date");
                                    } else {
                                        strQueryParameter = null;
                                    }
                                    if (strQueryParameter == null) {
                                        strQueryParameter = "0";
                                    }
                                    k0Var2.b2 = Long.parseLong(strQueryParameter);
                                    if (httpUrlV != null) {
                                        strQueryParameter2 = httpUrlV.queryParameter("duration_offset");
                                    } else {
                                        strQueryParameter2 = null;
                                    }
                                    j2 = Long.parseLong(strQueryParameter2 != null ? strQueryParameter2 : "0");
                                    if (j2 > 0) {
                                        k0Var2.b2 = System.currentTimeMillis() + j2;
                                    }
                                    if (z) {
                                        if (httpUrlV != null) {
                                            strQueryParameter4 = httpUrlV.queryParameter("collection_id");
                                        } else {
                                            strQueryParameter4 = null;
                                        }
                                        if (strQueryParameter4 != null || (string = StringsKt.u0(strQueryParameter4).toString()) == null) {
                                            string = "";
                                        }
                                    } else {
                                        string = StringsKt.u0((String) arrayListL.get(1)).toString();
                                    }
                                    k0Var2.t3 = string;
                                    if (httpUrlV != null) {
                                        strQueryParameter3 = httpUrlV.queryParameter("tags");
                                    } else {
                                        strQueryParameter3 = null;
                                    }
                                    if (strQueryParameter3 != null) {
                                        string2 = StringsKt.u0(strQueryParameter3).toString();
                                    } else {
                                        string2 = null;
                                    }
                                    k0Var2.u3 = string2;
                                    k0Var = k0Var2.N3;
                                    if (k0Var != null) {
                                        k0Var.C2 = k0Var2.b2;
                                    }
                                    in.swiggy.android.feature.landing.viewmodel.f.A4(k0Var2, null, 3);
                                }
                                z = true;
                                httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                                if (x.x(str, "swiggy://", false)) {
                                    length = str.length();
                                    iQ = StringsKt.Q(str, ':', 0, 6);
                                    i3 = iQ + 2;
                                    if (length > i3) {
                                        int i9 = iQ + 3;
                                        while (i4 < length) {
                                            cCharAt = str.charAt(i4);
                                            if (cCharAt != '#') {
                                            }
                                            str.substring(i9, i4);
                                            break;
                                        }
                                        str.substring(i9, i4);
                                    }
                                } else {
                                    length = str.length();
                                    iQ = StringsKt.Q(str, ':', 0, 6);
                                    i3 = iQ + 2;
                                    if (length > i3) {
                                        int i10 = iQ + 3;
                                        while (i4 < length) {
                                            cCharAt = str.charAt(i4);
                                            if (cCharAt != '#') {
                                            }
                                            str.substring(i10, i4);
                                            break;
                                        }
                                        str.substring(i10, i4);
                                    }
                                }
                                if (httpUrlV != null) {
                                    httpUrlV.query();
                                }
                                if (httpUrlV != null) {
                                    arrayListL = a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                } else {
                                    arrayListL = a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                }
                                if (httpUrlV != null) {
                                    httpUrlV.encodedPath();
                                }
                                if (httpUrlV != null) {
                                    strQueryParameter = httpUrlV.queryParameter("delivery_date");
                                } else {
                                    strQueryParameter = null;
                                }
                                if (strQueryParameter == null) {
                                    strQueryParameter = "0";
                                }
                                k0Var2.b2 = Long.parseLong(strQueryParameter);
                                if (httpUrlV != null) {
                                    strQueryParameter2 = httpUrlV.queryParameter("duration_offset");
                                } else {
                                    strQueryParameter2 = null;
                                }
                                j2 = Long.parseLong(strQueryParameter2 != null ? strQueryParameter2 : "0");
                                if (j2 > 0) {
                                    k0Var2.b2 = System.currentTimeMillis() + j2;
                                }
                                if (z) {
                                    if (httpUrlV != null) {
                                        strQueryParameter4 = httpUrlV.queryParameter("collection_id");
                                    } else {
                                        strQueryParameter4 = null;
                                    }
                                    if (strQueryParameter4 != null) {
                                        string = "";
                                    } else {
                                        string = "";
                                    }
                                } else {
                                    string = StringsKt.u0((String) arrayListL.get(1)).toString();
                                }
                                k0Var2.t3 = string;
                                if (httpUrlV != null) {
                                    strQueryParameter3 = httpUrlV.queryParameter("tags");
                                } else {
                                    strQueryParameter3 = null;
                                }
                                if (strQueryParameter3 != null) {
                                    string2 = StringsKt.u0(strQueryParameter3).toString();
                                } else {
                                    string2 = null;
                                }
                                k0Var2.u3 = string2;
                                k0Var = k0Var2.N3;
                                if (k0Var != null) {
                                    k0Var.C2 = k0Var2.b2;
                                }
                                in.swiggy.android.feature.landing.viewmodel.f.A4(k0Var2, null, 3);
                            }
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i3 = 1;
        x1().f47819h.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(19, new Function1(this) { // from class: in.swiggy.android.feature.calendar.a
            public final /* synthetic */ CalendarBottomSheetFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:108:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:113:0x00e2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:39:0x00b9 A[Catch: Exception -> 0x00e5, TryCatch #0 {Exception -> 0x00e5, blocks: (B:37:0x00aa, B:39:0x00b9, B:41:0x00c3, B:43:0x00c9, B:45:0x00cd, B:52:0x00df, B:53:0x00e2), top: B:108:0x00aa }] */
            /* JADX WARN: Code duplicated, block: B:45:0x00cd A[Catch: Exception -> 0x00e5, TryCatch #0 {Exception -> 0x00e5, blocks: (B:37:0x00aa, B:39:0x00b9, B:41:0x00c3, B:43:0x00c9, B:45:0x00cd, B:52:0x00df, B:53:0x00e2), top: B:108:0x00aa }] */
            /* JADX WARN: Code duplicated, block: B:47:0x00d5 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
            /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
            /* JADX WARN: Code duplicated, block: B:62:0x0106  */
            /* JADX WARN: Code duplicated, block: B:65:0x010c  */
            /* JADX WARN: Code duplicated, block: B:66:0x0113  */
            /* JADX WARN: Code duplicated, block: B:69:0x0118  */
            /* JADX WARN: Code duplicated, block: B:72:0x0121  */
            /* JADX WARN: Code duplicated, block: B:73:0x0128  */
            /* JADX WARN: Code duplicated, block: B:76:0x012c  */
            /* JADX WARN: Code duplicated, block: B:79:0x0137  */
            /* JADX WARN: Code duplicated, block: B:81:0x0140 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:82:0x0142  */
            /* JADX WARN: Code duplicated, block: B:83:0x0149  */
            /* JADX WARN: Code duplicated, block: B:87:0x0156  */
            /* JADX WARN: Code duplicated, block: B:88:0x0159  */
            /* JADX WARN: Code duplicated, block: B:91:0x016b  */
            /* JADX WARN: Code duplicated, block: B:92:0x0172  */
            /* JADX WARN: Code duplicated, block: B:94:0x0175  */
            /* JADX WARN: Code duplicated, block: B:95:0x017e  */
            /* JADX WARN: Code duplicated, block: B:98:0x0185  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String strT;
                boolean z;
                HttpUrl httpUrlV;
                int length;
                int iQ;
                int i4;
                int i5;
                char cCharAt;
                ArrayList arrayListL;
                String strQueryParameter;
                String strQueryParameter2;
                long j2;
                String string;
                String strQueryParameter3;
                String string2;
                k0 k0Var;
                String strQueryParameter4;
                List<String> listPathSegments;
                int i6 = i3;
                CalendarBottomSheetFragment calendarBottomSheetFragment = this.b;
                switch (i6) {
                    case 0:
                        int i7 = CalendarBottomSheetFragment.Y;
                        if (((Boolean) obj).booleanValue()) {
                            calendarBottomSheetFragment.dismissAllowingStateLoss();
                        }
                        break;
                    default:
                        String str = (String) obj;
                        int i8 = CalendarBottomSheetFragment.Y;
                        str.getClass();
                        if (!StringsKt.T(str) && (calendarBottomSheetFragment.getActivity() instanceof CollectionActivity)) {
                            FragmentActivity activity = calendarBottomSheetFragment.getActivity();
                            activity.getClass();
                            Fragment fragmentFindFragmentByTag = ((CollectionActivity) activity).getSupportFragmentManager().findFragmentByTag("CollectionFragment");
                            if (fragmentFindFragmentByTag instanceof CollectionFragment) {
                                in.swiggy.android.feature.collection.k0 k0Var2 = (in.swiggy.android.feature.collection.k0) ((CollectionFragment) fragmentFindFragmentByTag).u1();
                                k0Var2.getClass();
                                if (x.x(str, "swiggy://", false)) {
                                    strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                                } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                                    strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                                } else if (x.x(str, "toing://", false)) {
                                    strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
                                } else {
                                    if (x.x(str, "instamart://", false)) {
                                        strT = x.t(str, "instamart://", "https://www.swiggy.com/", false);
                                    } else {
                                        strT = str;
                                        z = false;
                                    }
                                    httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                                    if (!x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                                        try {
                                            length = str.length();
                                            iQ = StringsKt.Q(str, ':', 0, 6);
                                            i4 = iQ + 2;
                                            if (length > i4 && str.charAt(iQ + 1) == '/' && str.charAt(i4) == '/') {
                                                int i10 = iQ + 3;
                                                for (i5 = i10; i5 < length; i5++) {
                                                    cCharAt = str.charAt(i5);
                                                    if (cCharAt != '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                                        str.substring(i10, i5);
                                                    }
                                                    break;
                                                }
                                                str.substring(i10, i5);
                                            }
                                            break;
                                        } catch (Exception unused) {
                                        }
                                    } else if (httpUrlV != null) {
                                        httpUrlV.getHost();
                                    }
                                    if (httpUrlV != null) {
                                        httpUrlV.query();
                                    }
                                    if (httpUrlV != null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                                        arrayListL = a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                    } else {
                                        arrayListL = new ArrayList(listPathSegments);
                                    }
                                    if (httpUrlV != null) {
                                        httpUrlV.encodedPath();
                                    }
                                    if (httpUrlV != null) {
                                        strQueryParameter = httpUrlV.queryParameter("delivery_date");
                                    } else {
                                        strQueryParameter = null;
                                    }
                                    if (strQueryParameter == null) {
                                        strQueryParameter = "0";
                                    }
                                    k0Var2.b2 = Long.parseLong(strQueryParameter);
                                    if (httpUrlV != null) {
                                        strQueryParameter2 = httpUrlV.queryParameter("duration_offset");
                                    } else {
                                        strQueryParameter2 = null;
                                    }
                                    j2 = Long.parseLong(strQueryParameter2 != null ? strQueryParameter2 : "0");
                                    if (j2 > 0) {
                                        k0Var2.b2 = System.currentTimeMillis() + j2;
                                    }
                                    if (z) {
                                        if (httpUrlV != null) {
                                            strQueryParameter4 = httpUrlV.queryParameter("collection_id");
                                        } else {
                                            strQueryParameter4 = null;
                                        }
                                        if (strQueryParameter4 != null || (string = StringsKt.u0(strQueryParameter4).toString()) == null) {
                                            string = "";
                                        }
                                    } else {
                                        string = StringsKt.u0((String) arrayListL.get(1)).toString();
                                    }
                                    k0Var2.t3 = string;
                                    if (httpUrlV != null) {
                                        strQueryParameter3 = httpUrlV.queryParameter("tags");
                                    } else {
                                        strQueryParameter3 = null;
                                    }
                                    if (strQueryParameter3 != null) {
                                        string2 = StringsKt.u0(strQueryParameter3).toString();
                                    } else {
                                        string2 = null;
                                    }
                                    k0Var2.u3 = string2;
                                    k0Var = k0Var2.N3;
                                    if (k0Var != null) {
                                        k0Var.C2 = k0Var2.b2;
                                    }
                                    in.swiggy.android.feature.landing.viewmodel.f.A4(k0Var2, null, 3);
                                }
                                z = true;
                                httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                                if (x.x(str, "swiggy://", false)) {
                                    length = str.length();
                                    iQ = StringsKt.Q(str, ':', 0, 6);
                                    i4 = iQ + 2;
                                    if (length > i4) {
                                        int i11 = iQ + 3;
                                        while (i5 < length) {
                                            cCharAt = str.charAt(i5);
                                            if (cCharAt != '#') {
                                            }
                                            str.substring(i11, i5);
                                            break;
                                        }
                                        str.substring(i11, i5);
                                    }
                                } else {
                                    length = str.length();
                                    iQ = StringsKt.Q(str, ':', 0, 6);
                                    i4 = iQ + 2;
                                    if (length > i4) {
                                        int i12 = iQ + 3;
                                        while (i5 < length) {
                                            cCharAt = str.charAt(i5);
                                            if (cCharAt != '#') {
                                            }
                                            str.substring(i12, i5);
                                            break;
                                        }
                                        str.substring(i12, i5);
                                    }
                                }
                                if (httpUrlV != null) {
                                    httpUrlV.query();
                                }
                                if (httpUrlV != null) {
                                    arrayListL = a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                } else {
                                    arrayListL = a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                }
                                if (httpUrlV != null) {
                                    httpUrlV.encodedPath();
                                }
                                if (httpUrlV != null) {
                                    strQueryParameter = httpUrlV.queryParameter("delivery_date");
                                } else {
                                    strQueryParameter = null;
                                }
                                if (strQueryParameter == null) {
                                    strQueryParameter = "0";
                                }
                                k0Var2.b2 = Long.parseLong(strQueryParameter);
                                if (httpUrlV != null) {
                                    strQueryParameter2 = httpUrlV.queryParameter("duration_offset");
                                } else {
                                    strQueryParameter2 = null;
                                }
                                j2 = Long.parseLong(strQueryParameter2 != null ? strQueryParameter2 : "0");
                                if (j2 > 0) {
                                    k0Var2.b2 = System.currentTimeMillis() + j2;
                                }
                                if (z) {
                                    if (httpUrlV != null) {
                                        strQueryParameter4 = httpUrlV.queryParameter("collection_id");
                                    } else {
                                        strQueryParameter4 = null;
                                    }
                                    if (strQueryParameter4 != null) {
                                        string = "";
                                    } else {
                                        string = "";
                                    }
                                } else {
                                    string = StringsKt.u0((String) arrayListL.get(1)).toString();
                                }
                                k0Var2.t3 = string;
                                if (httpUrlV != null) {
                                    strQueryParameter3 = httpUrlV.queryParameter("tags");
                                } else {
                                    strQueryParameter3 = null;
                                }
                                if (strQueryParameter3 != null) {
                                    string2 = StringsKt.u0(strQueryParameter3).toString();
                                } else {
                                    string2 = null;
                                }
                                k0Var2.u3 = string2;
                                k0Var = k0Var2.N3;
                                if (k0Var != null) {
                                    k0Var.C2 = k0Var2.b2;
                                }
                                in.swiggy.android.feature.landing.viewmodel.f.A4(k0Var2, null, 3);
                            }
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new b(this, i2), true, -8342434));
        in.swiggy.android.widget.grid.meals.view.di.a.C(composeView, Haptic.Strong);
        return composeView;
    }

    public final d x1() {
        return (d) this.X.getF87262a();
    }
}
