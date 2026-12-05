package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;

/* JADX INFO: loaded from: classes3.dex */
public class DropDownPreference extends ListPreference {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayAdapter f11280j;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, g.dropdownPreferenceStyle);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_dropdown_item);
        this.f11280j = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = this.f11282h;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                arrayAdapter.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void b() {
        ArrayAdapter arrayAdapter = this.f11280j;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }
}
