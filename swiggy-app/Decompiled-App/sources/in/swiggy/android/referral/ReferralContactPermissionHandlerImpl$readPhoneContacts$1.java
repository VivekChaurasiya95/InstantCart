package in.swiggy.android.referral;

import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.ContactsContract;
import androidx.appcompat.app.AppCompatActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ReferralContactPermissionHandlerImpl$readPhoneContacts$1", f = "ReferralContactPermissionHandlerImpl.kt", l = {85}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralContactPermissionHandlerImpl$readPhoneContacts$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62522a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f62523c;

    /* JADX INFO: renamed from: in.swiggy.android.referral.ReferralContactPermissionHandlerImpl$readPhoneContacts$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ReferralContactPermissionHandlerImpl$readPhoneContacts$1$1", f = "ReferralContactPermissionHandlerImpl.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f62524a;
        public final /* synthetic */ l b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ArrayList arrayList, l lVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f62524a = arrayList;
            this.b = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f62524a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strSubstring;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f62524a.iterator();
            int i2 = 0;
            while (true) {
                in.swiggy.android.composer.feature.referral.data.b bVar = null;
                if (!it.hasNext()) {
                    List listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(12), arrayList);
                    if (listS0.isEmpty()) {
                        listS0 = null;
                    }
                    List list = listS0;
                    Function2 function2 = this.b.b;
                    if (function2 != null) {
                        function2.invoke(ContactPermissionState.GRANTED, list);
                        return Unit.f87273a;
                    }
                    Intrinsics.l("phoneNoListenableCallback");
                    throw null;
                }
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                Pair pair = (Pair) next;
                String str = (String) pair.b;
                if (str != null) {
                    String str2 = m.f62633a;
                    strSubstring = com.airbnb.lottie.compose.a.m("[^\\d]", str, "");
                } else {
                    strSubstring = null;
                }
                if (strSubstring != null) {
                    String str3 = m.f62633a;
                    if (Pattern.compile("^(\\+91[\\-\\s]?)?[0]?(91)?[6789]\\d{9}$").matcher(strSubstring).matches()) {
                        if (strSubstring.length() > 10) {
                            strSubstring = strSubstring.substring(strSubstring.length() - 10);
                        }
                        String str4 = (String) pair.f87263a;
                        bVar = new in.swiggy.android.composer.feature.referral.data.b(str4 != null ? str4 : "", strSubstring, i3);
                    }
                }
                if (bVar != null) {
                    arrayList.add(bVar);
                }
                i2 = i3;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralContactPermissionHandlerImpl$readPhoneContacts$1(AppCompatActivity appCompatActivity, l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = appCompatActivity;
        this.f62523c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReferralContactPermissionHandlerImpl$readPhoneContacts$1(this.b, this.f62523c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralContactPermissionHandlerImpl$readPhoneContacts$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62522a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            String[] strArr = {"contact_id", "display_name", "data1"};
            ContentResolver contentResolver = this.b.getContentResolver();
            Cursor cursorQuery = contentResolver != null ? contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, strArr, null, null, null) : null;
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("contact_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("display_name");
                    int columnIndex3 = cursorQuery.getColumnIndex("data1");
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndex2);
                        String string2 = cursorQuery.getString(columnIndex3);
                        if (hashSet.add(cursorQuery.getString(columnIndex))) {
                            arrayList.add(new Pair(string, string2));
                        }
                    }
                    cursorQuery.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(cursorQuery, th);
                        throw th2;
                    }
                }
            }
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(arrayList, this.f62523c, null);
            this.f62522a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
