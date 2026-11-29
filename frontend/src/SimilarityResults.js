import './assets/bootstrap/css/bootstrap.min.css';
import React, { useState, useEffect } from 'react';
import Footer from './Footer';
import NavBar from './NavBar';
import './SimilarityResults.css';

export const SimilarityResults = () => {
    const [buttonHovered, setButtonHovered] = useState(false);

    useEffect(() => {
        applyTextGradient(['labText', 'submissionText'], [
            [[43, 10, 255], [195, 7, 249], [234, 56, 193], [255, 140, 175], [251, 143, 139]],
            [[43, 10, 255], [195, 7, 249], [234, 56, 193], [255, 140, 175], [251, 143, 139]],
        ]);
    }, []);

    function applyTextGradient(elementIds, colors) {
        elementIds.forEach((elementId, index) => {
            var element = document.getElementById(elementId);
            if (element) {
                element.style.background = `linear-gradient(to right, rgb(${colors[index][0]}), rgb(${colors[index][1]}), rgb(${colors[index][2]}), rgb(${colors[index][3]}), rgb(${colors[index][4]}))`;
                element.style.webkitBackgroundClip = 'text';
                element.style.color = 'transparent';
                element.style.display = 'inline-block';
            }
        });
    }

    return (
        <>
            <>
                <meta charSet="utf-8" />
                <meta
                    name="viewport"
                    content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
                />
                <title>Home - Brand</title>
                <link rel="stylesheet" href="assets/bootstrap/css/bootstrap.min.css" />
                <link
                    rel="stylesheet"
                    href="https://fonts.googleapis.com/css?family=Raleway:300italic,400italic,600italic,700italic,800italic,400,300,600,700,800&display=swap"
                />
                <link rel="stylesheet" href="assets/css/Drag-Drop-File-Input-Upload.css" />
                <NavBar></NavBar>
                
                <header>
                    <div className="container pt-4 pt-xl-5">
                        <hr />
                        <div className="row pt-5">
                            <div className="col-md-8 col-lg-9 text-center text-md-start mx-auto">
                                <div className="text-center">
                                    <h1 className="display-4 fw-bold mb-5" style={{ fontSize: 30 }} id='submissionText'>
                                        Similarity Check Results
                                    </h1>
                                    <p>Click on any file name to see a detailed analysis</p>
                                </div>
                                <div
                                    className="table-responsive text-center d-lg-flex"
                                    style={{ boxShadow: "0px 0px 14px 2px #bec1de" }}
                                >
                                    <table className="table table-striped-columns table-hover">
                                        <thead>
                                            <tr>
                                                <th className="text-center">File 1</th>
                                                <th className="text-center">File 2</th>
                                                <th className="text-center">Lines Matched</th>
                                                <th className="text-center">Similarity percentage</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                        <tr>
                                        <td> 
                                            <a href='Yildirim_Elif_lab03.zip' class='underline-link'>Yildirim_Elif_lab03.zip</a>
                                            </td>
                                            <td>
                                                <a href='Kaya_Murat_lab03.zip' class='underline-link'>Kaya_Murat_lab03.zip</a>
                                            </td>
                                            <td>
                                                <p>76</p>
                                            </td>
                                            <td>
                                                <p>91%</p>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td> 
                                                <a href='Yildirim_Elif_lab03.zip' class='underline-link'>Yildirim_Elif_lab03.zip</a>
                                            </td>
                                            <td>
                                                <a href='Kaya_Murat_lab03.zip' class='underline-link'>Kaya_Murat_lab03.zip</a>
                                            </td>
                                            <td>
                                                <p>76</p>
                                            </td>
                                            <td>
                                                <p>91%</p>
                                            </td>

                                        </tr>
                                        <tr>
                                            <td> 
                                                <a href='Gokcan_Mert_lab03.zip' class='underline-link'>Gokcan_Mert_lab03.zip</a>
                                            </td>
                                            <td>
                                                <a href='Kaya_Murat_lab03.zip' class='underline-link'>Kaya_Murat_lab03.zip</a>
                                            </td>
                                            <td>
                                                <p>5</p>
                                            </td>
                                            <td>
                                                <p>11%</p>
                                            </td>
                                        </tr>
                                        
                                        <tr />
                                        </tbody>
                                    </table>
                                </div>
                                <div className="text-center position-relative" />
                            </div>
                        </div>
                    </div>
                </header>
                <div className="container d-flex justify-content-center align-items-center">
                    <div className="row pt-5">
                        <div className="col-md-8 text-center text-md-start mx-auto">
                         
                            <div className="text-center">
                               
                            </div>
                        </div>
                    </div>
                </div>
            </>

            <Footer />
        </>
    )
}