package com.example.borres_foodapp;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.content.Intent;
import android.net.Uri;
import android.widget.TextView;
import android.widget.Toast;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SupportFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SupportFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public SupportFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment SupportFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static SupportFragment newInstance(String param1, String param2) {
        SupportFragment fragment = new SupportFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_support, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // setOnClick Listeners to all the buttons for each question
        TextView txtAnswer = view.findViewById(R.id.answersField);
        view.findViewById(R.id.firstViewAnswer).setOnClickListener(v ->
                txtAnswer.setText("Select your favorite baerigood meal on the Menu tab, tap Order Now, fill in your details, then tap Place Order!"));
        view.findViewById(R.id.secondViewAnswer).setOnClickListener(v ->
                txtAnswer.setText("Orders below ₱500 has no discount, while orders between ₱500 to ₱999.99 gets 5% off. ₱1,000 and above gets 10% off! Check out now! :>"));
        view.findViewById(R.id.thirdViewAnswer).setOnClickListener(v ->
                txtAnswer.setText("Yes. Type your address on the Order screen before you tap Place Order!"));
        view.findViewById(R.id.hideAnswer).setOnClickListener(v ->
                txtAnswer.setText(""));
        view.findViewById(R.id.visitHelp).setOnClickListener(v -> {

            // Implicit Intent
            Intent openWeb = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://open.spotify.com/track/7D2ZnXa4KgOg68ojItelCe?si=0448f4945e8d414c")
            );
                    Toast.makeText(requireContext(), "IM SO OBSESSED..", Toast.LENGTH_SHORT) .show();
            startActivity(openWeb);
        });
    }

}