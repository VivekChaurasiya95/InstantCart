package in.swiggy.android.discovery.services;

import android.os.Bundle;
import androidx.fragment.app.l1;
import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42395a;
    public final /* synthetic */ LocationGPSFragmentDataHolder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f42396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f42397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f42398e;

    public /* synthetic */ g(LocationGPSFragmentDataHolder locationGPSFragmentDataHolder, Function0 function0, Function0 function1, Function0 function2, int i2) {
        this.f42395a = i2;
        this.b = locationGPSFragmentDataHolder;
        this.f42396c = function0;
        this.f42397d = function1;
        this.f42398e = function2;
    }

    @Override // androidx.fragment.app.l1
    public final void c(Bundle bundle, String str) {
        int i2 = this.f42395a;
        Function0 function0 = this.f42398e;
        Function0 function1 = this.f42397d;
        Function0 function2 = this.f42396c;
        LocationGPSFragmentDataHolder locationGPSFragmentDataHolder = this.b;
        switch (i2) {
            case 0:
                str.getClass();
                bundle.getClass();
                String string = bundle.getString("ACTION_TYPE");
                if (!Intrinsics.e(string, locationGPSFragmentDataHolder.f57178d)) {
                    if (!Intrinsics.e(string, locationGPSFragmentDataHolder.f57179e)) {
                        if (Intrinsics.e(string, "ACTION_DISMISS")) {
                            if (function0 == null) {
                                function0 = function1;
                            }
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    } else if (function1 != null) {
                        function1.invoke();
                    }
                } else if (function2 != null) {
                    function2.invoke();
                }
                break;
            default:
                str.getClass();
                bundle.getClass();
                String string2 = bundle.getString("ACTION_TYPE");
                if (Intrinsics.e(string2, locationGPSFragmentDataHolder.f57178d)) {
                    if (function2 != null) {
                        function2.invoke();
                    }
                    break;
                } else if (Intrinsics.e(string2, locationGPSFragmentDataHolder.f57179e)) {
                    if (function1 != null) {
                        function1.invoke();
                    }
                    break;
                } else if (Intrinsics.e(string2, "ACTION_DISMISS") && function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }
}
