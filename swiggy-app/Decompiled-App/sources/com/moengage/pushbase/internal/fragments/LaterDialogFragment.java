package com.moengage.pushbase.internal.fragments;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import androidx.annotation.Keep;
import androidx.fragment.app.DialogFragment;
import com.moengage.core.internal.l;
import com.moengage.core.internal.logger.g;
import com.moengage.firebase.a;
import com.moengage.pushbase.internal.action.c;
import com.moengage.pushbase.internal.listener.b;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Instrumented
public class LaterDialogFragment extends DialogFragment implements TraceFieldInterface {
    private static final String TAG = "PushBase_9.5.0_LaterDialogFragment";
    public Trace _nr_trace;
    private b itemSelected;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$onCreateDialog$0() {
        return "PushBase_9.5.0_LaterDialogFragment onCreateDialog() : onCreateDialog called.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$onCreateDialog$1() {
        return "PushBase_9.5.0_LaterDialogFragment onCreateDialog()";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateDialog$2(Map map, CharSequence[] charSequenceArr, DialogInterface dialogInterface, int i2) {
        this.itemSelected.onItemSelected(((Long) map.get(charSequenceArr[i2])).longValue());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.itemSelected.onDialogCancelled();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        c cVar = new c(11);
        Lazy lazy = g.f24176c;
        a.q(0, null, null, cVar, 7);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments = getArguments();
        int i2 = 1;
        if (arguments == null || !arguments.containsKey("remindLater")) {
            arguments = new Bundle();
        } else {
            int i3 = 12;
            try {
                JSONObject jSONObject = new JSONObject(arguments.getString("remindLater"));
                JSONObject jSONObject2 = jSONObject.getJSONObject("kvPairs");
                jSONObject.getString("name").getClass();
                int iOptInt = jSONObject2.optInt("remindAfterHours", -1);
                int iOptInt2 = jSONObject2.optInt("remindTomorrowAt", -1);
                if (iOptInt != -1) {
                    int i4 = iOptInt + Calendar.getInstance().get(11);
                    int i5 = i4 > 12 ? i4 - 12 : i4;
                    StringBuilder sb = new StringBuilder("Today (");
                    sb.append(i5);
                    sb.append(":");
                    sb.append(Calendar.getInstance().get(12));
                    sb.append(i4 > 11 ? "PM" : "AM");
                    sb.append(")");
                    String string = sb.toString();
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(12, iOptInt2 * 60);
                    linkedHashMap.put(string, Long.valueOf(calendar.getTimeInMillis()));
                }
                if (iOptInt2 != -1) {
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.add(5, 1);
                    calendar2.set(11, iOptInt2);
                    calendar2.set(12, 0);
                    int i6 = iOptInt2 > 12 ? iOptInt2 - 12 : iOptInt2;
                    StringBuilder sb2 = new StringBuilder("Tomorrow (");
                    sb2.append(i6);
                    sb2.append(iOptInt2 > 11 ? "PM" : "AM");
                    sb2.append(")");
                    linkedHashMap.put(sb2.toString(), Long.valueOf(calendar2.getTimeInMillis()));
                }
            } catch (Exception e2) {
                a.q(1, e2, null, new c(i3), 4);
            }
        }
        arguments.putBoolean("moe_re_notify", true);
        linkedHashMap.put("Pick a date and time", -1L);
        CharSequence[] charSequenceArr = (CharSequence[]) linkedHashMap.keySet().toArray(new CharSequence[linkedHashMap.size()]);
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.Theme.Holo.Light.Dialog));
        builder.setTitle("Later").setItems(charSequenceArr, new l(this, linkedHashMap, charSequenceArr, i2));
        return builder.create();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public void setItemSelected(b bVar) {
        this.itemSelected = bVar;
    }
}
