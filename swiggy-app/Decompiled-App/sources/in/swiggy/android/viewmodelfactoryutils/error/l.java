package in.swiggy.android.viewmodelfactoryutils.error;

import in.swiggy.android.tejas.commons.error.o;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends e {
    public l(String str, Function0 function0, Function0 function1) {
        this((in.swiggy.android.viewmodelfactoryutils.f) function0.invoke(), null, function1, str);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0174  */
    @Override // in.swiggy.android.viewmodelfactoryutils.error.e
    public final in.swiggy.android.viewmodelfactoryutils.f e(s sVar, in.swiggy.android.logging.error.a aVar, HashMap map, boolean z) {
        String string;
        String string2;
        int i2;
        Function0 function0;
        sVar.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        boolean z2 = sVar instanceof in.swiggy.android.tejas.commons.error.g;
        if (z2) {
            string = d().getString(in.swiggy.android.viewmodelfactoryutils.k.hang_on);
        } else if (sVar instanceof o) {
            string = d().getString(in.swiggy.android.viewmodelfactoryutils.k.throttle_error_toing);
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.j) {
            string = d().getString(in.swiggy.android.viewmodelfactoryutils.k.not_serving_here_just_yet);
        } else if (sVar instanceof q) {
            string = ((in.swiggy.android.commons.utils.contextservice.b) a()).J() ? d().getString(in.swiggy.android.viewmodelfactoryutils.k.hang_on) : d().getString(in.swiggy.android.viewmodelfactoryutils.k.internet_seems_off);
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.l) {
            string = d().getString(in.swiggy.android.viewmodelfactoryutils.k.internet_seems_off);
        } else {
            string = sVar instanceof in.swiggy.android.tejas.commons.error.k ? d().getString(in.swiggy.android.viewmodelfactoryutils.k.activity_profile_no_saved_addresses_text) : null;
        }
        ref$ObjectRef.f87429a = string;
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        if (z2) {
            string2 = d().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorting_this_out);
        } else if (sVar instanceof o) {
            string2 = d().getString(in.swiggy.android.viewmodelfactoryutils.k.throttle_error_toing_desc);
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.j) {
            string2 = d().getString(in.swiggy.android.viewmodelfactoryutils.k.coming_soon_with_full_flavour);
        } else if (sVar instanceof q) {
            string2 = ((in.swiggy.android.commons.utils.contextservice.b) a()).J() ? d().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorting_this_out) : d().getString(in.swiggy.android.viewmodelfactoryutils.k.no_internet_desc_toing);
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.l) {
            string2 = d().getString(in.swiggy.android.viewmodelfactoryutils.k.no_internet_desc_toing);
        } else {
            string2 = sVar instanceof in.swiggy.android.tejas.commons.error.k ? d().getString(in.swiggy.android.viewmodelfactoryutils.k.activity_profile_no_address_info_text) : null;
        }
        ref$ObjectRef2.f87429a = string2;
        if (z2 || (sVar instanceof o) || (sVar instanceof in.swiggy.android.tejas.commons.error.j)) {
            c();
            i2 = in.swiggy.android.viewmodelfactoryutils.h.error_internal;
        } else if (sVar instanceof q) {
            if (((in.swiggy.android.commons.utils.contextservice.b) a()).J()) {
                c();
                i2 = in.swiggy.android.viewmodelfactoryutils.h.error_internal;
            } else {
                c();
                i2 = in.swiggy.android.commonsui.ui.h.error_descriptive;
            }
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.l) {
            c();
            i2 = in.swiggy.android.commonsui.ui.h.error_descriptive;
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.k) {
            c();
            i2 = in.swiggy.android.viewmodelfactoryutils.h.error_internal;
        } else {
            i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
        }
        int i3 = i2;
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        String str = "internal-server-error";
        if (!z2 && !(sVar instanceof o)) {
            if (sVar instanceof in.swiggy.android.tejas.commons.error.j) {
                str = "click-location-unserviceable-retry";
            } else {
                str = "internet-error";
                if (sVar instanceof q) {
                    if (((in.swiggy.android.commons.utils.contextservice.b) a()).J()) {
                        str = "miscellaneous_error";
                    }
                } else if (!(sVar instanceof in.swiggy.android.tejas.commons.error.l)) {
                    if (sVar instanceof in.swiggy.android.tejas.commons.error.k) {
                        str = "miscellaneous_error";
                    } else {
                        str = null;
                    }
                }
            }
        }
        ref$ObjectRef3.f87429a = str;
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        ref$ObjectRef4.f87429a = sVar instanceof in.swiggy.android.tejas.commons.error.k ? d().getString(in.swiggy.android.viewmodelfactoryutils.k.add_an_address) : d().getString(in.swiggy.android.viewmodelfactoryutils.k.try_again);
        if (sVar instanceof in.swiggy.android.tejas.commons.error.j) {
            final int i4 = 0;
            function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.k
                public final /* synthetic */ l b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    l lVar = this.b;
                    switch (i5) {
                        case 0:
                            Function0 function1 = lVar.b;
                            if (function1 != null) {
                                function1.invoke();
                            }
                            break;
                        default:
                            Function0 function2 = lVar.f68398c;
                            if (function2 != null) {
                                function2.invoke();
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        } else {
            final int i5 = 1;
            function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.k
                public final /* synthetic */ l b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i5;
                    l lVar = this.b;
                    switch (i6) {
                        case 0:
                            Function0 function1 = lVar.b;
                            if (function1 != null) {
                                function1.invoke();
                            }
                            break;
                        default:
                            Function0 function2 = lVar.f68398c;
                            if (function2 != null) {
                                function2.invoke();
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
        Function0 function1 = function0;
        CharSequence charSequence = (CharSequence) ref$ObjectRef.f87429a;
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.f68397a;
        if (charSequence != null && charSequence.length() != 0) {
            in.swiggy.android.logging.error.b.e(b(), (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef3.f87429a, aVar, null, map, 32);
            in.swiggy.android.logging.error.b.c(b(), (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef4.f87429a, (String) ref$ObjectRef3.f87429a, aVar, null);
            b bVar = new b(function1, this, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef4, ref$ObjectRef3, aVar, 3);
            in.swiggy.android.commonsui.model.c cVar = new in.swiggy.android.commonsui.model.c(i3);
            String str2 = (String) ref$ObjectRef.f87429a;
            String str3 = (String) ref$ObjectRef2.f87429a;
            String str4 = (String) ref$ObjectRef4.f87429a;
            fVar.getClass();
            fVar.Y3(cVar, str2, str3, str4, bVar);
        }
        return fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(in.swiggy.android.viewmodelfactoryutils.f fVar, in.swiggy.android.food.pageviewmodels.b bVar, Function0 function0, String str) {
        super(fVar, bVar, function0, str);
        fVar.getClass();
        str.getClass();
    }
}
