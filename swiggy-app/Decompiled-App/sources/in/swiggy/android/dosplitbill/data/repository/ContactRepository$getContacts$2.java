package in.swiggy.android.dosplitbill.data.repository;

import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.ContactsContract;
import in.swiggy.android.dosplitbill.data.model.Contact;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.Regex;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dosplitbill.data.repository.ContactRepository$getContacts$2", f = "ContactRepository.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "Ljava/util/ArrayList;", "Lin/swiggy/android/dosplitbill/data/model/Contact;", "Lkotlin/collections/ArrayList;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/ArrayList;"}, k = 3, mv = {2, 2, 0})
final class ContactRepository$getContacts$2 extends SuspendLambda implements Function2<d0, d<? super ArrayList<Contact>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f47282a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactRepository$getContacts$2(a aVar, d dVar) {
        super(2, dVar);
        this.f47282a = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ContactRepository$getContacts$2(this.f47282a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContactRepository$getContacts$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Cursor cursorQuery;
        String strA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        String[] strArr = {"contact_id", "display_name", "data1", "photo_thumb_uri"};
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList(256);
        a aVar = this.f47282a;
        ContentResolver contentResolver = aVar.f47283a.getContentResolver();
        if (contentResolver == null || (cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, strArr, null, null, "display_name COLLATE NOCASE ASC")) == null) {
            return arrayList;
        }
        try {
            int columnIndex = cursorQuery.getColumnIndex("contact_id");
            int columnIndex2 = cursorQuery.getColumnIndex("display_name");
            int columnIndex3 = cursorQuery.getColumnIndex("data1");
            int columnIndex4 = cursorQuery.getColumnIndex("photo_thumb_uri");
            while (cursorQuery.moveToNext()) {
                String strA2 = a.a(aVar, cursorQuery, columnIndex2);
                if (strA2 != null) {
                    Long lValueOf = null;
                    String str = strA2.length() > 0 ? strA2 : null;
                    if (str != null && (strA = a.a(aVar, cursorQuery, columnIndex3)) != null) {
                        if (strA.length() <= 0) {
                            strA = null;
                        }
                        if (strA != null) {
                            String strReplace = new Regex("[^0-9]").replace(strA, "");
                            String str2 = strReplace.length() == 0 ? strA : strReplace;
                            if (hashSet.add(str2)) {
                                String strA3 = a.a(aVar, cursorQuery, columnIndex4);
                                if (columnIndex >= 0 && !cursorQuery.isNull(columnIndex)) {
                                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndex));
                                }
                                arrayList.add(new Contact(str2, str, strA, strA3, lValueOf));
                            }
                        }
                    }
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(cursorQuery, th);
                throw th2;
            }
        }
    }
}
