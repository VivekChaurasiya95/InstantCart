package in.swiggy.android.dogallery.ui;

import android.content.Context;
import com.google.mlkit.vision.text.TextRecognizer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dogallery.ui.DineoutMenuFragment$processMenuImages$2", f = "DineoutMenuFragment.kt", l = {269, 274}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutMenuFragment$processMenuImages$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextRecognizer f47081a;
    public DineoutMenuFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f47082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.dls.imageloading.h f47083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f47084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f47087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f47088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f47089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ArrayList f47090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ DineoutMenuFragment f47091l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f47092m;
    public final /* synthetic */ in.swiggy.android.commonsui.utils.dls.a n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutMenuFragment$processMenuImages$2(ArrayList arrayList, DineoutMenuFragment dineoutMenuFragment, Context context, in.swiggy.android.commonsui.utils.dls.a aVar, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47090k = arrayList;
        this.f47091l = dineoutMenuFragment;
        this.f47092m = context;
        this.n = aVar;
        this.o = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutMenuFragment$processMenuImages$2 dineoutMenuFragment$processMenuImages$2 = new DineoutMenuFragment$processMenuImages$2(this.f47090k, this.f47091l, this.f47092m, this.n, this.o, dVar);
        dineoutMenuFragment$processMenuImages$2.f47089j = obj;
        return dineoutMenuFragment$processMenuImages$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutMenuFragment$processMenuImages$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[Catch: all -> 0x010c, TRY_LEAVE, TryCatch #4 {all -> 0x010c, blocks: (B:28:0x008b, B:30:0x0091), top: B:77:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f5 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:36:0x00db, B:38:0x00f5, B:41:0x00fc), top: B:71:0x00db }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d6 -> B:71:0x00db). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dogallery.ui.DineoutMenuFragment$processMenuImages$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
