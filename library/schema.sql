--
-- PostgreSQL database dump
--

\restrict j0VA0zvg2gpLo7tePjz8WNPKYaZz9YTdnkdflj2zeomCYSL0xTJGD9U9CikhvqC

-- Dumped from database version 18.2
-- Dumped by pg_dump version 18.2

-- Started on 2026-03-07 01:00:51

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- TOC entry 4 (class 2615 OID 2200)
-- Name: public; Type: SCHEMA; Schema: -; Owner: pg_database_owner
--

CREATE SCHEMA public;


ALTER SCHEMA public OWNER TO pg_database_owner;

--
-- TOC entry 4958 (class 0 OID 0)
-- Dependencies: 4
-- Name: SCHEMA public; Type: COMMENT; Schema: -; Owner: pg_database_owner
--

COMMENT ON SCHEMA public IS 'standard public schema';


SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 227 (class 1259 OID 16492)
-- Name: book_categories; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.book_categories (
    book_id integer NOT NULL,
    category_id integer NOT NULL
);


ALTER TABLE public.book_categories OWNER TO postgres;

--
-- TOC entry 222 (class 1259 OID 16446)
-- Name: books; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.books (
    id integer NOT NULL,
    title character varying(255) NOT NULL,
    author character varying(255) NOT NULL,
    year integer NOT NULL,
    available boolean DEFAULT true NOT NULL
);


ALTER TABLE public.books OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 16445)
-- Name: books_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.books_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.books_id_seq OWNER TO postgres;

--
-- TOC entry 4959 (class 0 OID 0)
-- Dependencies: 221
-- Name: books_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.books_id_seq OWNED BY public.books.id;


--
-- TOC entry 226 (class 1259 OID 16482)
-- Name: categories; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.categories (
    id integer NOT NULL,
    name character varying(100) NOT NULL
);


ALTER TABLE public.categories OWNER TO postgres;

--
-- TOC entry 225 (class 1259 OID 16481)
-- Name: categories_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.categories_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.categories_id_seq OWNER TO postgres;

--
-- TOC entry 4960 (class 0 OID 0)
-- Dependencies: 225
-- Name: categories_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.categories_id_seq OWNED BY public.categories.id;


--
-- TOC entry 224 (class 1259 OID 16461)
-- Name: rentals; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.rentals (
    id integer NOT NULL,
    user_id integer NOT NULL,
    book_id integer NOT NULL,
    rental_date date NOT NULL,
    return_date date
);


ALTER TABLE public.rentals OWNER TO postgres;

--
-- TOC entry 223 (class 1259 OID 16460)
-- Name: rentals_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.rentals_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.rentals_id_seq OWNER TO postgres;

--
-- TOC entry 4961 (class 0 OID 0)
-- Dependencies: 223
-- Name: rentals_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.rentals_id_seq OWNED BY public.rentals.id;


--
-- TOC entry 220 (class 1259 OID 16390)
-- Name: users; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.users (
    id integer NOT NULL,
    login character varying(50) NOT NULL,
    password character varying(255) NOT NULL,
    role character varying(20) NOT NULL
);


ALTER TABLE public.users OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 16389)
-- Name: users_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.users_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.users_id_seq OWNER TO postgres;

--
-- TOC entry 4962 (class 0 OID 0)
-- Dependencies: 219
-- Name: users_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.users_id_seq OWNED BY public.users.id;


--
-- TOC entry 4775 (class 2604 OID 16449)
-- Name: books id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.books ALTER COLUMN id SET DEFAULT nextval('public.books_id_seq'::regclass);


--
-- TOC entry 4778 (class 2604 OID 16485)
-- Name: categories id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.categories ALTER COLUMN id SET DEFAULT nextval('public.categories_id_seq'::regclass);


--
-- TOC entry 4777 (class 2604 OID 16464)
-- Name: rentals id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.rentals ALTER COLUMN id SET DEFAULT nextval('public.rentals_id_seq'::regclass);


--
-- TOC entry 4774 (class 2604 OID 16393)
-- Name: users id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.users ALTER COLUMN id SET DEFAULT nextval('public.users_id_seq'::regclass);


--
-- TOC entry 4952 (class 0 OID 16492)
-- Dependencies: 227
-- Data for Name: book_categories; Type: TABLE DATA; Schema: public; Owner: postgres
--

INSERT INTO public.book_categories VALUES (1, 2);
INSERT INTO public.book_categories VALUES (1, 5);
INSERT INTO public.book_categories VALUES (2, 5);
INSERT INTO public.book_categories VALUES (2, 7);
INSERT INTO public.book_categories VALUES (3, 4);
INSERT INTO public.book_categories VALUES (3, 7);
INSERT INTO public.book_categories VALUES (4, 5);
INSERT INTO public.book_categories VALUES (4, 7);
INSERT INTO public.book_categories VALUES (5, 5);
INSERT INTO public.book_categories VALUES (5, 4);
INSERT INTO public.book_categories VALUES (6, 4);
INSERT INTO public.book_categories VALUES (6, 5);
INSERT INTO public.book_categories VALUES (6, 7);
INSERT INTO public.book_categories VALUES (7, 1);
INSERT INTO public.book_categories VALUES (7, 6);
INSERT INTO public.book_categories VALUES (7, 7);
INSERT INTO public.book_categories VALUES (8, 1);
INSERT INTO public.book_categories VALUES (8, 6);
INSERT INTO public.book_categories VALUES (9, 2);
INSERT INTO public.book_categories VALUES (9, 6);
INSERT INTO public.book_categories VALUES (10, 2);
INSERT INTO public.book_categories VALUES (10, 5);
INSERT INTO public.book_categories VALUES (10, 6);


--
-- TOC entry 4947 (class 0 OID 16446)
-- Dependencies: 222
-- Data for Name: books; Type: TABLE DATA; Schema: public; Owner: postgres
--

INSERT INTO public.books VALUES (1, 'Solaris', 'Stanisław Lem', 1961, true);
INSERT INTO public.books VALUES (2, 'Lalka', 'Bolesław Prus', 1890, true);
INSERT INTO public.books VALUES (3, 'Medaliony', 'Zofia Nałkowska', 1946, true);
INSERT INTO public.books VALUES (5, 'Pan Tadeusz', 'Adam Mickiewicz', 1834, true);
INSERT INTO public.books VALUES (7, 'Gra o tron', 'George R.R. Martin', 1996, true);
INSERT INTO public.books VALUES (8, 'Harry Potter i Kamień Filozoficzny', 'J.K. Rowling', 1997, true);
INSERT INTO public.books VALUES (9, 'Metro 2033', 'Dmitry Glukhovsky', 2005, true);
INSERT INTO public.books VALUES (10, 'Diuna', 'Frank Herbert', 1965, true);
INSERT INTO public.books VALUES (4, 'Chłopi', 'Władysław Reymont', 1904, false);
INSERT INTO public.books VALUES (6, 'Quo Vadis', 'Henryk Sienkiewicz', 1896, true);


--
-- TOC entry 4951 (class 0 OID 16482)
-- Dependencies: 226
-- Data for Name: categories; Type: TABLE DATA; Schema: public; Owner: postgres
--

INSERT INTO public.categories VALUES (1, 'Fantasy');
INSERT INTO public.categories VALUES (3, 'Crime');
INSERT INTO public.categories VALUES (4, 'History');
INSERT INTO public.categories VALUES (5, 'Biography');
INSERT INTO public.categories VALUES (6, 'Horror');
INSERT INTO public.categories VALUES (7, 'Romance');
INSERT INTO public.categories VALUES (2, 'Sci-Fi');


--
-- TOC entry 4949 (class 0 OID 16461)
-- Dependencies: 224
-- Data for Name: rentals; Type: TABLE DATA; Schema: public; Owner: postgres
--

INSERT INTO public.rentals VALUES (1, 2, 1, '2024-01-10', '2024-01-20');
INSERT INTO public.rentals VALUES (2, 2, 4, '2024-02-01', NULL);
INSERT INTO public.rentals VALUES (3, 1, 7, '2024-02-15', '2024-02-28');
INSERT INTO public.rentals VALUES (4, 2, 6, '2026-03-06', '2026-03-06');


--
-- TOC entry 4945 (class 0 OID 16390)
-- Dependencies: 220
-- Data for Name: users; Type: TABLE DATA; Schema: public; Owner: postgres
--

INSERT INTO public.users VALUES (1, 'admin', '21232f297a57a5a743894a0e4a801fc3', 'ADMIN');
INSERT INTO public.users VALUES (2, 'user', 'ee11cbb19052e40b07aac0ca060c23ee', 'USER');


--
-- TOC entry 4963 (class 0 OID 0)
-- Dependencies: 221
-- Name: books_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.books_id_seq', 10, true);


--
-- TOC entry 4964 (class 0 OID 0)
-- Dependencies: 225
-- Name: categories_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.categories_id_seq', 7, true);


--
-- TOC entry 4965 (class 0 OID 0)
-- Dependencies: 223
-- Name: rentals_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.rentals_id_seq', 4, true);


--
-- TOC entry 4966 (class 0 OID 0)
-- Dependencies: 219
-- Name: users_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.users_id_seq', 2, true);


--
-- TOC entry 4792 (class 2606 OID 16498)
-- Name: book_categories book_categories_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.book_categories
    ADD CONSTRAINT book_categories_pkey PRIMARY KEY (book_id, category_id);


--
-- TOC entry 4784 (class 2606 OID 16459)
-- Name: books books_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.books
    ADD CONSTRAINT books_pkey PRIMARY KEY (id);


--
-- TOC entry 4788 (class 2606 OID 16491)
-- Name: categories categories_name_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.categories
    ADD CONSTRAINT categories_name_key UNIQUE (name);


--
-- TOC entry 4790 (class 2606 OID 16489)
-- Name: categories categories_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.categories
    ADD CONSTRAINT categories_pkey PRIMARY KEY (id);


--
-- TOC entry 4786 (class 2606 OID 16470)
-- Name: rentals rentals_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.rentals
    ADD CONSTRAINT rentals_pkey PRIMARY KEY (id);


--
-- TOC entry 4780 (class 2606 OID 16401)
-- Name: users users_login_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_login_key UNIQUE (login);


--
-- TOC entry 4782 (class 2606 OID 16399)
-- Name: users users_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_pkey PRIMARY KEY (id);


--
-- TOC entry 4795 (class 2606 OID 16499)
-- Name: book_categories book_categories_book_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.book_categories
    ADD CONSTRAINT book_categories_book_id_fkey FOREIGN KEY (book_id) REFERENCES public.books(id) ON DELETE CASCADE;


--
-- TOC entry 4796 (class 2606 OID 16504)
-- Name: book_categories book_categories_category_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.book_categories
    ADD CONSTRAINT book_categories_category_id_fkey FOREIGN KEY (category_id) REFERENCES public.categories(id) ON DELETE CASCADE;


--
-- TOC entry 4793 (class 2606 OID 16476)
-- Name: rentals rentals_book_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.rentals
    ADD CONSTRAINT rentals_book_id_fkey FOREIGN KEY (book_id) REFERENCES public.books(id);


--
-- TOC entry 4794 (class 2606 OID 16471)
-- Name: rentals rentals_user_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.rentals
    ADD CONSTRAINT rentals_user_id_fkey FOREIGN KEY (user_id) REFERENCES public.users(id);


-- Completed on 2026-03-07 01:00:51

--
-- PostgreSQL database dump complete
--

\unrestrict j0VA0zvg2gpLo7tePjz8WNPKYaZz9YTdnkdflj2zeomCYSL0xTJGD9U9CikhvqC

