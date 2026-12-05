package in.swiggy.android.viewmodelfactoryutils.error;

import android.content.SharedPreferences;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.commonsui.view.illustration.m;
import in.swiggy.android.commonsui.view.illustration.o;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.r;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.viewmodelfactoryutils.f f68397a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f68398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f68400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f68401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f68402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SharedPreferences f68403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f68404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.flavour.asset.a f68405j;

    public e(in.swiggy.android.viewmodelfactoryutils.f fVar, Function0 function0, Function0 function1, String str) {
        fVar.getClass();
        str.getClass();
        this.f68397a = fVar;
        this.b = function0;
        this.f68398c = function1;
        this.f68399d = str;
    }

    public static /* synthetic */ in.swiggy.android.viewmodelfactoryutils.f f(e eVar, s sVar, in.swiggy.android.logging.error.a aVar, HashMap map, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            aVar = null;
        }
        if ((i2 & 4) != 0) {
            map = null;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        return eVar.e(sVar, aVar, map, z);
    }

    public final in.swiggy.android.commons.utils.contextservice.c a() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f68400e;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a b() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f68402g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final void c() {
        if (this.f68405j != null) {
            return;
        }
        Intrinsics.l("flavourAssetProvider");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k d() {
        in.swiggy.android.mvvm.services.k kVar = this.f68401f;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x034c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0379  */
    public in.swiggy.android.viewmodelfactoryutils.f e(s sVar, in.swiggy.android.logging.error.a aVar, HashMap map, boolean z) {
        int i2;
        Function0 function0;
        int i3;
        Function0 function1;
        m mVar;
        CharSequence charSequence;
        in.swiggy.android.viewmodelfactoryutils.f fVar;
        b bVar;
        sVar.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        int i4 = in.swiggy.android.viewmodelfactoryutils.h.error_generic;
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        if (sVar instanceof in.swiggy.android.tejas.commons.error.g) {
            ref$ObjectRef.f87429a = d().getString(n.we_are_taking_a_tiny_break);
            ref$ObjectRef2.f87429a = d().getString(n.our_server_needs_some_time);
            i4 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.viewmodelfactoryutils.h.error_internal;
            ref$ObjectRef3.f87429a = "internal-server-error";
        } else {
            if (!(sVar instanceof in.swiggy.android.tejas.commons.error.o)) {
                if (sVar instanceof in.swiggy.android.tejas.commons.error.b) {
                    in.swiggy.android.tejas.commons.error.b bVar2 = (in.swiggy.android.tejas.commons.error.b) sVar;
                    String strB = bVar2.b();
                    ref$ObjectRef.f87429a = (strB == null || strB.length() == 0) ? d().getString(in.swiggy.android.viewmodelfactoryutils.k.blackzone_title) : bVar2.b();
                    String strA = bVar2.a();
                    ref$ObjectRef2.f87429a = (strA == null || strA.length() == 0) ? d().getString(in.swiggy.android.viewmodelfactoryutils.k.blackzone_message) : bVar2.a();
                    i2 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.viewmodelfactoryutils.h.error_black_zone;
                    ref$ObjectRef3.f87429a = "click-location-black-zone-retry";
                    ref$ObjectRef4.f87429a = d().getString(in.swiggy.android.viewmodelfactoryutils.k.tooltip_change_location_cta);
                    final int i5 = 0;
                    function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.d
                        public final /* synthetic */ e b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i6 = i5;
                            e eVar = this.b;
                            switch (i6) {
                                case 0:
                                    Function0 function2 = eVar.b;
                                    if (function2 != null) {
                                        function2.invoke();
                                    }
                                    break;
                                case 1:
                                    Function0 function3 = eVar.b;
                                    if (function3 != null) {
                                        function3.invoke();
                                    }
                                    break;
                                case 2:
                                    Function0 function4 = eVar.f68398c;
                                    if (function4 != null) {
                                        function4.invoke();
                                    }
                                    break;
                                case 3:
                                    Function0 function5 = eVar.b;
                                    if (function5 != null) {
                                        function5.invoke();
                                    }
                                    break;
                                case 4:
                                    Function0 function6 = eVar.f68398c;
                                    if (function6 != null) {
                                        function6.invoke();
                                    }
                                    break;
                                case 5:
                                    Function0 function7 = eVar.f68398c;
                                    if (function7 != null) {
                                        function7.invoke();
                                    }
                                    break;
                                case 6:
                                    Function0 function8 = eVar.f68398c;
                                    if (function8 != null) {
                                        function8.invoke();
                                    }
                                    break;
                                default:
                                    Function0 function9 = eVar.f68398c;
                                    if (function9 != null) {
                                        function9.invoke();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.j) {
                    ref$ObjectRef.f87429a = d().getString(in.swiggy.android.viewmodelfactoryutils.k.no_results_found_listing_title);
                    ref$ObjectRef2.f87429a = d().getString(in.swiggy.android.viewmodelfactoryutils.k.no_results_found_listing_message);
                    i2 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.viewmodelfactoryutils.h.error_new_location;
                    ref$ObjectRef3.f87429a = "click-location-unserviceable-retry";
                    ref$ObjectRef4.f87429a = d().getString(in.swiggy.android.viewmodelfactoryutils.k.change_address);
                    final int i6 = 1;
                    function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.d
                        public final /* synthetic */ e b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i7 = i6;
                            e eVar = this.b;
                            switch (i7) {
                                case 0:
                                    Function0 function2 = eVar.b;
                                    if (function2 != null) {
                                        function2.invoke();
                                    }
                                    break;
                                case 1:
                                    Function0 function3 = eVar.b;
                                    if (function3 != null) {
                                        function3.invoke();
                                    }
                                    break;
                                case 2:
                                    Function0 function4 = eVar.f68398c;
                                    if (function4 != null) {
                                        function4.invoke();
                                    }
                                    break;
                                case 3:
                                    Function0 function5 = eVar.b;
                                    if (function5 != null) {
                                        function5.invoke();
                                    }
                                    break;
                                case 4:
                                    Function0 function6 = eVar.f68398c;
                                    if (function6 != null) {
                                        function6.invoke();
                                    }
                                    break;
                                case 5:
                                    Function0 function7 = eVar.f68398c;
                                    if (function7 != null) {
                                        function7.invoke();
                                    }
                                    break;
                                case 6:
                                    Function0 function8 = eVar.f68398c;
                                    if (function8 != null) {
                                        function8.invoke();
                                    }
                                    break;
                                default:
                                    Function0 function9 = eVar.f68398c;
                                    if (function9 != null) {
                                        function9.invoke();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.c) {
                    ref$ObjectRef.f87429a = d().getString(n.misc_error_title);
                    ref$ObjectRef2.f87429a = ((in.swiggy.android.tejas.commons.error.c) sVar).b();
                    i2 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.commonsui.ui.h.error_descriptive;
                    ref$ObjectRef3.f87429a = "service-error";
                    ref$ObjectRef4.f87429a = d().getString(n.retry);
                    final int i7 = 2;
                    function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.d
                        public final /* synthetic */ e b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i8 = i7;
                            e eVar = this.b;
                            switch (i8) {
                                case 0:
                                    Function0 function2 = eVar.b;
                                    if (function2 != null) {
                                        function2.invoke();
                                    }
                                    break;
                                case 1:
                                    Function0 function3 = eVar.b;
                                    if (function3 != null) {
                                        function3.invoke();
                                    }
                                    break;
                                case 2:
                                    Function0 function4 = eVar.f68398c;
                                    if (function4 != null) {
                                        function4.invoke();
                                    }
                                    break;
                                case 3:
                                    Function0 function5 = eVar.b;
                                    if (function5 != null) {
                                        function5.invoke();
                                    }
                                    break;
                                case 4:
                                    Function0 function6 = eVar.f68398c;
                                    if (function6 != null) {
                                        function6.invoke();
                                    }
                                    break;
                                case 5:
                                    Function0 function7 = eVar.f68398c;
                                    if (function7 != null) {
                                        function7.invoke();
                                    }
                                    break;
                                case 6:
                                    Function0 function8 = eVar.f68398c;
                                    if (function8 != null) {
                                        function8.invoke();
                                    }
                                    break;
                                default:
                                    Function0 function9 = eVar.f68398c;
                                    if (function9 != null) {
                                        function9.invoke();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.e) {
                    in.swiggy.android.tejas.commons.error.e eVar = (in.swiggy.android.tejas.commons.error.e) sVar;
                    String strB2 = eVar.b();
                    ref$ObjectRef.f87429a = (strB2 == null || strB2.length() == 0) ? d().getString(in.swiggy.android.viewmodelfactoryutils.k.faulty_link_title) : eVar.b();
                    String strA2 = eVar.a();
                    ref$ObjectRef2.f87429a = (strA2 == null || strA2.length() == 0) ? d().getString(in.swiggy.android.viewmodelfactoryutils.k.faulty_link_message) : eVar.a();
                    i2 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.viewmodelfactoryutils.h.error_generic;
                    ref$ObjectRef3.f87429a = "faulty_link_error";
                    ref$ObjectRef4.f87429a = d().getString(in.swiggy.android.viewmodelfactoryutils.k.faulty_link_cta_text);
                    final int i8 = 3;
                    function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.d
                        public final /* synthetic */ e b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i9 = i8;
                            e eVar2 = this.b;
                            switch (i9) {
                                case 0:
                                    Function0 function2 = eVar2.b;
                                    if (function2 != null) {
                                        function2.invoke();
                                    }
                                    break;
                                case 1:
                                    Function0 function3 = eVar2.b;
                                    if (function3 != null) {
                                        function3.invoke();
                                    }
                                    break;
                                case 2:
                                    Function0 function4 = eVar2.f68398c;
                                    if (function4 != null) {
                                        function4.invoke();
                                    }
                                    break;
                                case 3:
                                    Function0 function5 = eVar2.b;
                                    if (function5 != null) {
                                        function5.invoke();
                                    }
                                    break;
                                case 4:
                                    Function0 function6 = eVar2.f68398c;
                                    if (function6 != null) {
                                        function6.invoke();
                                    }
                                    break;
                                case 5:
                                    Function0 function7 = eVar2.f68398c;
                                    if (function7 != null) {
                                        function7.invoke();
                                    }
                                    break;
                                case 6:
                                    Function0 function8 = eVar2.f68398c;
                                    if (function8 != null) {
                                        function8.invoke();
                                    }
                                    break;
                                default:
                                    Function0 function9 = eVar2.f68398c;
                                    if (function9 != null) {
                                        function9.invoke();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof q) {
                    if (((in.swiggy.android.commons.utils.contextservice.b) a()).J()) {
                        ref$ObjectRef.f87429a = d().getString(n.misc_error_title);
                        ref$ObjectRef2.f87429a = d().getString(n.misc_error_message);
                        i2 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.viewmodelfactoryutils.h.error_generic;
                        ref$ObjectRef3.f87429a = "miscellaneous_error";
                        ref$ObjectRef4.f87429a = d().getString(n.retry);
                        final int i9 = 4;
                        function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.d
                            public final /* synthetic */ e b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i10 = i9;
                                e eVar2 = this.b;
                                switch (i10) {
                                    case 0:
                                        Function0 function2 = eVar2.b;
                                        if (function2 != null) {
                                            function2.invoke();
                                        }
                                        break;
                                    case 1:
                                        Function0 function3 = eVar2.b;
                                        if (function3 != null) {
                                            function3.invoke();
                                        }
                                        break;
                                    case 2:
                                        Function0 function4 = eVar2.f68398c;
                                        if (function4 != null) {
                                            function4.invoke();
                                        }
                                        break;
                                    case 3:
                                        Function0 function5 = eVar2.b;
                                        if (function5 != null) {
                                            function5.invoke();
                                        }
                                        break;
                                    case 4:
                                        Function0 function6 = eVar2.f68398c;
                                        if (function6 != null) {
                                            function6.invoke();
                                        }
                                        break;
                                    case 5:
                                        Function0 function7 = eVar2.f68398c;
                                        if (function7 != null) {
                                            function7.invoke();
                                        }
                                        break;
                                    case 6:
                                        Function0 function8 = eVar2.f68398c;
                                        if (function8 != null) {
                                            function8.invoke();
                                        }
                                        break;
                                    default:
                                        Function0 function9 = eVar2.f68398c;
                                        if (function9 != null) {
                                            function9.invoke();
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        ref$ObjectRef.f87429a = d().getString(n.connection_error_title);
                        ref$ObjectRef2.f87429a = d().getString(n.network_not_available_message);
                        i2 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.commonsui.ui.h.error_descriptive;
                        ref$ObjectRef3.f87429a = "internet-error";
                        ref$ObjectRef4.f87429a = d().getString(n.retry);
                        final int i10 = 5;
                        function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.d
                            public final /* synthetic */ e b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i11 = i10;
                                e eVar2 = this.b;
                                switch (i11) {
                                    case 0:
                                        Function0 function2 = eVar2.b;
                                        if (function2 != null) {
                                            function2.invoke();
                                        }
                                        break;
                                    case 1:
                                        Function0 function3 = eVar2.b;
                                        if (function3 != null) {
                                            function3.invoke();
                                        }
                                        break;
                                    case 2:
                                        Function0 function4 = eVar2.f68398c;
                                        if (function4 != null) {
                                            function4.invoke();
                                        }
                                        break;
                                    case 3:
                                        Function0 function5 = eVar2.b;
                                        if (function5 != null) {
                                            function5.invoke();
                                        }
                                        break;
                                    case 4:
                                        Function0 function6 = eVar2.f68398c;
                                        if (function6 != null) {
                                            function6.invoke();
                                        }
                                        break;
                                    case 5:
                                        Function0 function7 = eVar2.f68398c;
                                        if (function7 != null) {
                                            function7.invoke();
                                        }
                                        break;
                                    case 6:
                                        Function0 function8 = eVar2.f68398c;
                                        if (function8 != null) {
                                            function8.invoke();
                                        }
                                        break;
                                    default:
                                        Function0 function9 = eVar2.f68398c;
                                        if (function9 != null) {
                                            function9.invoke();
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    }
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.a) {
                    ref$ObjectRef.f87429a = d().getString(n.misc_error_title);
                    ref$ObjectRef2.f87429a = d().getString(n.misc_error_message);
                    i2 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.commonsui.ui.h.error_descriptive;
                    ref$ObjectRef3.f87429a = "incorrect_details_error";
                    ref$ObjectRef4.f87429a = d().getString(n.retry);
                    final int i11 = 6;
                    function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.d
                        public final /* synthetic */ e b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i12 = i11;
                            e eVar2 = this.b;
                            switch (i12) {
                                case 0:
                                    Function0 function2 = eVar2.b;
                                    if (function2 != null) {
                                        function2.invoke();
                                    }
                                    break;
                                case 1:
                                    Function0 function3 = eVar2.b;
                                    if (function3 != null) {
                                        function3.invoke();
                                    }
                                    break;
                                case 2:
                                    Function0 function4 = eVar2.f68398c;
                                    if (function4 != null) {
                                        function4.invoke();
                                    }
                                    break;
                                case 3:
                                    Function0 function5 = eVar2.b;
                                    if (function5 != null) {
                                        function5.invoke();
                                    }
                                    break;
                                case 4:
                                    Function0 function6 = eVar2.f68398c;
                                    if (function6 != null) {
                                        function6.invoke();
                                    }
                                    break;
                                case 5:
                                    Function0 function7 = eVar2.f68398c;
                                    if (function7 != null) {
                                        function7.invoke();
                                    }
                                    break;
                                case 6:
                                    Function0 function8 = eVar2.f68398c;
                                    if (function8 != null) {
                                        function8.invoke();
                                    }
                                    break;
                                default:
                                    Function0 function9 = eVar2.f68398c;
                                    if (function9 != null) {
                                        function9.invoke();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.h) {
                    ref$ObjectRef.f87429a = d().getString(n.misc_error_title);
                    ref$ObjectRef2.f87429a = ((in.swiggy.android.tejas.commons.error.h) sVar).a();
                    i2 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.commonsui.ui.h.error_descriptive;
                    ref$ObjectRef3.f87429a = "service-error";
                    ref$ObjectRef4.f87429a = d().getString(n.retry);
                    final int i12 = 7;
                    function0 = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.d
                        public final /* synthetic */ e b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i13 = i12;
                            e eVar2 = this.b;
                            switch (i13) {
                                case 0:
                                    Function0 function2 = eVar2.b;
                                    if (function2 != null) {
                                        function2.invoke();
                                    }
                                    break;
                                case 1:
                                    Function0 function3 = eVar2.b;
                                    if (function3 != null) {
                                        function3.invoke();
                                    }
                                    break;
                                case 2:
                                    Function0 function4 = eVar2.f68398c;
                                    if (function4 != null) {
                                        function4.invoke();
                                    }
                                    break;
                                case 3:
                                    Function0 function5 = eVar2.b;
                                    if (function5 != null) {
                                        function5.invoke();
                                    }
                                    break;
                                case 4:
                                    Function0 function6 = eVar2.f68398c;
                                    if (function6 != null) {
                                        function6.invoke();
                                    }
                                    break;
                                case 5:
                                    Function0 function7 = eVar2.f68398c;
                                    if (function7 != null) {
                                        function7.invoke();
                                    }
                                    break;
                                case 6:
                                    Function0 function8 = eVar2.f68398c;
                                    if (function8 != null) {
                                        function8.invoke();
                                    }
                                    break;
                                default:
                                    Function0 function9 = eVar2.f68398c;
                                    if (function9 != null) {
                                        function9.invoke();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.i) {
                    ref$ObjectRef.f87429a = d().getString(n.irctc_validation_error_header);
                    ref$ObjectRef2.f87429a = ((in.swiggy.android.tejas.commons.error.i) sVar).a();
                    i4 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.commonsui.ui.h.error_descriptive;
                    ref$ObjectRef3.f87429a = "service-error";
                }
                i3 = i2;
                function1 = function0;
                charSequence = (CharSequence) ref$ObjectRef.f87429a;
                fVar = this.f68397a;
                if (charSequence != null && charSequence.length() != 0) {
                    in.swiggy.android.logging.error.b.e(b(), (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef3.f87429a, aVar, null, map, 32);
                    if (function1 != null) {
                        in.swiggy.android.logging.error.b.c(b(), (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef4.f87429a, (String) ref$ObjectRef3.f87429a, aVar, null);
                        bVar = new b(function1, this, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef4, ref$ObjectRef3, aVar, 1);
                    } else {
                        bVar = null;
                    }
                    in.swiggy.android.commonsui.model.c cVar = new in.swiggy.android.commonsui.model.c(i3);
                    String str = (String) ref$ObjectRef.f87429a;
                    String str2 = (String) ref$ObjectRef2.f87429a;
                    String str3 = (String) ref$ObjectRef4.f87429a;
                    fVar.getClass();
                    fVar.Y3(cVar, str, str2, str3, bVar);
                }
                return fVar;
            }
            SharedPreferences sharedPreferences = this.f68403h;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            String string = sharedPreferences.getString("error_messages_v2", null);
            if (string == null) {
                string = "";
            }
            String strT = com.facebook.appevents.j.T(string, "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}");
            String str4 = strT != null ? strT : "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}";
            o oVar = this.f68404i;
            if (oVar == null) {
                Intrinsics.l("internalNetworkErrorMessageHelper");
                throw null;
            }
            in.swiggy.android.commonsui.view.illustration.n nVarA = oVar.a(r.ERROR_CODE_THROTTLE, str4, in.swiggy.android.constants.e.a(this.f68399d));
            if (nVarA == null || (mVar = nVarA.f32856a) == null) {
                mVar = in.swiggy.android.constants.e.f39053a;
            }
            String str5 = mVar.b;
            String string2 = mVar.f32853c;
            ref$ObjectRef.f87429a = com.google.android.play.core.appupdate.b.v0(str5) ? mVar.b : d().getString(n.we_are_taking_a_tiny_break);
            if (!com.google.android.play.core.appupdate.b.v0(string2)) {
                string2 = d().getString(n.our_server_needs_some_time);
            }
            ref$ObjectRef2.f87429a = string2;
            i4 = z ? in.swiggy.android.viewmodelfactoryutils.h.gourmet_failed_image : in.swiggy.android.viewmodelfactoryutils.h.error_throttle;
            ref$ObjectRef3.f87429a = "throttle-error";
        }
        i3 = i4;
        function1 = null;
        charSequence = (CharSequence) ref$ObjectRef.f87429a;
        fVar = this.f68397a;
        if (charSequence != null) {
            in.swiggy.android.logging.error.b.e(b(), (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef3.f87429a, aVar, null, map, 32);
            if (function1 != null) {
                in.swiggy.android.logging.error.b.c(b(), (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef4.f87429a, (String) ref$ObjectRef3.f87429a, aVar, null);
                bVar = new b(function1, this, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef4, ref$ObjectRef3, aVar, 1);
            } else {
                bVar = null;
            }
            in.swiggy.android.commonsui.model.c cVar2 = new in.swiggy.android.commonsui.model.c(i3);
            String str6 = (String) ref$ObjectRef.f87429a;
            String str7 = (String) ref$ObjectRef2.f87429a;
            String str8 = (String) ref$ObjectRef4.f87429a;
            fVar.getClass();
            fVar.Y3(cVar2, str6, str7, str8, bVar);
        }
        return fVar;
    }

    public /* synthetic */ e(in.swiggy.android.viewmodelfactoryutils.f fVar, Function0 function0, String str, int i2) {
        this(fVar, (Function0) null, (i2 & 4) != 0 ? null : function0, str);
    }

    public e(String str, Function0 function0, Function0 function1) {
        this((in.swiggy.android.viewmodelfactoryutils.f) function0.invoke(), (Function0) null, function1, str);
    }
}
