package view.fragment;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.infogram.R;

import java.util.ArrayList;

import adapter.CardViewAdapter;
import model.Image;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HomeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HomeFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public HomeFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment HomeFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static HomeFragment newInstance(String param1, String param2) {
        HomeFragment fragment = new HomeFragment();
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
        View view = inflater.inflate(R.layout.fragment_home, container,false);

        //toolbar
        showToolbar(getString(R.string.title_home_fragment),false, view);


        // recycleview
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);

        //layour manager
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(linearLayoutManager);
        //el adapter
        CardViewAdapter cardViewAdapter = new CardViewAdapter(buidImages(), R.layout.cardview_image, getActivity());

        recyclerView.setAdapter(cardViewAdapter);


        return view;

    }
    public void showToolbar(String titulo, boolean botonSubir,View view) {
        Toolbar toolbar = view.findViewById(R.id.toolbar);
        ((AppCompatActivity) getActivity()).setSupportActionBar(toolbar);

        ((AppCompatActivity) getActivity()).getSupportActionBar().setTitle(titulo);
        ((AppCompatActivity) getActivity()).getSupportActionBar().setDisplayHomeAsUpEnabled(botonSubir);

    }

    // crear lista de imagenes
    public ArrayList <Image>buidImages(){
        ArrayList <Image> images = new ArrayList<>();

        images.add(new Image("https://tipsparatuviaje.com/wp-content/uploads/2019/07/1-5.jpg", "Carlos Valdivia", "2 dias","1 megusta"));
        images.add(new Image("https://th.bing.com/th/id/R.3e22d23e0c7e438e501044f663ab4060?rik=ryYNxTBTiOaDSg&riu=http%3a%2f%2fwww.wamanadventures.com%2fblog%2fwp-content%2fuploads%2f2020%2f01%2flago-Titicaca.jpg&ehk=N3Khe6hxUy5k6l%2bs8Wz8%2fS0pk0xMC3ECYCz1e7J2PQY%3d&risl=&pid=ImgRaw&r=0", "Darlen mamani", "3 dias","1 megusta"));
        images.add(new Image("https://unifranz.edu.bo/wp-content/uploads/2024/05/SALAR2.jpeg", "Juan  Choque", "4 dias","1 megusta"));
        images.add(new Image("https://abi.bo/images/2023/04/314944196_435749022079588_2541839505176683154_n.jpg", "Marlen choque", "6 dias","1 megusta"));
        images.add(new Image("https://www.lugaresturisticos.org/wp-content/uploads/2025/09/Laguna-La-Zeta.jpg", "Charles Rios", "3 dias","1 megusta"));
        images.add(new Image("https://statics.somosjujuy.com.ar/2025/09/68c372c5eb6c9.jpg", "Alfredo Soria", "1 dias","1 megusta"));
        images.add(new Image("https://tipsparatuviaje.com/wp-content/uploads/2019/07/la-paz-720x480.jpg", "kendy Cruz", "12 dias","1 megusta"));
        images.add(new Image("https://tse1.mm.bing.net/th/id/OIP.1RAEWGbWMPfXUO7BReWafAHaFY?rs=1&pid=ImgDetMain&o=7&rm=3", "Sulma Garcia", "5  dias","1 megusta"));
        images.add(new Image("https://boliviaturistica.com/wp-content/uploads/2019/06/mejores-lugares-turisticos-bolivia-copacabana.jpg", "Maurio  Colque", "31 dias","1 megusta"));
        images.add(new Image("https://tse1.mm.bing.net/th/id/OIP.YXdJ1zS5Riit5Erk9rkm1gHaE8?rs=1&pid=ImgDetMain&o=7&rm=3", "Brisa Vela", "21 dias","1 megusta"));

        return images;

    }
}

